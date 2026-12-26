import { useEffect, useState } from 'react'
import { setLanguage, useLanguage, useMessages, type Language } from '../i18n'
import type { Mode } from '../core'
import { blocked, isStale, selected, type Speed } from '../session/store'
import { About, Confirmation } from './Dialogs'
import { History } from './History'
import { Icon } from './Icon'
import { Inspector } from './Inspector'
import { Processor } from './Processor'
import { Program } from './Program'
import { commands, session, useSession } from './session'
import { Switch } from './Switch'

const toggleRun = () => (session.getState().running ? commands().pause() : commands().run())

function Header({ onAbout }: { onAbout: () => void }) {
  const t = useMessages()
  const language = useLanguage()
  return (
    <header>
      <div className="logo">
        <svg className="emblem" viewBox="0 0 36 36" aria-hidden="true"><rect width="36" height="36" rx="8" fill="#102e40" /><path d="M7 9h5v18H7zM14 9h5v10l6-10h5L19 27h-5z" fill="#69e1bd" /><path d="M23 27l6-10v10z" fill="#ffc36a" /></svg>
        <h1>Sim_IVY</h1><small>Reloaded</small><span className="sep" /><span className="caption">{t.tagline}</span>
      </div>
      <div className="row">
        <Switch<Language> label={t.language} value={language} options={[['es', 'ES'], ['en', 'EN']]} onChange={setLanguage} />
        <button id="about" className="ghost" aria-label={t.about} onClick={() => { commands().pause(); onAbout() }}><Icon name="info" /><span>{t.about}</span></button>
      </div>
    </header>
  )
}

function Transport() {
  const t = useMessages()
  const running = useSession(s => s.running)
  const reason = useSession(blocked)
  const cycle = useSession(s => selected(s).machine.cycle)
  const oldest = useSession(s => s.history.cursor === 0)
  const speed = useSession(s => s.speed)
  const mode = useSession(s => s.baseline.mode)
  const state = reason ?? (running ? 'running' : cycle === 0 ? 'ready' : 'paused')
  const why = reason === 'stale' ? t.needsAssembly : reason === 'fault' ? t.faultHelp : undefined
  return (
    <div className="transport">
      <div className="group">
        <button id="run" className="primary" disabled={reason !== null} title={why} onClick={toggleRun}><Icon name={running ? 'pause' : 'play'} />{running ? t.pause : t.run}</button>
        <button className="square" aria-label={t.reset} title={t.reset} onClick={() => commands().reset()}><Icon name="reset" /></button>
        <button className="square" aria-label={t.back} title={`${t.back} (←)`} disabled={oldest} onClick={() => commands().back()}><Icon name="back" /></button>
        <button className="square" aria-label={t.step} title={why ?? `${t.step} (→)`} disabled={reason !== null} onClick={() => commands().step()}><Icon name="step" /></button>
        <select id="speed" aria-label={t.speed} value={speed} onChange={event => commands().setSpeed(Number(event.target.value) as Speed)}>{[1, 2, 5, 10].map(n => <option key={n} value={n}>{n} Hz</option>)}</select>
      </div>
      <span className="sep" /><div id="counter">{t.cycle} {cycle}</div>
      <span id="state" className={state}>{t.states[state]}</span>
      <label className="modeLabel"><span>{t.mode}</span>
        <select id="mode" aria-label={t.mode} value={mode} onChange={event => commands().setMode(event.target.value as Mode)}>
          {(Object.keys(t.modes) as Mode[]).map(id => <option key={id} value={id}>{t.modes[id]}</option>)}
        </select>
      </label>
    </div>
  )
}

function Notices() {
  const t = useMessages()
  const notice = useSession(s => s.notice)
  const fault = useSession(s => (blocked(s) === 'fault' ? s.fault : null))
  const conflict = useSession(s => s.save === 'conflict')
  const message = notice && (notice.kind === 'restored' ? t.notices.restored(notice.file, notice.cycle) : notice.kind === 'legacy-encoding' ? t.notices['legacy-encoding'](notice.file)
    : notice.kind === 'seed-conflict' ? t.notices['seed-conflict'](notice.address) : t.notices[notice.kind])
  return (
    <div role="status" className="notices">
      {fault && <div className="notice bad"><Icon name="warning" /><span><b>{t.faultTitle}</b> {t.faults[fault.code]({ value: fault.value, address: fault.address })} {t.faultHelp}</span></div>}
      {conflict && <div className="notice"><Icon name="warning" /><span>{t.conflictText}</span><button onClick={() => void commands().reloadSaved()}>{t.reloadSaved}</button><button onClick={() => commands().keepTab()}>{t.keepTab}</button></div>}
      {notice && <div className="notice"><Icon name="info" /><span>{message}</span>
        {notice.kind === 'seed-conflict' && <button onClick={() => commands().removeSeed()}>{t.removeData}</button>}
        <button className="square ghost" aria-label={t.dismiss} title={t.dismiss} onClick={() => commands().dismiss()}><Icon name="close" /></button></div>}
    </div>
  )
}

function Footer() {
  const t = useMessages()
  const example = useSession(s => s.example)
  const file = useSession(s => s.file)
  const save = useSession(s => s.save)
  const stale = useSession(isStale)
  return <footer className="bottom"><span>{example && !stale ? t.goals[example] : file}</span><span id="save">{t.save[save]}</span></footer>
}

export function App() {
  const language = useLanguage()
  const [about, setAbout] = useState(false)
  const [expanded, setExpanded] = useState(false)
  useEffect(() => { document.documentElement.lang = language }, [language])
  useEffect(() => {
    const onHide = () => { if (document.hidden && session.getState().running) commands().pause() }
    document.addEventListener('visibilitychange', onHide)
    return () => document.removeEventListener('visibilitychange', onHide)
  }, [])
  useEffect(() => {
    const onKey = (event: KeyboardEvent) => {
      if (event.altKey || event.metaKey || event.ctrlKey || event.defaultPrevented || document.querySelector('dialog[open]')) return
      const target = event.target as HTMLElement
      if (target.closest('input, select, .cm-editor')) return
      if (event.key === 'Escape') {
        if (session.getState().element) commands().select({ element: null })
        else setExpanded(false)
      } else if (event.key === 'ArrowLeft') commands().back()
      else if (event.key === 'ArrowRight') commands().step()
      else if (event.code === 'Space' && !target.closest('button')) toggleRun()
      else return
      event.preventDefault()
    }
    document.addEventListener('keydown', onKey)
    return () => document.removeEventListener('keydown', onKey)
  }, [])
  return (
    <>
      <Header onAbout={() => setAbout(true)} />
      <main>
        <Transport />
        <Notices />
        <div className="workspace"><Program /><Processor expanded={expanded} onExpand={setExpanded} /><Inspector /></div>
        <History />
        <Footer />
      </main>
      <Confirmation />
      {about && <About onClose={() => setAbout(false)} />}
    </>
  )
}
