import { alu, ALU } from './alu'
import { add32, field, flags, low, merge, signExtend, widthOf, type Word } from './bits'
import { SIGNALS, type LatchId, type SignalId } from './datapath'
import { decode, formatOf } from './isa'
import type { Memory } from './memory'
import type { FaultCause, Latches, Machine, Registers, Signals, Token, Write, WriteTarget } from './state'

type Mutable<T> = { -readonly [K in keyof T]: T[K] }

/** Private working copy of one cycle. Nothing here is visible until the cycle is complete. */
export class Draft {
  readonly regs: Mutable<Registers>
  readonly latches: Latches
  readonly signals: Signals
  readonly used = new Set<SignalId | LatchId>()
  readonly writes: Write[] = []
  memory: Memory
  storedWord: Word | null = null
  private ownsGpr = false

  constructor(readonly before: Machine) {
    this.regs = { ...before.regs }
    this.latches = { ...before.latches }
    this.signals = { ...before.signals }
    this.memory = before.memory
  }

  /** Drives a signal. A held value replaces the computed one for every consumer. */
  drive<K extends SignalId>(id: K, value: Signals[K]): Signals[K] {
    const held = this.before.held.get(id) as Signals[K] | undefined
    const next = held ?? (typeof value === 'number' ? (low(value, SIGNALS[id].width) as Signals[K]) : value)
    this.signals[id] = next
    return next
  }
  use(...ids: (SignalId | LatchId)[]): void {
    for (const id of ids) this.used.add(id)
  }
  record(target: WriteTarget, before: Word, after: Word, token: Token | null): void {
    this.writes.push({ target, before, after, token: token?.id ?? null })
  }
  setRegister(kind: 'pc' | 'sp' | 'status' | 'hi' | 'lo', value: Word, token: Token | null): void {
    this.record({ kind }, this.regs[kind], value, token)
    this.regs[kind] = value
  }
  setGpr(index: number, value: Word, token: Token | null): void {
    if (!this.ownsGpr) {
      this.regs.gpr = this.regs.gpr.slice()
      this.ownsGpr = true
    }
    this.record({ kind: 'gpr', index }, this.regs.gpr[index]!, value, token)
    this.regs.gpr[index] = value
  }
  clear(stage: 1 | 2 | 3 | 4): void {
    const latches = this.latches as Record<string, number | bigint>
    for (const id of Object.keys(latches)) if (id.startsWith(`ST${stage}`)) latches[id] = typeof latches[id] === 'bigint' ? 0n : 0
  }
}

/** Puts the PC on the fetch paths. The pipelines do this before WB changes the PC. */
export function drivePC(d: Draft): void {
  const adder = d.drive('PCSumador', d.regs.pc)
  d.drive('SumadorST1PC', add32(adder, 4))
  d.drive('PCDireccion', d.regs.pc)
}

export function fetch(d: Draft, id: number, accept: boolean): Token {
  const address = d.drive('busDireccion', d.signals.PCDireccion)
  d.drive('busDirecciones', address)
  const data = d.drive('busDatos', d.memory.read32((address & ~3) >>> 0))
  const word = d.drive('DatoInstruc', d.drive('busDato', data))
  if (accept) {
    d.latches.ST1PC = d.signals.SumadorST1PC
    d.latches.ST1Instruccion = word
    d.use('PCDireccion', 'PCSumador', 'SumadorST1PC', 'busDireccion', 'busDirecciones', 'busDatos', 'busDato', 'DatoInstruc', 'ST1PC', 'ST1Instruccion')
  }
  const fault: FaultCause | null = address % 4 ? { code: 'misaligned-fetch', stage: 'IF', value: address } : null
  return { id, address, word, taken: false, fault }
}

