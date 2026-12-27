import { useEffect, useRef, type ReactNode } from 'react'
import { useMessages } from '../i18n'
import { commands, download, useSession } from './session'

function Modal({ children, label, onClose }: { children: ReactNode; label: string; onClose: () => void }) {
  const dialog = useRef<HTMLDialogElement>(null)
  useEffect(() => { dialog.current!.showModal() }, [])
  return <dialog ref={dialog} aria-label={label} onKeyDown={event => event.stopPropagation()} onCancel={event => { event.preventDefault(); onClose() }}>{children}</dialog>
}

/** Asks before a command discards something. */
export function Confirmation() {
  const t = useMessages()
  const pending = useSession(s => s.pending)
  if (!pending) return null
  const { title, text, confirm } = t.dialogs[pending.kind]
  const answer = (proceed: boolean) => commands().resolve(proceed)
  return (
    <Modal key={pending.kind} label={title} onClose={() => answer(false)}>
      <h2>{title}</h2><p>{text}</p>
      <div className="actions">
        <button autoFocus onClick={() => answer(false)}>{t.cancel}</button>
        {pending.kind === 'replace-draft' && <button onClick={() => { download(); answer(true) }}>{t.downloadAndContinue}</button>}
        <button className="primary" onClick={() => answer(true)}>{confirm}</button>
      </div>
    </Modal>
  )
}
export function About({ onClose }: { onClose: () => void }) {
  const t = useMessages()
  return (
    <Modal label={t.about} onClose={onClose}>
      <h2>Sim_IVY Reloaded</h2>
      {t.aboutText.map(paragraph => <p key={paragraph}>{paragraph}</p>)}
      <dl>{t.credits.map(([role, name]) => <div key={role}><dt>{role}</dt><dd>{name}</dd></div>)}</dl>
      <h3>{t.thanks}</h3>
      {t.thanksText.map(paragraph => <p key={paragraph}>{paragraph}</p>)}
      <h3>{t.shortcuts}</h3>
      <dl>{t.shortcutList.map(([key, action]) => <div key={key}><dt>{key}</dt><dd>{action}</dd></div>)}</dl>
      <div className="actions">
        <button onClick={() => { onClose(); commands().forget() }}>{t.forget}</button>
        <button autoFocus className="primary" onClick={onClose}>{t.close}</button>
      </div>
    </Modal>
  )
}
