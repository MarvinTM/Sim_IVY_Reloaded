import type { Word } from './bits'
import type { ProgramImage } from './assembler'
import { LATCHES, SIGNALS, type LatchId, type SignalId } from './datapath'
import { decode, registerField } from './isa'
import { Memory } from './memory'
import { decodeStage, Draft, drivePC, execute, fetch, memoryStage, writeback } from './stages'
import {
  emptyLatches, emptySignals, noOccupants, STAGES,
  type EventRecord, type Gate, type Machine, type Mode, type Occupants, type Stage, type TickResult, type Token,
} from './state'

export interface Seed {
  readonly gpr?: Readonly<Record<number, Word>>
  readonly memory?: readonly { readonly address: Word; readonly bytes: readonly number[] }[]
  readonly pc?: Word
}

export function initial(image: ProgramImage, mode: Mode, seed: Seed = {}): Machine {
  let memory = Memory.empty
  for (const { address, word } of image.words) memory = memory.write32(address, word)
  for (const { address, bytes } of seed.memory ?? []) memory = memory.write(address, bytes)
  const gpr = new Uint32Array(32)
  for (const [index, value] of Object.entries(seed.gpr ?? {})) gpr[Number(index)] = value
  return {
    cycle: 0, mode, memory, regs: { gpr, pc: seed.pc ?? 0, sp: 0xffff_fffc, status: 0, hi: 0, lo: 0 },
    latches: emptyLatches(), signals: { ...emptySignals(), UControlSelecMUX10: 1 }, occupants: noOccupants,
    phase: 0, storedWord: null, held: new Map(), nextId: 1,
  }
}

const idle = (): Record<Stage, Gate> => ({ IF: 'idle', ID: 'idle', EX: 'idle', MEM: 'idle', WB: 'idle' })

/** Runs one clock cycle. The input is never modified, and a fault leaves no partial state. */
export function tick(before: Machine): TickResult {
  switch (before.mode) {
    case 'single': return single(before)
    case 'multi': return multi(before)
    default: return pipeline(before, before.mode === 'checked')
  }
}

const faulted = (before: Machine, token: Token): TickResult =>
  ({ ok: false, fault: { ...token.fault!, cycle: before.cycle + 1, address: token.address } })

interface Outcome {
  readonly occupants: Occupants
  readonly gates: Record<Stage, Gate>
  readonly phase?: number
  readonly nextId: number
  readonly events?: EventRecord[]
  readonly discarded?: Token[]
  readonly retired: Token | null
}
const commit = (d: Draft, o: Outcome): TickResult => ({
  ok: true,
  machine: {
    cycle: d.before.cycle + 1, mode: d.before.mode, regs: d.regs, memory: d.memory, latches: d.latches, signals: d.signals,
    occupants: o.occupants, phase: o.phase ?? 0, storedWord: d.storedWord, held: new Map(), nextId: o.nextId,
  },
  observation: { gates: o.gates, used: d.used, writes: d.writes, events: o.events ?? [], retired: o.retired, discarded: o.discarded ?? [] },
})

function single(before: Machine): TickResult {
  const d = new Draft(before)
  drivePC(d)
  const fetched = fetch(d, before.nextId, true)
  const decoded = decodeStage(d, fetched, true)!
  execute(d, decoded)
  const token = memoryStage(d, decoded)!
  if (token.fault) return faulted(before, token)
  writeback(d, token)
  return commit(d, {
    occupants: { IF: token, ID: token, EX: token, MEM: token, WB: token },
    gates: { IF: 'advance', ID: 'advance', EX: 'advance', MEM: 'advance', WB: 'advance' },
    nextId: before.nextId + 1, retired: token,
  })
}

function multi(before: Machine): TickResult {
  const d = new Draft(before)
  const stage = STAGES[before.phase]!
  let nextId = before.nextId
  let token: Token | null = before.phase ? before.occupants[STAGES[before.phase - 1]!] : null
  switch (stage) {
    case 'IF': drivePC(d); token = fetch(d, nextId++, true); break
    case 'ID': token = decodeStage(d, token, true); break
    case 'EX': execute(d, token); break
    case 'MEM': token = memoryStage(d, token); break
    case 'WB':
      if (token?.fault) return faulted(before, token)
      writeback(d, token)
  }
  return commit(d, {
    occupants: { ...noOccupants, [stage]: token }, gates: { ...idle(), [stage]: 'advance' },
    phase: (before.phase + 1) % 5, nextId, retired: stage === 'WB' ? token : null,
  })
}

