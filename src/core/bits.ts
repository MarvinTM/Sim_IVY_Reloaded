/** An unsigned 32-bit pattern held in a JS number. */
export type Word = number
export type Width = 8 | 16 | 32

export const mask = (width: number): number => (width >= 32 ? 0xffff_ffff : 2 ** width - 1)
export const low = (value: number, width: number): Word => (value & mask(width)) >>> 0
export const add32 = (a: Word, b: number): Word => (a + b) >>> 0
/** Bits hi..lo inclusive, numbered from 0 at the least significant end. */
export const field = (word: Word, hi: number, lo: number): number => low(word >>> lo, hi - lo + 1)
export const signExtend = (value: number, bits: number): number => (value << (32 - bits)) >> (32 - bits)
export const merge = (old: Word, value: number, width: Width): Word => ((old & ~mask(width)) | low(value, width)) >>> 0
export const widthOf = (code: number): Width => (code === 0 ? 8 : code === 1 ? 16 : 32)

/** C V Z N, from most to least significant. */
export const flags = (c: boolean, v: boolean, z: boolean, n: boolean): number =>
  (c ? 8 : 0) | (v ? 4 : 0) | (z ? 2 : 0) | (n ? 1 : 0)
