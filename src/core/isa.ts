import { field, signExtend, type Word } from './bits'

export type Format = 'A' | 'B' | 'C'
export type Suffix = '' | 'b' | 'hw' | 'w'
/** a, b and d are register fields. The rest are immediates. */
export type Operand = 'a' | 'b' | 'd' | 'shift' | 'address' | 'offset' | 'literal' | 'disp16' | 'disp26'

export interface Instruction {
  readonly mnemonic: string
  readonly base: string
  readonly suffix: Suffix
  readonly format: Format
  readonly opcode: number
  readonly ext: number | null
  readonly operands: readonly Operand[]
  /** Register fields the instruction really reads and writes. */
  readonly reads: readonly ('a' | 'b')[]
  readonly writes: 'b' | 'd' | null
  readonly readsStatus: boolean
  readonly writesStatus: boolean
  readonly usesStack: boolean
}

export const isRegister = (kind: Operand): kind is 'a' | 'b' | 'd' => kind === 'a' || kind === 'b' || kind === 'd'

/** Accepted values of each immediate, inclusive. */
export const RANGES: Record<Exclude<Operand, 'a' | 'b' | 'd'>, readonly [number, number]> = {
  shift: [0, 31],
  address: [0, 65535],
  offset: [-32768, 32767],
  literal: [-32768, 65535],
  disp16: [-32768, 32767],
  disp26: [-33554432, 33554431],
}

const list: Instruction[] = []
type Effects = Partial<Pick<Instruction, 'reads' | 'writes' | 'readsStatus' | 'writesStatus' | 'usesStack'>>
const define = (base: string, suffix: Suffix, format: Format, opcode: number, ext: number | null, operands: Operand[], effects: Effects) =>
  list.push({
    mnemonic: suffix ? `${base}.${suffix}` : base, base, suffix, format, opcode, ext, operands,
    reads: [], writes: null, readsStatus: false, writesStatus: true, usesStack: false, ...effects,
  })
/** Three consecutive codes for b, hw and w, in the extension or in the opcode. */
const sized = (base: string, format: Format, opcode: number, ext: number | null, operands: Operand[], effects: Effects) =>
  (['b', 'hw', 'w'] as const).forEach((suffix, i) =>
    define(base, suffix, format, ext === null ? opcode + i : opcode, ext === null ? null : ext + i, operands, effects))

define('NOP', '', 'A', 0, null, [], { writesStatus: false })
sized('MOVE', 'A', 8, 0, ['b', 'd'], { reads: ['b'], writes: 'd' })
define('MOVEHI', '', 'A', 8, 3, ['d'], { writes: 'd' })
define('MOVELO', '', 'A', 8, 4, ['d'], { writes: 'd' })
;['ADD', 'SUB', 'MULU', 'MULS', 'DIVU', 'DIVS'].forEach((op, i) =>
  sized(op, 'A', 9, i * 3, ['a', 'b', 'd'], { reads: ['a', 'b'], writes: 'd' }))
;['AND', 'OR'].forEach((op, i) => sized(op, 'A', 10, i * 3, ['a', 'b', 'd'], { reads: ['a', 'b'], writes: 'd' }))
sized('NOT', 'A', 10, 6, ['a', 'd'], { reads: ['a'], writes: 'd' })
;['SHIFTL', 'SHIFTR', 'ROTL', 'ROTR'].forEach((op, i) =>
  sized(op, 'A', 11, i * 3, ['a', 'shift', 'd'], { reads: ['a'], writes: 'd' }))
