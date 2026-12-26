import { describe, expect, it } from 'vitest'
import { assemble, disassemble, initial, STAGES, tick, type EventRecord, type Machine } from '../../src/core'
import { MODES, recordings, seeds } from '../support/recordings'

const frame = (m: Machine, events: readonly EventRecord[]) => ({
  pc: m.regs.pc, sp: m.regs.sp, status: m.regs.status, hi: m.regs.hi, lo: m.regs.lo,
  addresses: STAGES.map(s => m.occupants[s]?.address ?? null),
  latches: [m.latches.ST1PC, m.latches.ST1Instruccion, m.latches.ST2Op1, m.latches.ST2Op2, m.latches.ST2OpInmediato,
    Number(m.latches.ST3ALUResul & 0xffff_ffffn), m.latches.ST4DatoLeido, m.latches.ST4ALUResul],
  gpr: [...m.regs.gpr],
  memory: Array.from({ length: 84 }, (_, i) => m.memory.read8(i).toString(16).padStart(2, '0')).join('').toUpperCase(),
  mnemonics: STAGES.map(s => (m.occupants[s] ? disassemble(m.occupants[s]!.word) : '-')),
  causes: [...new Set(events.map(e => e.kind))].sort(),
})
const expected = (name: string, f: number[]) => {
  const r = recordings[name]!
  const text = r.events[f[28]!]!
  const u = (i: number) => f[i]! >>> 0
  return {
    pc: u(0), sp: u(1), status: u(2), hi: u(3), lo: u(4),
    addresses: f.slice(5, 10).map(a => (a === -1 ? null : a >>> 0)),
    latches: [10, 11, 12, 13, 14, 15, 16, 17].map(u),
    gpr: Array.from({ length: 32 }, (_, i) => (i < 9 ? u(18 + i) : 0)),
    memory: r.mem[f[27]!]!,
    mnemonics: f.slice(29, 34).map(i => r.ops[i]!),
    causes: [text.includes('bloqueado') && 'dependency', text.includes('salto') && 'branch', text.includes('ocupada') && 'overwrite'].filter(Boolean).sort(),
  }
}

describe.each(Object.keys(recordings))('%s', name => {
  it.each(MODES)('matches Sim_IVY 1.2 in %s mode', mode => {
    const built = assemble(recordings[name]!.src)
    if (!built.ok) throw new Error(JSON.stringify(built.diagnostics))
    let machine = initial(built.image, mode, seeds[name])
    const frames = recordings[name]!.modes[MODES.indexOf(mode)]!
    expect(frame(machine, [])).toEqual(expected(name, frames[0]!))
    const carryOnly: number[] = []
    for (let cycle = 1; cycle < frames.length; cycle++) {
      const result = tick(machine)
      if (name === 'dir_ip' && mode === 'unchecked' && cycle === 11) {
        // D8: the program runs past its last jump into data that is not an instruction.
        expect(result).toMatchObject({ ok: false, fault: { code: 'invalid-instruction', stage: 'ID', address: 24, value: 0xc0a80129 } })
        return
      }
      if (!result.ok) throw new Error(`cycle ${cycle}: ${JSON.stringify(result.fault)}`)
      machine = result.machine
      const actual = frame(machine, result.observation.events)
      const wanted = expected(name, frames[cycle]!)
      // D8: 1.2 decodes the data word as a nameless store and computes an address for it.
      if (name === 'dir_ip') {
        wanted.mnemonics = wanted.mnemonics.map(text => (text === 'STORER.hw' ? null! : text))
        if (mode === 'unchecked' && cycle >= 9) { actual.latches[5] = wanted.latches[5]!; actual.latches[7] = wanted.latches[7]!; actual.latches[6] = wanted.latches[6]! }
      }
      // D1: SUB.hw with a zero operand wrongly set the carry flag.
      if (name === 'max_comun_divisor' && mode === 'unchecked' && actual.status !== wanted.status) {
        carryOnly.push(cycle)
        expect(wanted.status).toBe(actual.status | 0b1000)
        actual.status = wanted.status
      }
      expect(actual, `cycle ${cycle}`).toEqual(wanted)
    }
    if (carryOnly.length) expect(carryOnly).toEqual([7, 8, 9])
  })
})
