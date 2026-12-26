import type { Word } from './bits'
import { LATCHES, SIGNALS, type LatchId, type SignalId } from './datapath'
import type { Memory } from './memory'

export type Mode = 'single' | 'multi' | 'unchecked' | 'checked'
export const STAGES = ['IF', 'ID', 'EX', 'MEM', 'WB'] as const
export type Stage = (typeof STAGES)[number]

/** Only the 64-bit ALU result needs a bigint. */
export type Latches = { [K in LatchId]: K extends 'ST3ALUResul' ? bigint : number }
export type Signals = { [K in SignalId]: K extends 'ALUST3ALUResul' ? bigint : number }

export type FaultCode = 'invalid-instruction' | 'misaligned-access' | 'misaligned-fetch'
export interface FaultCause {
  readonly code: FaultCode
  readonly stage: Stage
  /** The raw word or the failing address. */
  readonly value: Word
}
export interface Fault extends FaultCause {
  readonly cycle: number
  readonly address: Word
}

/** One fetched instance of an instruction. */
export interface Token {
  readonly id: number
  readonly address: Word
  readonly word: Word
  /** Set in ID when the instruction will redirect PC. */
  readonly taken: boolean
  /** Recorded where it happens and raised in WB, once older instructions are complete. */
  readonly fault: FaultCause | null
}
export type Occupants = Readonly<Record<Stage, Token | null>>

export interface Registers {
  readonly gpr: Uint32Array
  readonly pc: Word
  readonly sp: Word
  /** C V Z N. */
  readonly status: number
  readonly hi: Word
  readonly lo: Word
}

/** Complete state after a clock cycle. Treat everything inside as immutable. */
export interface Machine {
  readonly cycle: number
  readonly mode: Mode
  readonly regs: Registers
  readonly memory: Memory
  readonly latches: Readonly<Latches>
  readonly signals: Readonly<Signals>
  readonly occupants: Occupants
  /** Multicycle: stages already completed by the current instruction, 0 to 4. */
  readonly phase: number
  /** Word address stored by the last MEM, watched for changes to instructions in flight. */
  readonly storedWord: Word | null
  /** Signal edits applied during the next cycle only. */
  readonly held: ReadonlyMap<SignalId, number | bigint>
  readonly nextId: number
}

export type WriteTarget = { readonly kind: 'gpr'; readonly index: number }
  | { readonly kind: 'pc' | 'sp' | 'status' | 'hi' | 'lo' }
  | { readonly kind: 'memory'; readonly address: Word; readonly size: number }
export interface Write {
  readonly target: WriteTarget
  readonly before: Word
  readonly after: Word
  readonly token: number | null
}

export type EventRecord =
  | { readonly kind: 'dependency'; readonly resource: 'register' | 'status' | 'stack'; readonly register: number | null; readonly consumer: Token; readonly producer: Token }
  | { readonly kind: 'branch'; readonly token: Token }
  | { readonly kind: 'overwrite'; readonly token: Token }

export type Gate = 'advance' | 'hold' | 'clear' | 'idle'
/** What happened during the cycle that produced a machine state. */
export interface Observation {
  readonly gates: Readonly<Record<Stage, Gate>>
  /** Signals and pipeline fields that contributed to a result this cycle. */
  readonly used: ReadonlySet<SignalId | LatchId>
  readonly writes: readonly Write[]
  readonly events: readonly EventRecord[]
  readonly retired: Token | null
  readonly discarded: readonly Token[]
}

export type TickResult =
  | { readonly ok: true; readonly machine: Machine; readonly observation: Observation }
  | { readonly ok: false; readonly fault: Fault }

export const emptyLatches = (): Latches =>
  Object.fromEntries(Object.entries(LATCHES).map(([id, { width }]) => [id, width === 64 ? 0n : 0])) as Latches
export const emptySignals = (): Signals =>
  Object.fromEntries(Object.entries(SIGNALS).map(([id, { width }]) => [id, width === 64 ? 0n : 0])) as Signals
export const noOccupants: Occupants = { IF: null, ID: null, EX: null, MEM: null, WB: null }