const ALU_BY_BASE: Record<string, number> = {
  ADD: ALU.add, ADDI: ALU.add, SUB: ALU.sub, SUBI: ALU.sub, MULU: ALU.mulu, MULS: ALU.muls, DIVU: ALU.divu, DIVS: ALU.divs,
  SHIFTL: ALU.shiftl, SHIFTR: ALU.shiftr, ROTL: ALU.rotl, ROTR: ALU.rotr, AND: ALU.and, ANDI: ALU.and, OR: ALU.or, ORI: ALU.or, NOT: ALU.not,
  PUSH: ALU.sub, POP: ALU.add, RET: ALU.add, JUMPR: ALU.add, JSUBR: ALU.add, LOADST: ALU.add, STOREST: ALU.add,
}
const CONDITION: Record<string, number> = { JAC: 8, JSAC: 8, JOV: 4, JSOV: 4, JZ: 2, JSZ: 2, JNEG: 1, JSNEG: 1 }
const ALWAYS = new Set(['JUMP', 'JSUB', 'JUMPR', 'JSUBR', 'RET'])
const CALLS = new Set(['JSUB', 'JSUBR', 'JSAC', 'JSOV', 'JSZ', 'JSNEG'])
const SHIFTS = new Set(['SHIFTL', 'SHIFTR', 'ROTL', 'ROTR'])
const WIDE = new Set(['MULU', 'MULS', 'DIVU', 'DIVS'])

