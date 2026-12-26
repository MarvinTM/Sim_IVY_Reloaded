import { useCallback, useEffect, useLayoutEffect, useRef, useState, type PointerEvent } from 'react'
import { STAGES } from '../core'
import { useMessages } from '../i18n'
import { elementEdit, elementInfo, elementValue, isSignal, type ElementId } from '../session/elements'
import { selected } from '../session/store'
import { Icon } from './Icon'
import { narrate, text } from './narrate'
import { Detail, DETAIL, locate } from './schematic/Detail'
import { ENDS } from './schematic/ends'
import { Overview, OVERVIEW } from './schematic/Overview'
import { commands, useSession } from './session'
import { bright, stageStyle } from './stage'
import { Switch } from './Switch'
import { ValueField } from './ValueField'

interface View { readonly k: number; readonly x: number; readonly y: number }
const FIT: View = { k: 1, x: 0, y: 0 }
const MAX = 6

/** Zooms by `factor` around a point given in diagram units, keeping the drawing in the frame. */
function zoom(view: View, factor: number, [x, y]: readonly [number, number], [left, top, width, height]: readonly number[]): View {
  const k = Math.min(MAX, Math.max(1, view.k * factor))
  return clamp({ k, x: x - ((x - view.x) * k) / view.k, y: y - ((y - view.y) * k) / view.k }, [left!, top!, width!, height!])
}
const clamp = ({ k, x, y }: View, [left, top, width, height]: readonly number[]): View => {
  const bound = (value: number, start: number, size: number) => Math.min(start * (1 - k), Math.max((start + size) * (1 - k), value))
  return { k, x: bound(x, left!, width!), y: bound(y, top!, height!) }
}

function Stages() {
  const t = useMessages()
  const machine = useSession(s => selected(s).machine)
  const gates = useSession(s => selected(s).observation?.gates)
  const stage = useSession(s => s.stage)
  return (
    <div id="stages">
      {STAGES.map(id => {
        const token = machine.occupants[id]
        const state = gates?.[id] === 'hold' ? t.hold : gates?.[id] === 'clear' ? t.cleared : null
        const content = token ? text(token) : state ? '' : t.empty
        return (
          <button key={id} className={`stage ${token ? '' : 'vacant'}`} style={stageStyle(id)} aria-pressed={stage === id} title={`${t.stages[id]} · ${[state, content].filter(Boolean).join(' · ')}`}
            onClick={() => commands().select({ stage: id, address: null, element: null })}>
            <span className="name"><b>{id}</b><span>{t.stages[id]}</span></span>
            <code>{state && <em>{gates?.[id] === 'hold' ? 'Ⅱ' : '✕'} {state} </em>}{content}</code>
          </button>
        )
      })}
    </div>
  )
}

export function ElementCard({ id }: { id: ElementId }) {
  const t = useMessages()
  const boundary = useSession(selected)
  const { name, width, kind, stage } = elementInfo(id)
  const { machine, observation } = boundary
  const used = kind === 'register' || (observation?.used.has(id as never) ?? false)
  const held = isSignal(id) && machine.held.has(id)
  const ends = isSignal(id) ? ENDS[id].map(list => list.split(', ').map(part => t.components[part] ?? part).join(', ')) : null
  return (
    <div id="element">
      <div className="facts">
        <b style={{ color: bright(stage) }}>{name}</b>
        <span>{t.kinds[kind]} · {stage} · {t.bits(width)} · {used ? t.usedNow : t.unusedNow}</span>
        {ends && <span>{ends[0]} → {ends[1]}</span>}
        {t.descriptions[id] && <p>{t.descriptions[id]}</p>}
        {kind !== 'register' && <p className="hint">{isSignal(id) ? t.signalHelp : t.latchHelp}</p>}
      </div>
      <div className="edit">
        {held && <span className="heldTag">{t.held}</span>}
        <ValueField key={id} name={name} value={elementValue(machine, id)} width={width} edit={value => elementEdit(id, value)} />
        {held && <button onClick={() => commands().edit({ kind: 'signal', id, value: null })}>{t.release}</button>}
        <button className="square" aria-label={t.clearSelection} title={t.clearSelection} onClick={() => commands().select({ element: null })}><Icon name="close" /></button>
      </div>
    </div>
  )
}

function Insight() {
  const t = useMessages()
  const boundary = useSession(selected)
  const stage = useSession(s => s.stage)
  const element = useSession(s => s.element)
  const running = useSession(s => s.running)
  const mode = useSession(s => s.baseline.mode)
  if (element) return <ElementCard id={element} />
  const note = narrate(boundary, stage, t)
  const held = boundary.machine.held.size
  return (
    <div id="insight" aria-live={running ? 'off' : 'polite'}>
      <div>
        <b style={{ color: note.tone === 'warning' ? '#ffc36a' : bright(note.tone) }}>{note.title}</b>{note.text}
        {mode === 'unchecked' && <small>{t.uncheckedWarning}</small>}
        {held > 0 && <small className="heldTag">{t.heldCount(held)}</small>}
      </div>
      <code>{note.detail}</code>
    </div>
  )
}

