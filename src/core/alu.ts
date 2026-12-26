import { flags, low, mask, signExtend, type Width } from './bits'

/** Operation codes on the ST2ALUOp field. */
export const ALU = {
  pass: 0, add: 1, sub: 2, mulu: 3, muls: 4, divu: 5, divs: 6,
  shiftl: 7, shiftr: 8, rotl: 9, rotr: 10, and: 11, or: 12, not: 13,
} as const

export interface AluResult {
  /** 64 bits: high half for RHI, low half for RLO and the destination. */
  readonly value: bigint
  readonly status: number
}

export function alu(op: number, width: Width, x: number, y: number): AluResult {
  const a = low(x, width)
  const b = low(y, width)
  const sa = signExtend(a, width)
  const sb = signExtend(b, width)
  const negative = (value: number) => value >= 2 ** (width - 1)
  const simple = (value: number, c = false, v = false): AluResult => {
    const r = low(value, width)
    return { value: BigInt(r), status: flags(c, v, r === 0, negative(r)) }
  }

  switch (op) {
    case ALU.pass: return simple(a)
    case ALU.add: {
      const r = low(a + b, width)
      return simple(r, a + b > mask(width), negative(a) === negative(b) && negative(r) !== negative(a))
    }
    case ALU.sub: {
      const r = low(a - b, width)
      return simple(r, a < b, negative(a) !== negative(b) && negative(r) !== negative(a))
    }
    case ALU.mulu: case ALU.muls: {
      const product = op === ALU.mulu ? BigInt(a) * BigInt(b) : BigInt(sa) * BigInt(sb)
      const value = BigInt.asUintN(width * 2, product)
      return { value, status: flags(false, false, value === 0n, value >> BigInt(width * 2 - 1) === 1n) }
    }
    case ALU.divu: case ALU.divs: {
      const zero = b === 0
      const signed = op === ALU.divs
      const quotient = zero ? mask(width) : low(signed ? Math.trunc(sa / sb) : Math.floor(a / b), width)
      const remainder = zero ? mask(width) : low(signed ? sa % sb : a % b, width)
      return { value: (BigInt(remainder) << 32n) | BigInt(quotient), status: flags(zero, zero, quotient === 0, negative(quotient)) }
    }
    case ALU.shiftl: return simple(b >= width ? 0 : a * 2 ** b)
    case ALU.shiftr: return simple(b >= width ? 0 : a >>> b)
    case ALU.rotl: case ALU.rotr: {
      const n = op === ALU.rotl ? b % width : (width - (b % width)) % width
      return simple(n === 0 ? a : (low(a * 2 ** n, width) | (a >>> (width - n))) >>> 0)
    }
    case ALU.and: return simple(a & b)
    case ALU.or: return simple(a | b)
    case ALU.not: return simple(~a)
    default: return simple(0)
  }
}