/** Decodes ST1 and reads operands. Fields reach ST2 only if the instruction may advance. */
export function decodeStage(d: Draft, token: Token | null, accept: boolean): Token | null {
  const L = d.latches
  const word = d.drive('ST1InstControl', L.ST1Instruccion)
  const nextPC = d.drive('ST1PCST2PC', L.ST1PC)
  const ra = d.drive('busOp1', field(word, 25, 21))
  const rb = d.drive('busOp2', field(word, 20, 16))
  const op1 = d.drive('regST2Op1', d.regs.gpr[ra]!)
  const op2 = d.drive('regST2Op2', d.regs.gpr[rb]!)
  const sp = d.drive('RegPilaST2RegPila', d.regs.sp)
  const status = d.drive('RegEstadoST2RegEstado', d.regs.status)
  const condition = d.drive('RegEstadoUControl', status)

  const instruction = decode(word)
  const base = instruction?.base ?? 'NOP'
  const suffix = instruction?.suffix ?? ''
  const format = formatOf(word)
  const branch = format === 'C' && base !== 'NOP'
  const absolute = instruction?.operands.includes('address') ?? false
  const multiply = base === 'MULU' || base === 'MULS'
  const taken = ALWAYS.has(base) || (condition & (CONDITION[base] ?? 0)) !== 0
  const call = CALLS.has(base) && taken
  const stackPointer = base === 'PUSH' || base === 'POP' || base === 'RET'

  const aluOp = base === 'RETE' || base === 'NOP' || absolute ? ALU.pass : branch || base === 'LOAD' || base === 'STORE' ? ALU.add : (ALU_BY_BASE[base] ?? ALU.pass)
  const named = suffix === 'b' || base === 'LOADST' || base === 'STOREST' ? 0
    : suffix === 'hw' || base === 'ANDI' || base === 'ORI' || base === 'MOVEI' ? 1 : 2
  const size = multiply ? Math.min(named + 1, 2) : named
  const aluSize = branch || stackPointer || ['LOAD', 'STORE', 'LOADST', 'STOREST'].includes(base) ? 2 : named
  const immediate = absolute ? word & 0xffff : format === 'B' ? signExtend(word, 16) : format === 'C' ? signExtend(word, 26) : field(word, 10, 6)
  const destination = format === 'A' ? field(word, 15, 11) : format === 'B' ? rb : 0

  const mux1 = stackPointer ? 2 : branch || base === 'NOP' ? 0 : 1
  const mux2 = stackPointer ? 3 : branch || base === 'JUMPR' || base === 'JSUBR' ? 1 : format === 'B' || SHIFTS.has(base) || base === 'NOP' ? 0 : 2
  const control3 = (mux1 << 3) | (mux2 << 1) | (base === 'STOREST' ? 1 : 0)

  const mux4 = base === 'PUSH' || CALLS.has(base) ? 2 : absolute || base === 'NOP' ? 0 : 1
  const mux3 = base === 'STOREST' || base === 'LOADST' ? 1 : base === 'STORE' || base === 'PUSH' ? 2 : 0
  const writeMemory = base === 'STORE' || base === 'STOREST' || base === 'PUSH' || call
  const control4 = ((WIDE.has(base) ? 1 : 0) << 5) | (mux4 << 3) | (mux3 << 1) | (writeMemory ? 1 : 0)

  const mux6 = base === 'MOVELO' || base === 'NOP' ? 0 : base === 'MOVEHI' ? 1 : base === 'MOVEI' ? 2
    : base === 'MOVE' || base === 'PUSH' || base === 'STORE' ? 3 : base === 'LOAD' || base === 'POP' ? 5 : 4
  const mux5 = base === 'MOVEIST' || base === 'NOP' ? 0 : base === 'LOADST' ? 1
    : ['LOAD', 'STORE', 'PUSH', 'POP', 'MOVE', 'MOVEI', 'MOVEHI', 'MOVELO'].includes(base) ? 2 : 3
  const mux7 = base === 'RET' ? 2 : taken ? 1 : 0
  const control5 = (mux6 << 8) | (mux5 << 6) | (mux7 << 4) | ((instruction?.writes ? 1 : 0) << 3)
    | ((instruction?.writesStatus ? 1 : 0) << 2) | ((stackPointer || call ? 1 : 0) << 1) | (CALLS.has(base) ? 1 : 0)

  const values = {
    ST2PC: nextPC, ST2Op1: op1, ST2Op2: op2, ST2RegPila: sp, ST2RegEstado: status,
    ST2ALUOp: d.drive('controlST2ALUOp', aluOp),
    ST2OpInmediato: d.drive('controlST2OpInmediato', immediate),
    ST2Tamanyo: d.drive('controlST2Tamanyo', size),
    ST2TamanyoALU: d.drive('controlST2TamanyoALU', aluSize),
    ST2RegResul: d.drive('controlST2RegResul', destination),
    ST2ControlST3: d.drive('UControlST2ControlST3', control3),
    ST2ControlST4: d.drive('UControlST2ControlST4', control4),
    ST2ControlST5: d.drive('UControlST2ControlST5', control5),
  }
  if (!accept) return token
  Object.assign(L, values)
  if (!token) return null

  d.use('ST1InstControl', 'ST1Instruccion', 'UControlST2ControlST3', 'UControlST2ControlST4', 'UControlST2ControlST5')
  if (instruction?.reads.includes('a')) d.use('busOp1', 'regST2Op1')
  if (instruction?.reads.includes('b')) d.use('busOp2', 'regST2Op2')
  if (instruction?.operands.some(kind => !['a', 'b', 'd'].includes(kind))) d.use('controlST2OpInmediato')
  if (aluOp !== ALU.pass) d.use('controlST2ALUOp', 'controlST2TamanyoALU')
  if (instruction?.writes) d.use('controlST2RegResul', 'controlST2Tamanyo')
  if (instruction?.usesStack) d.use('RegPilaST2RegPila')
  if (instruction?.readsStatus) d.use('RegEstadoUControl', 'RegEstadoST2RegEstado')
  if (branch || CALLS.has(base)) d.use('ST1PCST2PC')
  return { ...token, word, taken, fault: token.fault ?? (instruction ? null : { code: 'invalid-instruction', stage: 'ID', value: word }) }
}

