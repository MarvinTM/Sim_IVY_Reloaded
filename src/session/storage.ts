import { emptyLatches, emptySignals, Memory, STAGES, type Machine, type Mode, type ProgramImage, type Seed } from '../core'

const DATABASE = 'sim-ivy-reloaded'
const STORE = 'workspace'
const KEY = 'current'
export const SCHEMA = 1

type SavedMachine = Omit<Machine, 'memory'> & { readonly pages: [number, Uint8Array][] }
export interface Workspace {
  readonly file: string
  readonly example: string | null
  readonly draft: string
  readonly image: ProgramImage
  readonly seed: Seed
  readonly baseline: Machine
  readonly current: Machine
  readonly armed: boolean
}
export interface SavedWorkspace extends Omit<Workspace, 'baseline' | 'current'> {
  readonly schema: number
  readonly revision: number
  readonly baseline: SavedMachine
  readonly current: SavedMachine
}

const packMachine = ({ memory, ...rest }: Machine): SavedMachine => ({ ...rest, pages: memory.toPages() })
export const pack = (w: Workspace, revision: number): SavedWorkspace =>
  ({ ...w, schema: SCHEMA, revision, baseline: packMachine(w.baseline), current: packMachine(w.current) })

function unpackMachine(saved: SavedMachine): Machine {
  const { pages, ...rest } = saved
  const modes: Mode[] = ['single', 'multi', 'unchecked', 'checked']
  const sameKeys = (a: object, b: object) => Object.keys(b).every(key => typeof (a as never)[key] === typeof (b as never)[key])
  const valid = modes.includes(rest.mode) && Number.isInteger(rest.cycle) && rest.regs.gpr instanceof Uint32Array && rest.regs.gpr.length === 32
    && rest.regs.pc % 4 === 0 && rest.phase >= 0 && rest.phase < 5 && rest.held instanceof Map
    && sameKeys(rest.latches, emptyLatches()) && sameKeys(rest.signals, emptySignals()) && STAGES.every(stage => stage in rest.occupants)
  if (!valid) throw new Error('Incompatible saved machine')
  return { ...rest, memory: Memory.fromPages(pages) }
}
export function unpack(saved: SavedWorkspace): Workspace {
  if (saved.schema !== SCHEMA) throw new Error('Incompatible saved workspace')
  const { schema: _schema, revision: _revision, baseline, current, ...rest } = saved
  return { ...rest, baseline: unpackMachine(baseline), current: unpackMachine(current) }
}

export class RevisionConflict extends Error {}

/** Single-record storage. A save replaces the record only if nobody else changed it. */
export interface Storage {
  load(): Promise<SavedWorkspace | null>
  save(workspace: Workspace, expected: number): Promise<number>
  forget(): Promise<void>
}

const finished = <T>(request: IDBRequest<T>) => new Promise<T>((resolve, reject) => {
  request.onsuccess = () => resolve(request.result)
  request.onerror = () => reject(request.error)
})
const open = () => new Promise<IDBDatabase>((resolve, reject) => {
  const request = indexedDB.open(DATABASE, 1)
  request.onupgradeneeded = () => request.result.createObjectStore(STORE)
  request.onsuccess = () => resolve(request.result)
  request.onerror = () => reject(request.error)
  request.onblocked = () => reject(new Error('Storage is blocked'))
})
async function transact<T>(mode: IDBTransactionMode, work: (store: IDBObjectStore) => Promise<T>): Promise<T> {
  const database = await open()
  try {
    const transaction = database.transaction(STORE, mode)
    const done = new Promise<void>((resolve, reject) => {
      transaction.oncomplete = () => resolve()
      transaction.onabort = transaction.onerror = () => reject(transaction.error ?? new Error('Storage transaction failed'))
    })
    done.catch(() => {})
    const result = await work(transaction.objectStore(STORE))
    await done
    return result
  } finally {
    database.close()
  }
}

export const browserStorage: Storage = {
  load: () => transact('readonly', async store => ((await finished(store.get(KEY))) as SavedWorkspace | undefined) ?? null),
  save: (workspace, expected) => transact('readwrite', async store => {
    const existing = (await finished(store.get(KEY))) as SavedWorkspace | undefined
    if ((existing?.revision ?? 0) !== expected) throw new RevisionConflict()
    await finished(store.put(pack(workspace, expected + 1), KEY))
    return expected + 1
  }),
  forget: () => transact('readwrite', async store => { await finished(store.delete(KEY)) }),
}
