import type { Machine, Observation } from '../core'

export interface Boundary {
  readonly machine: Machine
  /** The cycle that produced this state. Null at the start and after restoring a session. */
  readonly observation: Observation | null
  readonly edited: boolean
}
/** Consecutive clock boundaries with a cursor. Never empty. */
export interface History {
  readonly entries: readonly Boundary[]
  readonly cursor: number
}

export const LIMIT = 513

export const start = (machine: Machine, edited = false): History => ({ entries: [{ machine, observation: null, edited }], cursor: 0 })
export const current = (h: History): Boundary => h.entries[h.cursor]!
export const atEnd = (h: History): boolean => h.cursor === h.entries.length - 1
export const firstCycle = (h: History): number => h.entries[0]!.machine.cycle
export const lastCycle = (h: History): number => h.entries.at(-1)!.machine.cycle

export function append(h: History, machine: Machine, observation: Observation): History {
  const entries = [...h.entries, { machine, observation, edited: false }].slice(-LIMIT)
  return { entries, cursor: entries.length - 1 }
}
export function seek(h: History, cycle: number): History {
  const cursor = Math.min(Math.max(cycle - firstCycle(h), 0), h.entries.length - 1)
  return cursor === h.cursor ? h : { ...h, cursor }
}
/** Replaces the selected boundary and drops everything after it. */
export function replace(h: History, machine: Machine): History {
  const boundary = { ...current(h), machine, edited: true }
  return { entries: [...h.entries.slice(0, h.cursor), boundary], cursor: h.cursor }
}
