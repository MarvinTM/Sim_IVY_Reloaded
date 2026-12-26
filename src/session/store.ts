import { createStore, type StoreApi } from 'zustand/vanilla'
import {
  assemble, initial, intervene, tick,
  type Diagnostic, type Edit, type Fault, type Machine, type Mode, type ProgramImage, type Seed, type Stage,
} from '../core'
import type { ElementId } from './elements'
import { EXAMPLES, exampleById, type ExampleId } from './examples'
import { decodeProgram, type Encoding } from './files'
import { append, atEnd, current, firstCycle, lastCycle, replace, seek, start, type Boundary, type History } from './history'
import { RevisionConflict, unpack, type Storage } from './storage'

export type Radix = 16 | 10 | 2
export type Speed = 1 | 2 | 5 | 10
export type Tab = 'registers' | 'memory' | 'internal'
export type SaveState = 'idle' | 'saving' | 'saved' | 'session-only' | 'conflict'
/** Changes that lose work wait here until the user decides. */
export type Pending =
  | { readonly kind: 'replace-draft'; readonly then: () => void }
  | { readonly kind: 'discard-future'; readonly then: () => void }
  | { readonly kind: 'change-mode'; readonly then: () => void }
  | { readonly kind: 'forget'; readonly then: () => void }
export type Notice =
  | { readonly kind: 'restored'; readonly file: string; readonly cycle: number }
  | { readonly kind: 'legacy-encoding'; readonly file: string }
  | { readonly kind: 'finished' }
  | { readonly kind: 'restore-failed' }
  | { readonly kind: 'read-failed' }
  | { readonly kind: 'seed-conflict'; readonly address: number }

export interface Session {
  readonly file: string
  readonly example: ExampleId | null
  readonly draft: string
  readonly image: ProgramImage
  readonly seed: Seed
  readonly diagnostics: readonly Diagnostic[]
  readonly baseline: Machine
  readonly history: History
  readonly fault: Fault | null
  readonly running: boolean
  /** The one-time pause at the end of a built-in example is still due. */
  readonly armed: boolean
  readonly speed: Speed
  readonly stage: Stage
  /** Selected register field or signal in the diagram and the internal list. */
  readonly element: ElementId | null
  /** Listing row chosen by the user. Null follows the selected stage. */
  readonly address: number | null
  readonly radix: Radix
  readonly tab: Tab
  readonly view: 'code' | 'source'
  readonly notice: Notice | null
  readonly pending: Pending | null
  readonly save: SaveState
}
export interface Commands {
  loadExample(id: ExampleId): void
  openFile(name: string, bytes: Uint8Array): void
  setDraft(text: string): void
  revert(): void
  assembleDraft(): boolean
  removeSeed(): void
  run(): void
  pause(): void
  step(): void
  back(): void
  seek(cycle: number): void
  reset(): void
  setMode(mode: Mode): void
  setSpeed(speed: Speed): void
  edit(edit: Edit): 'ok' | 'pending' | 'out-of-range' | 'misaligned'
  select(choice: Partial<Pick<Session, 'stage' | 'element' | 'address' | 'radix' | 'tab' | 'view'>>): void
  resolve(proceed: boolean): void
  dismiss(): void
  restore(): Promise<void>
  forget(): void
  keepTab(): void
  reloadSaved(): Promise<void>
}
export type SessionStore = StoreApi<Session & Commands>

export const selected = (s: Session): Boundary => current(s.history)
export const previous = (s: Session): Boundary => s.history.entries[Math.max(0, s.history.cursor - 1)]!
export const isStale = (s: Session): boolean => s.draft !== s.image.source
/** Why forward execution is disabled, if it is. */
export const blocked = (s: Session): 'stale' | 'fault' | null => (isStale(s) ? 'stale' : s.fault && atEnd(s.history) ? 'fault' : null)

const overlapping = (image: ProgramImage, seed: Seed): number | null => {
  const taken = new Set(image.words.map(w => w.address))
  for (const { address, bytes } of seed.memory ?? [])
    for (let i = 0; i < bytes.length; i++) if (taken.has(((address + i) & ~3) >>> 0)) return address + i
  return null
}

