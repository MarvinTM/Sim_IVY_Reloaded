import { useState } from 'react'
import { useMessages } from '../i18n'
import type { Edit } from '../core'
import { format, interpretations, parse } from './format'
import { commands, useSession } from './session'

interface Props {
  readonly name: string
  readonly value: number | bigint
  readonly width: number
  readonly signed?: boolean
  readonly edit: (value: number | bigint) => Edit
  /** Extra text for the tooltip. */
  readonly note?: string
}

/** Shows a value and turns into a text box to change it. Enter commits, Escape cancels. */
export function ValueField({ name, value, width, signed, edit, note }: Props) {
  const t = useMessages()
  const radix = useSession(s => s.radix)
  const [draft, setDraft] = useState<string | null>(null)
  const [error, setError] = useState<string | null>(null)
  const shown = format(value, width, radix, signed)
  const close = () => { setDraft(null); setError(null) }

  if (draft === null) return (
    <button className="value" title={[interpretations(value, width), note].filter(Boolean).join('\n')} aria-label={`${t.edit(name)}: ${shown}`}
      onClick={() => { commands().pause(); setDraft(shown) }}>{shown}</button>
  )
  const commit = () => {
    if (draft === shown) return close()
    const parsed = parse(draft, width, radix)
    if (parsed === null) return setError(t.editErrors.invalid)
    if (BigInt(parsed) >= 1n << BigInt(width)) return setError(t.editErrors['out-of-range'](width))
    const result = commands().edit(edit(parsed))
    if (result === 'misaligned') return setError(t.editErrors.misaligned)
    if (result === 'out-of-range') return setError(t.editErrors['out-of-range'](width))
    close()
  }
  return (
    <span className="editing">
      <input autoFocus value={draft} aria-label={t.edit(name)} aria-invalid={error !== null} spellCheck={false} autoComplete="off"
        style={{ width: `${Math.max(shown.length + 2, 5)}ch` }}
        onFocus={event => event.target.select()} onChange={event => { setDraft(event.target.value); setError(null) }} onBlur={close}
        onKeyDown={event => {
          event.stopPropagation()
          if (event.key === 'Enter') {
            // Otherwise the same key press would answer the confirmation that may open.
            event.preventDefault()
            commit()
          }
          if (event.key === 'Escape') close()
        }} />
      {error && <span role="alert" className="error">{error}</span>}
    </span>
  )
}
