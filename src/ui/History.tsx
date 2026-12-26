import { useLayoutEffect, useRef, useState, type CSSProperties } from 'react'
import { STAGES } from '../core'
import { useMessages } from '../i18n'
import { firstCycle, lastCycle, selected } from '../session/store'
import { Icon } from './Icon'
import { describeEvent, mnemonic, text } from './narrate'
import { commands, useSession } from './session'
import { stageStyle } from './stage'

const LABEL = 158
const COLUMN = 77

export function History() {
  const t = useMessages()
  const history = useSession(s => s.history)
  const { machine } = useSession(selected)
  const stage = useSession(s => s.stage)
  const area = useRef<HTMLDivElement>(null)
  const [width, setWidth] = useState(1000)
  useLayoutEffect(() => {
    const observer = new ResizeObserver(([entry]) => setWidth(entry!.contentRect.width))
    observer.observe(area.current!)
    return () => observer.disconnect()
  }, [])

  const total = history.entries.length
  const count = Math.max(3, Math.min(17, Math.floor((width - LABEL) / COLUMN)))
  const start = Math.max(0, Math.min(Math.max(0, history.cursor - Math.floor(count * 0.65)), total - count))
  const shown = history.entries.slice(start, start + count)
  const [first, last] = [firstCycle(history), lastCycle(history)]
  const followed = machine.occupants[stage]?.id

  return (
    <section className="panel trace" aria-label={t.history}>
      <div className="bar"><h2><Icon name="trace" />{t.history}</h2>
        <div className="row"><span className="dim small">{t.cyclesRange(first, last)}</span>
          <input id="slider" type="range" min={first} max={last} value={machine.cycle} disabled={first === last} aria-label={t.goToCycle} onChange={event => commands().seek(Number(event.target.value))} />
        </div>
      </div>
      <div id="timeline" ref={area}>
        <div id="grid" style={{ '--count': count } as CSSProperties}>
          <div className="cycleLabel">{t.cycle.toUpperCase()}</div>
          {Array.from({ length: count }, (_, i) => {
            const entry = shown[i]
            if (!entry) return <span key={`empty${i}`} />
            const { cycle } = entry.machine
            return <button key={cycle} data-cycle={cycle} className={`tick ${cycle === machine.cycle ? 'cursor' : ''}`} aria-current={cycle === machine.cycle ? 'step' : undefined}
              aria-label={`${t.cycle} ${cycle}${entry.edited ? ` · ${t.edited}` : ''}`} title={entry.edited ? t.edited : undefined} onClick={() => commands().seek(cycle)}>{cycle}{entry.edited && ' ✎'}</button>
          })}
          {STAGES.map(id => [
            <div key={id} className="label" style={stageStyle(id)}><b>{id}</b><span>{t.stages[id]}</span></div>,
            ...Array.from({ length: count }, (_, i) => {
              const entry = shown[i]
              if (!entry) return <span key={`${id}${i}`} />
              const { cycle, occupants } = entry.machine
              const token = occupants[id]
              const gate = entry.observation?.gates[id]
              const label = id === 'ID' && gate === 'hold' ? `Ⅱ ${t.hold}` : gate === 'clear' ? `✕ ${t.cleared}` : token ? mnemonic(token) : '·'
              const events = id === 'ID' ? entry.observation?.events.map(e => describeEvent(e, t).text) ?? [] : []
              const title = [`${t.cycle} ${cycle} · ${t.stages[id]} · ${token ? text(token) : label === '·' ? t.empty : label}`, ...events].join('\n')
              return (
                <button key={`${id}${cycle}`} data-cycle={cycle} data-stage={id} style={stageStyle(id)} title={title} aria-label={title}
                  className={`cell ${label === '·' ? 'idle' : ''} ${gate === 'hold' ? 'hold' : gate === 'clear' ? 'clear' : ''} ${cycle === machine.cycle ? 'cursor' : ''} ${token && token.id === followed && machine.mode !== 'single' ? 'same' : ''}`}
                  onClick={() => { commands().seek(cycle); commands().select({ stage: id, element: null }) }}>{label}</button>
              )
            }),
          ])}
        </div>
      </div>
    </section>
  )
}
