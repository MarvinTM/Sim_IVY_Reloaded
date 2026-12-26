import { afterEach, beforeEach, expect, it, vi } from 'vitest'
import { EXAMPLES } from '../../src/session/examples'
import { decodeProgram } from '../../src/session/files'
import { LIMIT } from '../../src/session/history'
import { pack, RevisionConflict, unpack, type SavedWorkspace, type Storage } from '../../src/session/storage'
import { blocked, createSession, firstCycle, lastCycle, selected } from '../../src/session/store'
import { recordings } from '../support/recordings'

beforeEach(() => { vi.useFakeTimers() })
afterEach(() => { vi.useRealTimers() })
const cycle = (s: ReturnType<typeof createSession>) => selected(s.getState()).machine.cycle

it('bundles the original programs unchanged', () => {
  for (const example of EXAMPLES) expect(example.source.trim()).toBe(recordings[example.id]!.src.trim())
})
it('A01: starts ready, steps and goes back', () => {
  const s = createSession(null)
  expect([s.getState().file, cycle(s)]).toEqual(['factorial.asm', 0])
  const before = selected(s.getState())
  s.getState().step()
  expect([cycle(s), selected(s.getState()).machine.regs.pc]).toEqual([1, 4])
  s.getState().back()
  expect(selected(s.getState())).toBe(before)
})
it('A03: every example pauses once at its last instruction', () => {
  const cycles = { single: [25, 17, 96, 6, 40, 3], multi: [125, 85, 480, 30, 200, 15], checked: [58, 50, 242, 19, 88, 10] } as const
  for (const mode of ['single', 'multi', 'checked'] as const) EXAMPLES.forEach((example, i) => {
    const s = createSession(null)
    s.getState().setMode(mode)
    s.getState().loadExample(example.id)
    s.getState().setSpeed(10)
    s.getState().run()
    vi.advanceTimersByTime(60_000)
    expect([example.id, mode, cycle(s), s.getState().running]).toEqual([example.id, mode, cycles[mode][i], false])
    if (i) return
    s.getState().run()
    vi.advanceTimersByTime(1000)
    expect(s.getState().running).toBe(true)
  })
})
it('a paused machine never advances from an old timer', () => {
  const s = createSession(null)
  s.getState().run()
  vi.advanceTimersByTime(499)
  s.getState().pause()
  s.getState().run()
  vi.advanceTimersByTime(499)
  expect(cycle(s)).toBe(0)
  s.getState().reset()
  vi.advanceTimersByTime(5000)
  expect(cycle(s)).toBe(0)
})
it('A08: editing the past asks first, then drops the future', () => {
  const s = createSession(null)
  for (let i = 0; i < 10; i++) s.getState().step()
  s.getState().seek(6)
  expect(s.getState().edit({ kind: 'gpr', index: 3, value: 99 })).toBe('pending')
  s.getState().resolve(false)
  expect([lastCycle(s.getState().history), selected(s.getState()).machine.regs.gpr[3]]).toEqual([10, 0])
  s.getState().edit({ kind: 'gpr', index: 3, value: 99 })
  s.getState().resolve(true)
  expect([lastCycle(s.getState().history), cycle(s), selected(s.getState()).machine.regs.gpr[3]]).toEqual([6, 6, 99])
})
it('edits at cycle 0 survive a reset', () => {
  const s = createSession(null)
  s.getState().edit({ kind: 'gpr', index: 9, value: 5 })
  s.getState().step()
  s.getState().reset()
  expect([cycle(s), selected(s.getState()).machine.regs.gpr[9]]).toEqual([0, 5])
})
it('A06 and A07: a failed assembly keeps the machine, a good one replaces it', () => {
  const s = createSession(null)
  s.getState().step()
  const machine = selected(s.getState()).machine
  s.getState().setDraft(s.getState().draft.replace('MOVEI #5,R1', 'MOVEI #4,R32'))
  expect(blocked(s.getState())).toBe('stale')
  expect(s.getState().assembleDraft()).toBe(false)
  expect(s.getState().diagnostics[0]).toMatchObject({ code: 'invalid-register', line: 4, column: 10 })
  expect(selected(s.getState()).machine).toBe(machine)
  s.getState().setDraft(s.getState().draft.replace('R32', 'R1'))
  expect(s.getState().assembleDraft()).toBe(true)
  for (let i = 0; i < 60; i++) s.getState().step()
  expect(selected(s.getState()).machine.regs.gpr[2]).toBe(24)
})
it('protects unsaved text and example data', () => {
  const s = createSession(null)
  s.getState().loadExample('dir_ip')
  s.getState().setDraft(`${s.getState().draft}\nNOP`)
  s.getState().loadExample('factorial')
  expect(s.getState().pending?.kind).toBe('replace-draft')
  s.getState().resolve(false)
  expect(s.getState().file).toBe('dir_ip.asm')
  s.getState().assembleDraft()
  expect(s.getState().notice).toEqual({ kind: 'seed-conflict', address: 24 })
  s.getState().removeSeed()
  expect(s.getState().image.words).toHaveLength(7)
})
it('a fault blocks execution until the state changes', () => {
  const s = createSession(null)
  s.getState().setDraft('MOVEI #7,R1\nSTORE.w R1,66')
  s.getState().assembleDraft()
  s.getState().run()
  vi.advanceTimersByTime(20_000)
  expect(s.getState()).toMatchObject({ running: false, fault: { code: 'misaligned-access', value: 66, address: 4 } })
  expect([blocked(s.getState()), selected(s.getState()).machine.regs.gpr[1]]).toEqual(['fault', 7])
  const stopped = cycle(s)
  s.getState().step()
  expect(cycle(s)).toBe(stopped)
  s.getState().back()
  expect(blocked(s.getState())).toBe(null)
  s.getState().reset()
  expect([cycle(s), s.getState().fault]).toEqual([0, null])
})
it('reads Mac Roman files', () => {
  expect(decodeProgram(Uint8Array.from([0x23, 0x87]))).toEqual({ text: '#á', encoding: 'macintosh' })
  expect(decodeProgram(new TextEncoder().encode('#á')).encoding).toBe('utf-8')
})
it('bounds the history', () => {
  const s = createSession(null)
  for (let i = 0; i < 600; i++) s.getState().step()
  expect([s.getState().history.entries.length, firstCycle(s.getState().history)]).toEqual([LIMIT, 600 - LIMIT + 1])
  s.getState().seek(0)
  expect(cycle(s)).toBe(600 - LIMIT + 1)
})