export function createSession(storage: Storage | null, timers: { set: (f: () => void, ms: number) => unknown; clear: (id: never) => void } = {
  set: (f, ms) => setTimeout(f, ms), clear: id => clearTimeout(id),
}): SessionStore {
  /** Any command that pauses or replaces the machine invalidates outstanding timers. */
  let generation = 0
  let timer: unknown
  let revision = 0
  let saveTimer: unknown
  let queue: Promise<void> = Promise.resolve()

  const program = (source: string, seed: Seed, mode: Mode) => {
    const built = assemble(source)
    if (!built.ok) throw new Error('A built-in program does not assemble')
    return { image: built.image, seed, baseline: initial(built.image, mode, seed) }
  }
  const first = EXAMPLES[0]!
  const opening = program(first.source, first.seed, 'checked')

  const store = createStore<Session & Commands>()((set, get) => {
    const stop = () => {
      generation++
      timers.clear(timer as never)
      if (get()?.running) set({ running: false })
    }
    const persist = (delay = 400) => {
      if (!storage || ['session-only', 'conflict'].includes(get().save)) return
      timers.clear(saveTimer as never)
      saveTimer = timers.set(() => {
        const s = get()
        const workspace = { file: s.file, example: s.example, draft: s.draft, image: s.image, seed: s.seed, baseline: s.baseline, current: selected(s).machine, armed: s.armed }
        set({ save: 'saving' })
        queue = queue.then(async () => {
          if (get().save === 'conflict') return
          try {
            revision = await storage.save(workspace, revision)
            set({ save: 'saved' })
          } catch (error) {
            set({ save: error instanceof RevisionConflict ? 'conflict' : 'session-only' })
          }
        })
      }, delay)
    }
    const install = (change: Partial<Session> & { baseline: Machine }) => {
      stop()
      set({ history: start(change.baseline), fault: null, diagnostics: [], armed: true, address: null, element: null, notice: null, pending: null, ...change })
      persist()
    }
    /** Runs `action` now, or after confirmation when it would lose something. */
    const guard = (kind: Pending['kind'], needed: boolean, action: () => void) => {
      stop()
      if (needed) set({ pending: { kind, then: action } })
      else action()
    }
    /** Moves one cycle forward, replaying history before computing anything new. */
    const advance = (): boolean => {
      const s = get()
      if (blocked(s)) return false
      if (!atEnd(s.history)) {
        set({ history: { ...s.history, cursor: s.history.cursor + 1 }, address: null })
        return true
      }
      const result = tick(selected(s).machine)
      if (!result.ok) {
        set({ fault: result.fault })
        return false
      }
      set({ history: append(s.history, result.machine, result.observation), address: null })
      return true
    }
    const reachedStop = (): boolean => {
      const s = get()
      const example = exampleById(s.example)
      const { machine, observation } = selected(s)
      return s.armed && example !== undefined && machine.mode !== 'unchecked' && observation?.retired?.address === example.stop
    }
    const schedule = () => {
      const mine = generation
      timer = timers.set(() => {
        if (mine !== generation || !get().running) return
        const moved = advance()
        if (moved && reachedStop()) {
          stop()
          set({ armed: false, notice: { kind: 'finished' } })
          persist()
        } else if (moved) schedule()
        else { stop(); persist() }
      }, 1000 / get().speed)
    }
    const adopt = async (announce: boolean) => {
      const saved = await storage!.load()
      if (!saved) return
      revision = saved.revision
      const workspace = unpack(saved)
      stop()
      set({
        file: workspace.file, example: workspace.example as ExampleId | null, draft: workspace.draft, image: workspace.image, seed: workspace.seed,
        baseline: workspace.baseline, history: start(workspace.current), armed: workspace.armed, fault: null, diagnostics: [], address: null, save: 'saved',
        notice: announce ? { kind: 'restored', file: workspace.file, cycle: workspace.current.cycle } : null,
      })
    }

    return {
      file: first.file, example: first.id, draft: first.source, ...opening, diagnostics: [], history: start(opening.baseline), fault: null,
      running: false, armed: true, speed: 2, stage: 'EX', element: null, address: null, radix: 16, tab: 'registers', view: 'code',
      notice: null, pending: null, save: 'idle',

      loadExample(id) {
        const example = exampleById(id)!
        const mode = get().baseline.mode
        guard('replace-draft', userEdits(get()), () =>
          install({ file: example.file, example: id, draft: example.source, ...program(example.source, example.seed, mode) }))
      },
      openFile(name, bytes) {
        guard('replace-draft', userEdits(get()), () => {
          const { text, encoding }: { text: string; encoding: Encoding } = decodeProgram(bytes)
          const notice: Notice | null = encoding === 'macintosh' ? { kind: 'legacy-encoding', file: name } : null
          const built = assemble(text)
          if (built.ok) install({ file: name, example: null, draft: text, image: built.image, seed: {}, baseline: initial(built.image, get().baseline.mode), notice })
          // Keep the text so it can be corrected. The previous machine stays inspectable.
          else set({ file: name, example: null, draft: text, diagnostics: built.diagnostics, view: 'source', notice })
        })
      },
      setDraft(text) {
        if (text === get().draft) return
        stop()
        set({ draft: text, diagnostics: [] })
        persist(1000)
      },
      revert() {
        set({ draft: get().image.source, diagnostics: [] })
        persist()
      },
      assembleDraft() {
        const s = get()
        stop()
        const built = assemble(s.draft)
        if (!built.ok) {
          set({ diagnostics: built.diagnostics, view: 'source' })
          return false
        }
        const conflict = overlapping(built.image, s.seed)
        if (conflict !== null) {
          set({ notice: { kind: 'seed-conflict', address: conflict } })
          return false
        }
        install({ image: built.image, baseline: initial(built.image, s.baseline.mode, s.seed) })
        return true
      },
      removeSeed() {
        set({ seed: {}, notice: null })
        get().assembleDraft()
      },
      run() {
        if (get().running || blocked(get())) return
        generation++
        set({ running: true, notice: null })
        schedule()
      },
      pause() {
        stop()
        persist()
      },
      step() {
        stop()
        advance()
        persist()
      },
      back() {
        const s = get()
        get().seek(selected(s).machine.cycle - 1)
      },
      seek(cycle) {
        stop()
        set({ history: seek(get().history, cycle), address: null })
        persist()
      },
      reset() {
        install({ baseline: get().baseline })
      },
      setMode(mode) {
        const s = get()
        if (mode === s.baseline.mode) return
        const edited = s.history.entries.some(entry => entry.edited && entry.machine.cycle > 0)
        guard('change-mode', edited, () => install({ baseline: { ...get().baseline, mode } }))
      },
      setSpeed(speed) { set({ speed }) },
      edit(change) {
        const s = get()
        const result = intervene(selected(s).machine, change)
        if (!result.ok) return result.reason
        const apply = () => {
          const now = get()
          const atStart = selected(now).machine.cycle === 0
          set({ history: replace(now.history, result.machine), fault: null, ...(atStart ? { baseline: { ...result.machine, held: new Map() } } : {}) })
          persist()
        }
        const future = !atEnd(s.history)
        guard('discard-future', future, apply)
        return future ? 'pending' : 'ok'
      },
      select(choice) { set(choice) },
      resolve(proceed) {
        const pending = get().pending
        set({ pending: null })
        if (proceed) pending?.then()
      },
      dismiss() { set({ notice: null }) },
      async restore() {
        if (!storage) return set({ save: 'session-only' })
        try {
          await adopt(true)
        } catch {
          // A blocked store cannot be read at all. An incompatible record is left untouched.
          set({ save: 'session-only', notice: { kind: 'restore-failed' } })
        }
      },
      forget() {
        guard('forget', true, () => {
          if (!storage) return
          timers.clear(saveTimer as never)
          queue = queue.then(async () => {
            try {
              await storage.forget()
              revision = 0
              set({ save: 'idle' })
            } catch {
              set({ save: 'session-only' })
            }
          })
        })
      },
      keepTab() { set({ save: 'session-only' }) },
      async reloadSaved() {
        try { await adopt(true) } catch { set({ save: 'session-only', notice: { kind: 'restore-failed' } }) }
      },
    }
  })
  return store
}

/** The draft holds text that exists nowhere else. */
export const userEdits = (s: Session): boolean => (s.example ? s.draft !== exampleById(s.example)!.source : isStale(s))
export { atEnd, firstCycle, lastCycle }
