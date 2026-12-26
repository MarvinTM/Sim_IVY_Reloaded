import { describe, expect, it } from 'vitest'
import { ALU, alu, assemble, initial, tick, type Machine, type Mode, type Seed } from '../../src/core'

const load = (source: string, mode: Mode = 'single', seed?: Seed): Machine => {
  const built = assemble(source)
  if (!built.ok) throw new Error(JSON.stringify(built.diagnostics))
  return initial(built.image, mode, seed)
}
const run = (machine: Machine, cycles: number): Machine => {
  for (let i = 0; i < cycles; i++) {
    const result = tick(machine)
    if (!result.ok) throw new Error(result.fault.code)
    machine = result.machine
  }
  return machine
}
const problems = (source: string) => {
  const built = assemble(source)
  return built.ok ? [] : built.diagnostics.map(d => [d.code, d.line, d.column])
}

describe('corrected defects', () => {
  it('D1 and D2: subtraction flags follow the arithmetic rules', () => {
    expect(alu(ALU.sub, 32, 0, 0).status).toBe(0b0010)
    expect(alu(ALU.sub, 8, 5, 0).status).toBe(0b0000)
    expect(alu(ALU.sub, 8, 1, 2).status).toBe(0b1001)
    expect(alu(ALU.sub, 32, 0, 0x8000_0000).status).toBe(0b1101)
    expect(alu(ALU.sub, 32, 0xffff_ffff, 0x8000_0000).status).toBe(0b0000)
  })
  it('D3: a wide product is zero only when all 64 bits are', () => {
    expect(alu(ALU.mulu, 32, 2, 0x8000_0000)).toEqual({ value: 0x1_0000_0000n, status: 0 })
    expect(alu(ALU.muls, 32, 2, 0x8000_0000).status).toBe(0b0001)
    expect(alu(ALU.mulu, 32, 0, 7).status).toBe(0b0010)
  })
  it('D4: an absolute word store waits for its operand', () => {
    expect(run(load('MOVEI #9,R3\nSTORE.w R3,64', 'checked'), 12).memory.read32(64)).toBe(9)
    expect(run(load('MOVEI #9,R3\nSTORE.w R3,64', 'unchecked'), 12).memory.read32(64)).toBe(0)
  })
  it('D5: no stalls on registers that are not read', () => {
    for (const source of ['MOVEI #9,R0\nMOVEI #5,R3', 'MOVEI #9,R0\nSHIFTL.w R1,#1,R3', 'MOVEIST #1\nMOVE.w R0,R3'])
      expect(run(load(source, 'checked'), 6).occupants.WB?.address, source).toBe(4)
  })
  it.each([[4, 4], [8, 8], [12, 12], [5, 4]])('D6: overwriting address %i restarts there', (target, pc) => {
    const store = target % 4 ? 'STORE.b' : 'STORE.w'
    const after = run(load(`${store} R0,${target}\nMOVEI #1,R1\nMOVEI #2,R2\nJUMP #-1`, 'checked'), 5)
    expect(after.regs.pc).toBe(pc)
    expect(run(after, 1).occupants.IF?.address).toBe(pc)
  })
  it('D7: misaligned accesses fault without changing anything', () => {
    const machine = load('STORE.w R1,66')
    expect(tick(machine)).toEqual({ ok: false, fault: { code: 'misaligned-access', stage: 'MEM', value: 66, address: 0, cycle: 1 } })
    expect(machine.memory.read32(64)).toBe(0)
  })
  it('D7 and D8: faults wait for older instructions and are cancelled by a branch', () => {
    const invalid = { memory: [{ address: 4, bytes: [0xc0, 0, 0, 0] }] }
    const before = run(load('MOVEI #7,R1', 'checked', invalid), 5)
    expect(before.regs.gpr[1]).toBe(7)
    expect(tick(before)).toMatchObject({ ok: false, fault: { code: 'invalid-instruction', stage: 'ID', address: 4 } })
    expect(run(load('JUMP #1\nMEM 8\nMOVEI #1,R1', 'checked', invalid), 12).regs.gpr[1]).toBe(1)
  })
  it('D9 and D10: blank lines and short mnemonics are accepted', () => {
    const built = assemble('NOP\r\n\r\n  ret\r\n# note\r\n\tadd.W r1 , R2,R3')
    expect(built.ok && built.image.words.map(w => [w.address, w.line])).toEqual([[0, 1], [4, 3], [8, 5]])
  })
  it('D12: an overwritten instruction has no side effects', () => {
    const after = run(load('STORE.w R0,4\nSTORE.w R1,64', 'checked', { gpr: { 1: 5 } }), 12)
    expect(after.memory.read32(64)).toBe(0)
  })
})

describe('assembler diagnostics', () => {
  it.each<[string, unknown[]]>([
    ['FOO R1', ['unknown-mnemonic', 1, 1]],
    ['ADD.x R1,R2,R3', ['unsupported-suffix', 1, 1]],
    ['MOVE.w R1,R32', ['invalid-register', 1, 11]],
    ['MOVEI #70000,R1', ['out-of-range', 1, 7]],
    ['MOVEI 5,R1', ['wrong-operands', 1, 7]],
    ['MOVEI #x,R1', ['invalid-number', 1, 7]],
    ['MEM 6', ['misaligned-origin', 1, 5]],
    ['NOP\nMEM 0\nNOP', ['overlap', 3, 1]],
    ['MEM 4294967292\nNOP\nNOP', ['past-end', 3, 1]],
  ])('%j', (source, expected) => expect(problems(source)).toEqual([expected]))
  it('reports every bad line at once', () => expect(problems('FOO\nMOVEI #1,R1\nMOVE.w R40,R41')).toHaveLength(3))
})