const memoryStorage = () => {
  let record: SavedWorkspace | null = null
  const storage: Storage = {
    load: async () => record,
    save: async (w, expected) => {
      if ((record?.revision ?? 0) !== expected) throw new RevisionConflict()
      record = structuredClone(pack(w, expected + 1))
      return expected + 1
    },
    forget: async () => { record = null },
  }
  return storage
}
it('A09: restores the exact machine in the middle of a stall', async () => {
  const storage = memoryStorage()
  const s = createSession(storage)
  s.getState().loadExample('dependency')
  for (let i = 0; i < 4; i++) s.getState().step()
  await vi.advanceTimersByTimeAsync(2000)
  expect(s.getState().save).toBe('saved')
  const restored = createSession(storage)
  await restored.getState().restore()
  expect([restored.getState().file, cycle(restored)]).toEqual(['dependency.asm', 4])
  for (let i = 0; i < 6; i++) { s.getState().step(); restored.getState().step() }
  expect(selected(restored.getState()).machine).toEqual(selected(s.getState()).machine)
  expect(selected(restored.getState()).machine.regs.gpr[5]).toBe(15)
})
it('detects another tab and survives blocked or incompatible storage', async () => {
  const storage = memoryStorage()
  const [a, b] = [createSession(storage), createSession(storage)]
  a.getState().step(); await vi.advanceTimersByTimeAsync(1000)
  b.getState().step(); await vi.advanceTimersByTimeAsync(1000)
  expect([a.getState().save, b.getState().save]).toEqual(['saved', 'conflict'])
  const failing = createSession({ load: async () => { throw new Error() }, save: async () => { throw new Error() }, forget: async () => {} })
  await failing.getState().restore()
  expect(failing.getState().save).toBe('session-only')
  failing.getState().step()
  expect(cycle(failing)).toBe(1)
  expect(() => unpack({ ...pack({ ...a.getState(), current: a.getState().baseline }, 1), schema: 99 })).toThrow()
})