export function execute(d: Draft, token: Token | null): void {
  const L = d.latches
  const S = d.signals
  const mux1 = d.drive('ControlMUX1', field(L.ST2ControlST3, 4, 3))
  const mux2 = d.drive('ControlMUX2', field(L.ST2ControlST3, 2, 1))
  const keepStatus = d.drive('ControlSelectEstado', L.ST2ControlST3 & 1)
  const operation = d.drive('ST2ALUOpALU', L.ST2ALUOp)
  const size = d.drive('ST2TamanyoALUALU', L.ST2TamanyoALU)
  const shifted = d.drive('SHIFTMUX2', (d.drive('ST2OpInmediatoSHIFT', L.ST2OpInmediato) << 2) >>> 0)
  const left = [d.drive('ST2PCMUX1', L.ST2PC), d.drive('ST2Op1MUX1', L.ST2Op1), d.drive('ST2RegPilaMUX1', L.ST2RegPila)]
  const right = [d.drive('ST2OpInmediatoMUX2', L.ST2OpInmediato), shifted, d.drive('ST2Op2MUX2', L.ST2Op2), d.drive('_4MUX2', 4)]
  const x = d.drive('MUX1ALU', left[mux1] ?? S.MUX1ALU)
  const y = d.drive('MUX2ALU', right[mux2]!)
  const result = alu(operation, widthOf(size), x, y)
  const value = d.drive('ALUST3ALUResul', result.value)
  const computed = d.drive('ALUSelectEstado', result.status)
  const sampled = d.drive('ST2RegEstadoSelectEstado', L.ST2RegEstado)

  Object.assign(L, {
    ST3PC: d.drive('ST2PCST3PC', L.ST2PC),
    ST3OpInmediato: d.drive('ST2OpInmediatoST3OpInmediato', L.ST2OpInmediato),
    ST3ALUResul: value,
    ST3Op2: d.drive('ST2Op2ST3Op2', L.ST2Op2),
    ST3RegPila: d.drive('ST2RegPilaST3RegPila', L.ST2RegPila),
    ST3RegResul: d.drive('ST2RegResulST3RegResul', L.ST2RegResul),
    ST3RegEstado: d.drive('SelectEstadoST3RegEstado', keepStatus ? sampled : computed),
    ST3Tamanyo: d.drive('ST2TamanyoST3Tamanyo', L.ST2Tamanyo),
    ST3ControlST4: d.drive('ST2ControlST4ST3ControlST4', L.ST2ControlST4),
    ST3ControlST5: d.drive('ST2ControlST5ST3ControlST5', L.ST2ControlST5),
  } satisfies Partial<Latches>)

  if (!token) return
  const base = decode(token.word)?.base
  if (operation !== ALU.pass) {
    d.use('ST2ALUOpALU', 'ST2TamanyoALUALU', 'ControlMUX1', 'ControlMUX2', 'MUX1ALU', 'MUX2ALU', 'ALUST3ALUResul', 'ALUSelectEstado', 'ST3ALUResul')
    d.use(...(([['ST2PCMUX1', 'ST2PC'], ['ST2Op1MUX1', 'ST2Op1'], ['ST2RegPilaMUX1', 'ST2RegPila']][mux1] ?? []) as (SignalId | LatchId)[]))
    d.use(...([['ST2OpInmediatoMUX2', 'ST2OpInmediato'], ['ST2OpInmediatoSHIFT', 'SHIFTMUX2', 'ST2OpInmediato'], ['ST2Op2MUX2', 'ST2Op2'], ['_4MUX2']][mux2] as (SignalId | LatchId)[]))
  }
  if (base === 'MOVEI' || base === 'MOVEIST' || base === 'LOAD' || base === 'STORE') d.use('ST2OpInmediatoST3OpInmediato')
  if (base === 'MOVE' || base === 'STORE' || base === 'PUSH') d.use('ST2Op2ST3Op2')
  if (keepStatus) d.use('ST2RegEstadoSelectEstado', 'ST2RegEstado', 'SelectEstadoST3RegEstado', 'ControlSelectEstado')
}

const accessesMemory = (token: Token): boolean => {
  const base = decode(token.word)?.base ?? ''
  return ['LOAD', 'STORE', 'LOADST', 'STOREST', 'PUSH', 'POP', 'RET'].includes(base) || (CALLS.has(base) && token.taken)
}

