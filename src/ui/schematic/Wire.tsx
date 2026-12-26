import { memo } from 'react'
import type { SignalId } from '../../core'
import { elementInfo, elementValue } from '../../session/elements'
import type { Boundary } from '../../session/history'
import { bright } from '../stage'

export interface DiagramProps {
  readonly boundary: Boundary
  readonly running: boolean
  readonly controls: boolean
  readonly element: string | null
  readonly onElement: (id: SignalId) => void
}
interface WireProps {
  readonly id: SignalId
  readonly d: string
  readonly used: boolean
  readonly held: boolean
  readonly selected: boolean
  readonly running: boolean
  readonly value: string
  readonly arrow?: boolean
  readonly onElement: (id: SignalId) => void
}

const Path = memo(({ id, d, used, held, selected, running, value, arrow = true, onElement }: WireProps) => {
  const { name, kind, stage } = elementInfo(id)
  const classes = ['wire', kind === 'control' && 'control', used && 'used', held && 'held', selected && 'selected'].filter(Boolean).join(' ')
  return (
    <g className={classes} data-wire={id} style={{ color: bright(stage) }} onClick={event => { event.stopPropagation(); onElement(id) }}>
      <title>{`${name} = ${value}`}</title>
      <path className="hit" d={d} />
      <path className="line" d={d} markerEnd={arrow ? 'url(#arrow)' : undefined} />
      {running && used && kind !== 'control' && <path className="flow" d={d} />}
    </g>
  )
})

/** Draws one signal. Dim unless its value contributed to this cycle. */
export function Wire({ id, d, arrow, boundary, running, element, onElement }: DiagramProps & { id: SignalId; d: string; arrow?: boolean }) {
  const { machine, observation } = boundary
  return <Path id={id} d={d} arrow={arrow} used={observation?.used.has(id) ?? false} held={machine.held.has(id)} selected={element === id}
    running={running} value={`0x${elementValue(machine, id).toString(16).toUpperCase()}`} onElement={onElement} />
}
export const Arrow = () => (
  <defs><marker id="arrow" markerWidth="5" markerHeight="5" orient="auto" refX="4.3" refY="2.5"><path d="M0 0L5 2.5L0 5Z" fill="context-stroke" /></marker></defs>
)
