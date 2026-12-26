import { expect, it } from 'vitest'
import { assemble, initial, intervene, tick, type Edit, type Machine } from '../../src/core'
import { recordings } from '../support/recordings'

const factorial = (cycles: number): Machine => {
  const built = assemble(recordings.factorial!.src)
  if (!built.ok) throw new Error()
  return step(initial(built.image, 'checked'), cycles)
}
const step = (machine: Machine, cycles = 1): Machine => {
  for (let i = 0; i < cycles; i++) {
    const result = tick(machine)
    if (!result.ok) throw new Error(result.fault.code)
    machine = result.machine
  }
  return machine
}
const edit = (machine: Machine, change: Edit): Machine => {
  const result = intervene(machine, change)
  if (!result.ok) throw new Error(result.reason)
  return result.machine
}

it('A11: an edited pipeline field reaches the register', () => {
  const before = factorial(21)
  expect(before.latches.ST3ALUResul).toBe(3n)
  const changed = edit(before, { kind: 'latch', id: 'ST3ALUResul', value: 9n })
  expect(step(changed, 2).regs.gpr[3]).toBe(9)
  expect(before.latches.ST3ALUResul).toBe(3n)
  expect(step(before, 2).regs.gpr[3]).toBe(3)
})
it('A12: a held signal lasts one cycle', () => {
  const held = edit(factorial(22), { kind: 'signal', id: 'ControlEscribirRegistro', value: 0 })
  const first = step(held)
  expect(first.signals.ControlEscribirRegistro).toBe(0)
  expect(first.regs.gpr[3]).toBe(4)
  expect(first.held.size).toBe(0)
  expect(step(factorial(22)).regs.gpr[3]).toBe(3)
  expect(edit(held, { kind: 'signal', id: 'ControlEscribirRegistro', value: null }).held.size).toBe(0)
})
it('editing the latched instruction changes what ID decodes', () => {
  const built = assemble('MOVEI #7,R2')
  const machine = edit(factorial(1), { kind: 'latch', id: 'ST1Instruccion', value: built.ok ? built.image.words[0]!.word : 0 })
  expect(step(machine, 4).regs.gpr[2]).toBe(7)
})
it('a PC edit empties the pipeline', () => {
  const machine = edit(factorial(21), { kind: 'pc', value: 28 })
  expect(Object.values(machine.occupants)).toEqual([null, null, null, null, null])
  expect(step(machine).occupants.IF?.address).toBe(28)
})
it('invalid values are rejected', () => {
  const machine = factorial(3)
  const reason = (change: Edit) => { const r = intervene(machine, change); return r.ok ? null : r.reason }
  expect(reason({ kind: 'pc', value: 6 })).toBe('misaligned')
  expect(reason({ kind: 'gpr', index: 32, value: 0 })).toBe('out-of-range')
  expect(reason({ kind: 'status', value: 16 })).toBe('out-of-range')
  expect(reason({ kind: 'signal', id: 'ControlMUX1', value: 4 })).toBe('out-of-range')
  expect(reason({ kind: 'memory', address: 0xffff_ffff, bytes: [1, 2] })).toBe('out-of-range')
})
it('ticks never modify earlier states', () => {
  const states = [factorial(0)]
  for (let i = 0; i < 40; i++) states.push(step(states.at(-1)!))
  const copy = structuredClone(states.map(({ memory, ...rest }) => ({ ...rest, pages: memory.toPages() })))
  step(states[10]!, 30)
  expect(states.map(({ memory, ...rest }) => ({ ...rest, pages: memory.toPages() }))).toEqual(copy)
})