/** Why the instruction in ID must wait for an older one. */
function dependencies(consumer: Token | null, producer: Token | null): EventRecord[] {
  const reader = consumer && decode(consumer.word)
  const writer = producer && decode(producer.word)
  if (!reader || !writer) return []
  const events: EventRecord[] = []
  if (writer.writes) {
    const register = registerField(producer.word, writer.writes)
    if (reader.reads.some(kind => registerField(consumer.word, kind) === register))
      events.push({ kind: 'dependency', resource: 'register', register, consumer, producer })
  }
  if (reader.usesStack && writer.usesStack) events.push({ kind: 'dependency', resource: 'stack', register: null, consumer, producer })
  if (reader.readsStatus && writer.writesStatus) events.push({ kind: 'dependency', resource: 'status', register: null, consumer, producer })
  return events
}

function pipeline(before: Machine, checked: boolean): TickResult {
  const d = new Draft(before)
  const old = before.occupants
  const events: EventRecord[] = []
  const discarded: Token[] = []
  if (old.MEM?.fault) return faulted(before, old.MEM)

  let stall = false
  let restart: Word | null = null
  /** Older occupants that must be discarded because their code changed. */
  let kill = { IF: false, ID: false, EX: false }
  const waiting = checked && Boolean(old.EX?.taken || old.MEM?.taken)
  if (checked) {
    for (const producer of [old.ID, old.EX, old.MEM]) events.push(...dependencies(old.IF, producer))
    stall = events.length > 0
    // A store that reached MEM last cycle may have changed an instruction already fetched.
    if (before.storedWord !== null) {
      const victim = (['EX', 'ID', 'IF'] as const).find(stage => old[stage] && (old[stage]!.address & ~3) >>> 0 === before.storedWord)
      if (victim) {
        restart = old[victim]!.address
        kill = { EX: victim === 'EX', ID: victim !== 'IF', IF: true }
        events.push({ kind: 'overwrite', token: old[victim]! })
      }
    }
  }
  const survive = (stage: 'IF' | 'ID' | 'EX'): Token | null => {
    const token = old[stage]
    if (!token || !kill[stage]) return token
    discarded.push(token)
    return null
  }
  const inEX = survive('EX')
  const inID = survive('ID')
  const inIF = survive('IF')
  if (kill.EX) d.clear(3)
  if (kill.ID) d.clear(2)
  if (kill.IF) { d.clear(1); stall = false }

  const holdFetch = stall || waiting
  // Older instructions go first, so each stage still reads the previous contents of its latch.
  drivePC(d)
  writeback(d, old.MEM, restart === null && holdFetch && !old.MEM?.taken, restart)
  const MEM = memoryStage(d, inEX)
  execute(d, inID)
  const decoded = decodeStage(d, inIF, !stall)
  let ID = stall ? null : decoded
  let nextId = before.nextId
  const fetched = fetch(d, nextId, !holdFetch)
  let IF: Token | null = stall ? inIF : null
  if (!holdFetch) { IF = fetched; nextId++ }
  const gates: Record<Stage, Gate> = {
    IF: stall || waiting ? 'hold' : 'advance', ID: stall ? 'hold' : ID ? 'advance' : 'idle',
    EX: inID ? 'advance' : 'idle', MEM: inEX ? 'advance' : 'idle', WB: old.MEM ? 'advance' : 'idle',
  }
  const clear = (stage: 'IF' | 'ID') => {
    const token = stage === 'IF' ? IF : ID
    if (token) discarded.push(token)
    if (stage === 'IF') { IF = null; d.clear(1) } else { ID = null; d.clear(2) }
    gates[stage] = 'clear'
  }

  if (stall) d.clear(2)
  if (restart !== null) {
    clear('IF')
    clear('ID')
    if (kill.ID) { d.clear(3); gates.EX = 'clear' }
    if (kill.EX) { d.clear(4); gates.MEM = 'clear' }
  }
  if (checked && inID?.taken) {
    clear('IF')
    clear('ID')
    events.push({ kind: 'branch', token: inID })
  }
  return commit(d, { occupants: { IF, ID, EX: inID, MEM, WB: old.MEM }, gates, nextId, events, discarded, retired: old.MEM })
}