export function memoryStage(d: Draft, token: Token | null): Token | null {
  const L = d.latches
  const S = d.signals
  const control = L.ST3ControlST4
  const high = d.drive('ST3ALUResulRHI', Number(L.ST3ALUResul >> 32n))
  const lowHalf = d.drive('ST3ALUResulRLO', Number(L.ST3ALUResul & 0xffff_ffffn))
  const result = d.drive('ST3ALUResulST4ALUResul', lowHalf)
  const writeLO = d.drive('ControlEscribirRLO', control >>> 5)
  const writeHI = d.drive('ControlEscribirRHI', writeLO)
  const mux4 = d.drive('ControlMUX4', field(control, 4, 3))
  const mux3 = d.drive('ControlMUX3', field(control, 2, 1))
  const writeMemory = d.drive('ControlEscribirMemoria', control & 1)

  if (writeLO) { d.setRegister('lo', lowHalf, token); d.use('ControlEscribirRLO', 'ST3ALUResulRLO', 'ST3ALUResul') }
  if (writeHI) { d.setRegister('hi', high, token); d.use('ControlEscribirRHI', 'ST3ALUResulRHI', 'ST3ALUResul') }

  const sp = d.drive('ST3RegPilaST4RegPila', L.ST3RegPila)
  const status = d.drive('ST3RegEstadoST4RegEstado', L.ST3RegEstado)
  const op2 = d.drive('ST3Op2ST4Op2', L.ST3Op2)
  const immediate = d.drive('ST3OpInmediatoST4OpInmediato', L.ST3OpInmediato)
  const size = d.drive('ST3TamanyoDecod', d.drive('ST3TamanyoST4Tamanyo', L.ST3Tamanyo))
  const addresses = [d.drive('ST3OpInmediatoMUX4', L.ST3OpInmediato), d.drive('ST3ALUResulMUX4', result), d.drive('ST3RegPilaMUX4', sp)]
  const data = [d.drive('ST3PCMUX3', L.ST3PC), d.drive('ST3RegEstadoMUX3', L.ST3RegEstado), d.drive('ST3Op2MUX3', L.ST3Op2)]
  const address = d.drive('busDireccion2', d.drive('MUX4busDireccion2', addresses[mux4] ?? S.MUX4busDireccion2))
  const outgoing = d.drive('MUX3busDato2', data[mux3] ?? S.MUX3busDato2)

  // Byte enables, from the most significant byte of the word at the left.
  const enables = d.drive('DecodBytes', size === 2 ? 0b1111 : size === 1 ? (address & 2 ? 0b0011 : 0b1100) : 0b1000 >>> (address & 3))
  d.drive('bytesAct', enables)
  const aligned = d.drive('busDireccion2Mem', (address & ~3) >>> 0)
  d.drive('busDirecciones2', aligned)
  d.drive('palabraEscritaUControl', aligned)
  const lanes = [0, 1, 2, 3].filter(i => enables & (8 >>> i))
  const laneMask = lanes.reduce((m, i) => (m | (0xff << (24 - 8 * i))) >>> 0, 0)
  const shift = lanes.length ? 24 - 8 * lanes.at(-1)! : 0

  const access = token !== null && accessesMemory(token)
  const unit = size === 2 ? 4 : size === 1 ? 2 : 1
  let next = token
  if (access && !token.fault && address % unit) {
    next = { ...token, fault: { code: 'misaligned-access', stage: 'MEM', value: address } }
  } else if (writeMemory && !token?.fault) {
    const cell = d.drive('busDato2Mem', ((d.drive('busDato2', outgoing) << shift) & laneMask) >>> 0)
    const before = d.memory.read32(aligned)
    const after = ((before & ~laneMask) | (cell & laneMask)) >>> 0
    d.memory = d.memory.write(add32(aligned, lanes[0] ?? 0), lanes.map(i => (after >>> (24 - 8 * i)) & 255))
    const part = (word: Word) => (word & laneMask) >>> shift >>> 0
    d.record({ kind: 'memory', address: add32(aligned, lanes[0] ?? 0), size: lanes.length }, low(part(before), 8 * lanes.length), low(part(after), 8 * lanes.length), token)
    d.storedWord = aligned
  } else {
    const cell = d.drive('busDato2Mem', (d.memory.read32(aligned) & laneMask) >>> 0)
    d.drive('busDato2', cell >>> shift)
  }
  d.drive('busDatos2', S.busDato2Mem)

  Object.assign(L, {
    ST4OpInmediato: immediate, ST4Op2: op2, ST4RegEstado: status, ST4ALUResul: result, ST4RegPila: sp,
    ST4DatoLeido: d.drive('busDato2ST4DatoLeido', S.busDato2),
    ST4Tamanyo: S.ST3TamanyoST4Tamanyo,
    ST4RegResul: d.drive('ST3RegResulST4RegResul', L.ST3RegResul),
    ST4RHI: d.drive('RHIST4RHI', d.regs.hi),
    ST4RLO: d.drive('RLOST4RL0', d.regs.lo),
    ST4ControlST5: d.drive('ST3ControlST5ST4ControlST5', L.ST3ControlST5),
  } satisfies Partial<Latches>)

  if (access) {
    d.use('ST3TamanyoDecod', 'ST3Tamanyo', 'DecodBytes', 'bytesAct', 'MUX4busDireccion2', 'busDireccion2', 'busDireccion2Mem', 'busDirecciones2', 'busDatos2', 'busDato2', 'busDato2Mem', 'ControlMUX4', 'ControlEscribirMemoria')
    d.use(...([['ST3OpInmediatoMUX4', 'ST3OpInmediato'], ['ST3ALUResulMUX4', 'ST3ALUResul'], ['ST3RegPilaMUX4', 'ST3RegPila']][mux4] ?? []) as (SignalId | LatchId)[])
    if (writeMemory) d.use('MUX3busDato2', 'ControlMUX3', 'palabraEscritaUControl', ...([['ST3PCMUX3', 'ST3PC'], ['ST3RegEstadoMUX3', 'ST3RegEstado'], ['ST3Op2MUX3', 'ST3Op2']][mux3] ?? []) as (SignalId | LatchId)[])
    else d.use('busDato2ST4DatoLeido', 'ST4DatoLeido')
  }
  if (token) {
    const base = decode(token.word)?.base
    if (base === 'MOVE') d.use('ST3Op2ST4Op2')
    if (base === 'MOVEI' || base === 'MOVEIST') d.use('ST3OpInmediatoST4OpInmediato')
    if (ALU_BY_BASE[base ?? ''] && !access) d.use('ST3ALUResulST4ALUResul')
  }
  return next
}

