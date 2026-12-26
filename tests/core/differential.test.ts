import { readFileSync } from 'node:fs'
import { gunzipSync } from 'node:zlib'
import { expect, it } from 'vitest'
import { assemble, initial, low, STAGES, tick, widthOf, type Machine } from '../../src/core'
import { MODES } from '../support/recordings'

// Random programs traced on the original JAR by probes/mypackage/Probe.java. See probes/README.md.
const fixture = (name: string) => readFileSync(new URL(`../fixtures/${name}`, import.meta.url))
const programs = fixture('programs.txt').toString().trim().split('\n').map(line => line.split(';'))
const traces = gunzipSync(fixture('traces.txt.gz')).toString().trim().split('\n')

/** While ID waits, 1.2 shows stale control outputs. The new engine shows the waiting instruction. */
const differsOnHold = (id: string) => /^(controlST2|UControlST2)/.test(id)
/** D1 to D3 change status flags, so later cycles can diverge legitimately. */
const hitsFlagDefect = ({ signals: s }: Machine) => {
  const width = widthOf(s.ST2TamanyoALUALU)
  const x = low(s.MUX1ALU, width)
  const y = low(s.MUX2ALU, width)
  if (s.ST2ALUOpALU === 2) return y === 0 || y === 2 ** (width - 1)
  return (s.ST2ALUOpALU === 3 || s.ST2ALUOpALU === 4) && width === 32 && x !== 0 && y !== 0 && (BigInt(x) * BigInt(y)) % 2n ** 32n === 0n
}
const snapshot = (m: Machine) => {
  const values: Record<string, string> = {}
  const put = (id: string, value: number | bigint) => { values[id] = value.toString(16) }
  Object.entries({ ...m.latches, ...m.signals }).forEach(([id, value]) => put(id, value))
  put('pc', m.regs.pc); put('RegPila', m.regs.sp); put('RegEstado', m.regs.status); put('RHI', m.regs.hi); put('RLO', m.regs.lo)
  m.regs.gpr.forEach((value, i) => put(`R${i}`, value))
  for (let a = 1024; a < 1056; a += 4) put(`M${a}`, m.memory.read32(a))
  STAGES.forEach((stage, i) => { values[`@${i}`] = m.occupants[stage]?.address.toString(16) ?? '-' })
  return values
}

it('matches every register, pipeline field and signal of Sim_IVY 1.2 on random programs', () => {
  let compared = 0
  for (const trace of traces) {
    const [index, modeIndex] = trace.split(' ', 2) as [string, string]
    const [gpr, ...code] = programs[Number(index)]!
    const mode = MODES[Number(modeIndex)]!
    const built = assemble(code.map(entry => entry.split('=')[0]).join('\n'))
    if (!built.ok) throw new Error(JSON.stringify(built.diagnostics))
    let machine = initial(built.image, mode, {
      gpr: Object.fromEntries(gpr!.split(',').map((value, i) => [i, Number(value)])),
      memory: [{ address: 99, bytes: [5] }], // D11
    })
    const expected: Record<string, string> = Object.fromEntries(Object.keys(snapshot(machine)).map(id => [id, '0']))
    trace.slice(index.length + modeIndex.length + 2).split('|').every((changes, i) => {
      for (const change of changes.trim().split(' ').filter(Boolean)) {
        const [id, value] = change.split('=') as [string, string]
        if (id in expected) expected[id] = value
      }
      const result = tick(machine)
      if (!result.ok) throw new Error(`program ${index}, ${mode}, cycle ${i + 1}: ${result.fault.code}`)
      machine = result.machine
      if (hitsFlagDefect(machine)) return false
      const actual = snapshot(machine)
      const held = result.observation.events.some(event => event.kind === 'dependency')
      const wrong = Object.keys(expected).filter(id => actual[id] !== expected[id] && !(held && differsOnHold(id)))
      expect(wrong.map(id => `${id}: ${actual[id]}, expected ${expected[id]}`), `program ${index}, ${mode}, cycle ${i + 1}`).toEqual([])
      compared++
      return true
    })
  }
  expect(compared).toBeGreaterThan(3000)
})
