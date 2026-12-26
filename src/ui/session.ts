import { useStore } from 'zustand'
import { browserStorage } from '../session/storage'
import { createSession, type Commands, type Session } from '../session/store'

const KEY = 'sim-ivy-view'
const ALLOWED = { radix: [16, 10, 2], speed: [1, 2, 5, 10], tab: ['registers', 'memory', 'internal'], view: ['code', 'source'] } as const

export const session = createSession(typeof indexedDB === 'undefined' ? null : browserStorage)
export const useSession = <T,>(selector: (s: Session & Commands) => T): T => useStore(session, selector)
/** Commands never change, so they can be used outside rendering. */
export const commands = (): Commands => session.getState()

export function restorePreferences(): void {
  try {
    const saved = JSON.parse(localStorage.getItem(KEY) ?? '{}') as Record<string, unknown>
    session.setState(Object.fromEntries(Object.entries(ALLOWED).filter(([key, values]) => (values as readonly unknown[]).includes(saved[key])).map(([key]) => [key, saved[key]])))
  } catch { /* Preferences are optional. */ }
  session.subscribe((s, before) => {
    if (s.radix === before.radix && s.speed === before.speed && s.tab === before.tab && s.view === before.view) return
    try { localStorage.setItem(KEY, JSON.stringify({ radix: s.radix, speed: s.speed, tab: s.tab, view: s.view })) } catch { /* Same. */ }
  })
}

export function download(): void {
  const { draft, file } = session.getState()
  const url = URL.createObjectURL(new Blob([draft], { type: 'text/plain;charset=utf-8' }))
  const link = Object.assign(document.createElement('a'), { href: url, download: file })
  link.click()
  setTimeout(() => URL.revokeObjectURL(url), 1000)
}
export async function openFile(file: File): Promise<void> {
  try {
    commands().openFile(file.name, new Uint8Array(await file.arrayBuffer()))
  } catch {
    session.setState({ notice: { kind: 'read-failed' } })
  }
}