/** Commits results. `lockPC` freezes the PC and `restart` overrides its next value. */
export function writeback(d: Draft, token: Token | null, lockPC = false, restart: Word | null = null): void {
  const L = d.latches
  const S = d.signals
  const control = L.ST4ControlST5
  const mux6 = d.drive('ControlMUX6', field(control, 10, 8))
  const mux5 = d.drive('ControlMUX5', field(control, 7, 6))
  const mux7 = d.drive('ControlMUX7', field(control, 5, 4))
  const writeRegister = d.drive('ControlEscribirRegistro', field(control, 3, 3))
  const writeStatus = d.drive('ControlEscribirRegEstado', field(control, 2, 2))
  const writeSP = d.drive('ControlEscribirRegPila', field(control, 1, 1))
  const mux8 = d.drive('ControlMUX8', control & 1)

  const targets = [d.drive('PC4MUX7', S.SumadorST1PC), d.drive('ST4ALUResulMUX7', L.ST4ALUResul), d.drive('ST4DatoLeidoMUX7', L.ST4DatoLeido)]
  const target = d.drive('MUX7MUX10', targets[mux7] ?? S.MUX7MUX10)
  const restartPC = d.drive('UControlNPC', restart ?? S.UControlNPC)
  const normal = d.drive('UControlSelecMUX10', restart === null ? 1 : 0)
  const locked = d.drive('bloqueoPC', lockPC ? 1 : 0)
  const nextPC = d.drive('MUX10PC', normal ? target : restartPC)
  if (!locked) {
    d.setRegister('pc', nextPC, token)
    d.use('MUX10PC', normal ? 'MUX7MUX10' : 'UControlNPC')
    if (normal) d.use((['PC4MUX7', 'ST4ALUResulMUX7', 'ST4DatoLeidoMUX7'] as const)[mux7] ?? 'MUX7MUX10')
  }

  const lowered = d.drive('RESTMUX8', add32(d.drive('ST4RegPilaREST', L.ST4RegPila), -4))
  const moved = d.drive('ST4ALUResulMUX8', L.ST4ALUResul)
  const nextSP = d.drive('MUX8RegPila', mux8 ? lowered : moved)
  if (writeSP) {
    d.setRegister('sp', nextSP, token)
    d.use('MUX8RegPila', 'ControlMUX8', 'ControlEscribirRegPila', ...(mux8 ? (['RESTMUX8', 'ST4RegPilaREST', 'ST4RegPila'] as const) : (['ST4ALUResulMUX8', 'ST4ALUResul'] as const)))
  }

  const results = [
    d.drive('ST4RLOMUX6', L.ST4RLO), d.drive('ST4RHIMUX6', L.ST4RHI), d.drive('ST4OpInmediatoMUX6', L.ST4OpInmediato),
    d.drive('ST4Op2MUX6', L.ST4Op2), d.drive('ST4ALUResulMUX6', L.ST4ALUResul), d.drive('ST4DatoLeidoMUX6', L.ST4DatoLeido),
  ]
  const result = d.drive('MUX6Registros', results[mux6] ?? S.MUX6Registros)
  const index = d.drive('ST4RegResulOpResul', L.ST4RegResul)
  const size = widthOf(d.drive('ST4TamanyoRegistros', L.ST4Tamanyo))
  if (writeRegister) {
    d.setGpr(index, merge(d.regs.gpr[index]!, result, size), token)
    d.use('MUX6Registros', 'ST4TamanyoRegistros', 'ST4RegResulOpResul', 'ControlEscribirRegistro', 'ControlMUX6')
    d.use(...(([['ST4RLOMUX6', 'ST4RLO'], ['ST4RHIMUX6', 'ST4RHI'], ['ST4OpInmediatoMUX6', 'ST4OpInmediato'], ['ST4Op2MUX6', 'ST4Op2'], ['ST4ALUResulMUX6', 'ST4ALUResul'], ['ST4DatoLeidoMUX6', 'ST4DatoLeido']][mux6] ?? []) as (SignalId | LatchId)[]))
  }

  const width = widthOf(d.drive('ST4TamanyoGenRegEst', L.ST4Tamanyo))
  const observed = low(d.drive('MUX6GenRegEst', result), width)
  const generated = d.drive('GenRegEstMUX5', flags(false, false, observed === 0, observed >= 2 ** (width - 1)))
  const statuses = [d.drive('ST4OpInmediatoMUX5', L.ST4OpInmediato), d.drive('ST4DatoLeidoMUX5', L.ST4DatoLeido), generated, d.drive('ST4RegEstadoMUX5', L.ST4RegEstado)]
  const status = d.drive('MUX5RegEstado', statuses[mux5]!)
  if (writeStatus) {
    d.setRegister('status', status, token)
    d.use('MUX5RegEstado', 'ControlMUX5', 'ControlEscribirRegEstado')
    d.use(...(([['ST4OpInmediatoMUX5'], ['ST4DatoLeidoMUX5'], ['MUX6GenRegEst', 'GenRegEstMUX5', 'ST4TamanyoGenRegEst'], ['ST4RegEstadoMUX5', 'ST4RegEstado']][mux5]) as (SignalId | LatchId)[]))
  }
}
