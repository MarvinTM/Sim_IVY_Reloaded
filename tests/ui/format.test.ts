import { expect, it } from 'vitest'
import { assemble, initial, tick, type Machine } from '../../src/core'
import { en } from '../../src/i18n/en'
import { es } from '../../src/i18n/es'
import { preferred } from '../../src/i18n'
import { format, parse } from '../../src/ui/format'
import { aluText, narrate } from '../../src/ui/narrate'

it('formats every base at the width of the register', () => {
  expect(format(0xffff_fffe, 32, 16)).toBe('0xFFFFFFFE')
  expect(format(0xffff_fffe, 32, 10)).toBe('4294967294')
  expect(format(0xffff_fffe, 32, 10, true)).toBe('-2')
  expect(format(5, 11, 2)).toBe('000 00000101')
  expect(format(2n ** 63n, 64, 16)).toBe('0x8000000000000000')
})
it('reads what it shows, and prefixes in any base', () => {
  for (const radix of [16, 10, 2] as const) for (const value of [0, 1, 0x8000_0000, 0xffff_ffff]) {
    expect(parse(format(value, 32, radix), 32, radix)).toBe(value)
    expect(parse(format(value, 32, radix, true), 32, radix)).toBe(value)
  }
  expect([parse('0x10', 32, 10), parse('0b101', 32, 10), parse('ff', 8, 16), parse('0b1', 16, 16)]).toEqual([16, 5, 255, 0xb1])
  expect([parse('', 32, 10), parse('ff', 32, 10), parse('12', 32, 2), parse('-0x1', 32, 16), parse('-129', 8, 10), parse('1.5', 32, 10)]).toEqual(Array(6).fill(null))
  expect(parse(format(2n ** 64n - 1n, 64, 16), 64, 16)).toBe(2n ** 64n - 1n)
})
it('explains the ALU with the values it received', () => {
  const run = (source: string, gpr: Record<number, number>): Machine => {
    const built = assemble(source)
    if (!built.ok) throw new Error(source)
    const result = tick(initial(built.image, 'single', { gpr }))
    if (!result.ok) throw new Error(result.fault.code)
    return result.machine
  }
  const minus = (n: number) => n >>> 0
  expect(aluText(run('SUBI.hw R3,#1,R3', { 3: 4 }))).toBe('4 − 1 → 3')
  expect(aluText(run('MULS.w R1,R2,R3', { 1: minus(-3), 2: 7 }))).toBe('-3 × 7 → -21')
  expect(aluText(run('DIVS.w R1,R2,R3', { 1: minus(-7), 2: 2 }))).toBe('-7 ÷ 2 → -3')
  expect(aluText(run('DIVU.w R1,R2,R3', { 1: 7, 2: 2 }))).toBe('7 ÷ 2 → 3')
})
it('narrates in both languages', () => {
  const built = assemble('NOP')
  if (!built.ok) throw new Error()
  const boundary = { machine: initial(built.image, 'checked'), observation: null, edited: false }
  expect(narrate(boundary, 'EX', en).title).toBe('Ready')
  expect(narrate(boundary, 'EX', es).title).toBe('Preparado')
})
it('chooses the language', () => {
  expect([preferred(['es-AR'], null), preferred(['fr', 'en-US'], null), preferred(['fr'], null), preferred(['en'], 'es')]).toEqual(['es', 'en', 'en', 'es'])
})