export type Edit =
  | { readonly kind: 'gpr'; readonly index: number; readonly value: Word }
  | { readonly kind: 'pc' | 'sp' | 'status' | 'hi' | 'lo'; readonly value: Word }
  | { readonly kind: 'memory'; readonly address: Word; readonly bytes: readonly number[] }
  | { readonly kind: 'latch'; readonly id: LatchId; readonly value: number | bigint }
  /** A null value releases a held signal. */
  | { readonly kind: 'signal'; readonly id: SignalId; readonly value: number | bigint | null }
export type EditResult = { readonly ok: true; readonly machine: Machine } | { readonly ok: false; readonly reason: 'out-of-range' | 'misaligned' }

const fits = (value: number | bigint, width: number): boolean =>
  width === 64 ? typeof value === 'bigint' && value >= 0n && value < 1n << 64n
    : typeof value === 'number' && Number.isInteger(value) && value >= 0 && value < 2 ** width

/** Applies a user change to a paused machine without running a cycle. */
export function intervene(before: Machine, edit: Edit): EditResult {
  const bad = (reason: 'out-of-range' | 'misaligned'): EditResult => ({ ok: false, reason })
  const done = (change: Partial<Machine>): EditResult => ({ ok: true, machine: { ...before, ...change } })
  switch (edit.kind) {
    case 'gpr': {
      if (!fits(edit.index, 5) || !fits(edit.value, 32)) return bad('out-of-range')
      const gpr = before.regs.gpr.slice()
      gpr[edit.index] = edit.value
      return done({ regs: { ...before.regs, gpr } })
    }
    case 'pc':
      if (!fits(edit.value, 32)) return bad('out-of-range')
      if (edit.value % 4) return bad('misaligned')
      return done({ regs: { ...before.regs, pc: edit.value }, occupants: noOccupants, latches: emptyLatches(), phase: 0, storedWord: null })
    case 'sp': case 'status': case 'hi': case 'lo':
      if (!fits(edit.value, edit.kind === 'status' ? 4 : 32)) return bad('out-of-range')
      if (edit.kind === 'sp' && edit.value % 4) return bad('misaligned')
      return done({ regs: { ...before.regs, [edit.kind]: edit.value } })
    case 'memory':
      if (!fits(edit.address, 32) || edit.address + edit.bytes.length > 2 ** 32 || !edit.bytes.every(byte => fits(byte, 8))) return bad('out-of-range')
      return done({ memory: before.memory.write(edit.address, edit.bytes) })
    case 'latch': {
      if (!fits(edit.value, LATCHES[edit.id].width)) return bad('out-of-range')
      const latches = { ...before.latches, [edit.id]: edit.value }
      if (edit.id !== 'ST1Instruccion') return done({ latches })
      // The latched word is the instruction waiting in ID, so its identity changes with it.
      const word = edit.value as Word
      const waiting = before.occupants.IF
      if (before.mode === 'single' || (before.mode === 'multi' && before.phase !== 1)) return done({ latches })
      const token: Token = waiting ? { ...waiting, word } : { id: before.nextId, address: (before.latches.ST1PC - 4) >>> 0, word, taken: false, fault: null }
      return done({ latches, occupants: { ...before.occupants, IF: token }, nextId: before.nextId + (waiting ? 0 : 1) })
    }
    case 'signal': {
      const held = new Map(before.held)
      if (edit.value === null) held.delete(edit.id)
      else if (!fits(edit.value, SIGNALS[edit.id].width)) return bad('out-of-range')
      else held.set(edit.id, edit.value)
      return done({ held })
    }
  }
}
