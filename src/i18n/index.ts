import { createStore } from 'zustand/vanilla'
import { useStore } from 'zustand'
import { en } from './en'
import { es } from './es'

export type Language = 'es' | 'en'
export type Messages = typeof es
const KEY = 'sim-ivy-language'

export function preferred(languages: readonly string[], saved: string | null): Language {
  if (saved === 'es' || saved === 'en') return saved
  const match = languages.map(tag => tag.slice(0, 2).toLowerCase()).find(tag => tag === 'es' || tag === 'en')
  return (match as Language | undefined) ?? 'en'
}
const read = () => { try { return localStorage.getItem(KEY) } catch { return null } }

export const languageStore = createStore<{ language: Language }>()(() => ({
  language: preferred(typeof navigator === 'undefined' ? [] : navigator.languages, read()),
}))
export function setLanguage(language: Language): void {
  languageStore.setState({ language })
  try { localStorage.setItem(KEY, language) } catch { /* The choice still applies to this visit. */ }
}
export const useLanguage = (): Language => useStore(languageStore, s => s.language)
export const useMessages = (): Messages => (useLanguage() === 'es' ? es : en)