export function Processor({ expanded, onExpand }: { expanded: boolean; onExpand: (value: boolean) => void }) {
  const t = useMessages()
  const boundary = useSession(selected)
  const { stage, element, running, radix } = { stage: useSession(s => s.stage), element: useSession(s => s.element), running: useSession(s => s.running), radix: useSession(s => s.radix) }
  const [detailed, setDetailed] = useState(false)
  const [controls, setControls] = useState(true)
  const [view, setView] = useState(FIT)
  const svg = useRef<SVGSVGElement>(null)
  const drag = useRef<{ x: number; y: number; moved: boolean } | null>(null)
  const frame = detailed ? DETAIL : OVERVIEW
  const center = [frame[0] + frame[2] / 2, frame[1] + frame[3] / 2] as const

  const toDiagram = (x: number, y: number): readonly [number, number] => {
    const point = new DOMPoint(x, y).matrixTransform(svg.current!.getScreenCTM()!.inverse())
    return [point.x, point.y]
  }
  useEffect(() => {
    const node = svg.current!
    // React registers wheel listeners as passive, which cannot prevent the page from zooming.
    const onWheel = (event: WheelEvent) => {
      if (!event.ctrlKey && !event.metaKey) return
      event.preventDefault()
      setView(v => zoom(v, Math.exp(-event.deltaY * 0.004), toDiagram(event.clientX, event.clientY), frame))
    }
    node.addEventListener('wheel', onWheel, { passive: false })
    return () => node.removeEventListener('wheel', onWheel)
  }, [frame])

  // The detailed drawing opens at a readable size, even if that leaves part of it outside the panel.
  useLayoutEffect(() => {
    const { width, height } = svg.current!.getBoundingClientRect()
    const scale = Math.min(width / frame[2], height / frame[3])
    setView(detailed && scale < 0.8 ? zoom(FIT, 1 / scale, [center[0], frame[1]], frame) : FIT)
  }, [detailed, expanded])
  // Brings an element chosen elsewhere into sight.
  useEffect(() => {
    if (!detailed || !element) return
    const box = svg.current!.getBoundingClientRect()
    const [left, top] = toDiagram(box.left, box.top), [right, bottom] = toDiagram(box.right, box.bottom)
    const [px, py] = locate(element)
    setView(v => {
      const x = v.x + px * v.k, y = v.y + py * v.k
      const inside = x > left && x < right && y > top && y < bottom
      return inside ? v : clamp({ k: v.k, x: center[0] - px * v.k, y: center[1] - py * v.k }, frame)
    })
  }, [element, detailed])

  const onElement = useCallback((id: ElementId) => { if (!drag.current?.moved) commands().select({ element: id, stage: elementInfo(id).stage, address: null }) }, [])
  const move = (event: PointerEvent) => {
    if (!drag.current || !event.buttons) return
    const [x0, y0] = toDiagram(drag.current.x, drag.current.y)
    const [x, y] = toDiagram(event.clientX, event.clientY)
    if (!drag.current.moved && Math.hypot(event.clientX - drag.current.x, event.clientY - drag.current.y) < 4) return
    drag.current = { x: event.clientX, y: event.clientY, moved: true }
    setView(v => clamp({ k: v.k, x: v.x + x - x0, y: v.y + y - y0 }, frame))
  }
  const by = (factor: number) => setView(v => zoom(v, factor, center, frame))
  const shared = { boundary, running, controls, element, onElement }

  return (
    <section className={`panel ${expanded ? 'expanded' : ''}`} id="processor" aria-label={t.datapath}>
      <div className="bar">
        <h2><Icon name="chip" />{t.datapath}</h2>
        <div className="tools">
          <Switch label={t.datapath} value={detailed ? 'detail' : 'overview'} options={[['overview', t.overview], ['detail', t.detail]]}
            onChange={value => setDetailed(value === 'detail')} />
          <button aria-pressed={controls} aria-label={t.controls} title={t.controls} onClick={() => setControls(!controls)}><Icon name="wires" /></button><span className="sep" />
          <button aria-label={t.zoomOut} title={t.zoomOut} disabled={view.k === 1} onClick={() => by(1 / 1.4)}><Icon name="minus" /></button>
          <button className="percent" title={t.fit} onClick={() => setView(FIT)}>{Math.round(view.k * 100)}%</button>
          <button aria-label={t.zoomIn} title={t.zoomIn} disabled={view.k === MAX} onClick={() => by(1.4)}><Icon name="plus" /></button><span className="sep" />
          <button aria-label={t.expand} title={t.expand} aria-pressed={expanded} onClick={() => onExpand(!expanded)}><Icon name="expand" /></button>
        </div>
      </div>
      <Stages />
      <div id="board">
        <div id="drawing">
          <svg id="diagram" ref={svg} viewBox={frame.join(' ')} role="group" aria-label={t.diagramHelp} className={view.k > 1 ? 'pannable' : undefined}
            onPointerDown={event => { drag.current = { x: event.clientX, y: event.clientY, moved: false } }} onPointerMove={move}>
            <g transform={`translate(${view.x} ${view.y}) scale(${view.k})`}>
              {detailed ? <Detail {...shared} radix={radix} onRegister={onElement} />
                : <Overview {...shared} stage={stage} onStage={id => { if (!drag.current?.moved) commands().select({ stage: id, address: null, element: null }) }} />}
            </g>
          </svg>
        </div>
      </div>
      <Insight />
    </section>
  )
}
