import type { Radix } from '../session/store'

export const hex = (value: number | bigint, digits = 4): string => `0x${value.toString(16).toUpperCase().padStart(digits, '0')}`
const asSigned = (value: number | bigint, width: number): string => BigInt.asIntN(width, BigInt(value)).toString()

/** Hex and binary are padded to the width. Decimal is signed only on request. */
export function format(value: number | bigint, width: number, radix: Radix, signed = false): string {
  if (radix === 16) return hex(value, Math.ceil(width / 4))
  if (radix === 10) return signed && width >= 8 ? asSigned(value, width) : value.toString()
  const digits = value.toString(2).padStart(width, '0')
  return digits.replace(/\B(?=(.{8})+$)/g, ' ')
}
export const interpretations = (value: number | bigint, width: number): string => {
  const plain = value.toString(), signed = asSigned(value, width)
  return plain === signed || width < 8 ? `${hex(value, Math.ceil(width / 4))} · ${plain}` : `${hex(value, Math.ceil(width / 4))} · ${plain} · ${signed}`
}

/** Reads user input. Prefixes 0x and 0b override the radix. Negative decimals wrap to the width. Null if it is not a number. */
export function parse(text: string, width: number, radix: Radix): number | bigint | null {
  const clean = text.replace(/[\s_]/g, '').toLowerCase()
  const match = /^(-?)(0x|0b)?([0-9a-f]+)$/.exec(clean)
  if (!match) return null
  const [, minus, prefix, digits] = match
  // In hexadecimal, "0b1" is three digits.
  const base = prefix === '0x' ? 16 : prefix === '0b' && radix !== 16 ? 2 : radix
  const body = prefix === '0b' && radix === 16 ? `0b${digits}` : digits!
  if (!(base === 16 ? /^[0-9a-f]+$/ : base === 10 ? /^\d+$/ : /^[01]+$/).test(body)) return null
  let value = BigInt((base === 16 ? '0x' : base === 2 ? '0b' : '') + body)
  if (minus) {
    if (base !== 10 || value > 1n << BigInt(width - 1)) return null
    value = BigInt.asUintN(width, -value)
  }
  return width === 64 || value > BigInt(Number.MAX_SAFE_INTEGER) ? value : Number(value)
}