sized('PUSH', 'A', 12, 0, ['b'], { reads: ['b'], usesStack: true })
sized('POP', 'A', 12, 3, ['d'], { writes: 'd', usesStack: true })
sized('LOAD', 'B', 32, null, ['address', 'b'], { writes: 'b' })
sized('LOAD', 'B', 35, null, ['a', 'offset', 'b'], { reads: ['a'], writes: 'b' })
sized('STORE', 'B', 41, null, ['b', 'address'], { reads: ['b'] })
sized('STORE', 'B', 44, null, ['b', 'a', 'offset'], { reads: ['a', 'b'] })
define('LOADST', '', 'B', 50, null, ['a', 'offset'], { reads: ['a'] })
define('STOREST', '', 'B', 51, null, ['a', 'offset'], { reads: ['a'], readsStatus: true, writesStatus: false })
define('MOVEI', '', 'B', 52, null, ['literal', 'b'], { writes: 'b' })
define('MOVEIST', '', 'B', 53, null, ['literal'], {})
sized('ADDI', 'B', 54, null, ['a', 'offset', 'b'], { reads: ['a'], writes: 'b' })
sized('SUBI', 'B', 57, null, ['a', 'offset', 'b'], { reads: ['a'], writes: 'b' })
define('ANDI', '', 'B', 60, null, ['a', 'literal', 'b'], { reads: ['a'], writes: 'b' })
define('ORI', '', 'B', 61, null, ['a', 'literal', 'b'], { reads: ['a'], writes: 'b' })
define('JUMPR', '', 'B', 62, null, ['a', 'disp16'], { reads: ['a'], writesStatus: false })
define('JSUBR', '', 'B', 63, null, ['a', 'disp16'], { reads: ['a'], writesStatus: false, usesStack: true })
define('JUMP', '', 'C', 16, null, ['disp26'], { writesStatus: false })
define('JSUB', '', 'C', 17, null, ['disp26'], { writesStatus: false, usesStack: true })
;['JAC', 'JOV', 'JZ', 'JNEG'].forEach((op, i) => define(op, '', 'C', 18 + i, null, ['disp26'], { readsStatus: true, writesStatus: false }))
;['JSAC', 'JSOV', 'JSZ', 'JSNEG'].forEach((op, i) =>
  define(op, '', 'C', 22 + i, null, ['disp26'], { readsStatus: true, writesStatus: false, usesStack: true }))
define('RET', '', 'C', 26, null, [], { writesStatus: false, usesStack: true })
define('RETE', '', 'C', 27, null, [], { writesStatus: false })

export const INSTRUCTIONS: readonly Instruction[] = list

const byCode = new Map(list.map(i => [i.ext === null ? i.opcode << 6 : (i.opcode << 6) | i.ext, i]))
const extended = new Set(list.filter(i => i.ext !== null).map(i => i.opcode))

export const formatOf = (word: Word): Format => (word >>> 31 ? 'B' : (word >>> 30) & 1 ? 'C' : 'A')

/** The instruction encoded by a word, or null if the encoding is unassigned. */
export function decode(word: Word): Instruction | null {
  const opcode = word >>> 26
  return byCode.get((opcode << 6) | (extended.has(opcode) ? word & 63 : 0)) ?? null
}

export const registerField = (word: Word, kind: 'a' | 'b' | 'd'): number =>
  kind === 'a' ? field(word, 25, 21) : kind === 'b' ? field(word, 20, 16) : field(word, 15, 11)

export function operandValue(word: Word, kind: Operand): number {
  switch (kind) {
    case 'a': case 'b': case 'd': return registerField(word, kind)
    case 'shift': return field(word, 10, 6)
    case 'address': return word & 0xffff
    case 'disp26': return signExtend(word, 26)
    default: return signExtend(word, 16)
  }
}

export function encode(instruction: Instruction, values: readonly number[]): Word {
  let word = (instruction.opcode << 26) | (instruction.ext ?? 0)
  instruction.operands.forEach((kind, i) => {
    const value = values[i]!
    if (kind === 'a') word |= value << 21
    else if (kind === 'b') word |= value << 16
    else if (kind === 'd') word |= value << 11
    else if (kind === 'shift') word |= value << 6
    else if (kind === 'disp26') word |= value & 0x03ff_ffff
    else word |= value & 0xffff
  })
  return word >>> 0
}

/** Canonical assembly text, or null for an unassigned word. */
export function disassemble(word: Word): string | null {
  const instruction = decode(word)
  if (!instruction) return null
  const operands = instruction.operands.map(kind => {
    const value = operandValue(word, kind)
    return isRegister(kind) ? `R${value}` : kind === 'address' ? String(value) : `#${value}`
  })
  return operands.length ? `${instruction.mnemonic} ${operands.join(',')}` : instruction.mnemonic
}
