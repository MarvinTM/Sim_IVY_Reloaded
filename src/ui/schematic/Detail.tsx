import { SIGNALS, STAGES, type SignalId, type Stage } from '../../core'
import { useMessages } from '../../i18n'
import { elementInfo, elementValue, type ElementId } from '../../session/elements'
import type { Radix } from '../../session/store'
import { format, interpretations } from '../format'
import { bright } from '../stage'
import { JUNCTIONS, REGISTER_AT, ROUTES } from './geometry'
import { Arrow, Wire, type DiagramProps } from './Wire'

/** The frame of the original diagram. */
export const DETAIL = [122, -25, 998, 665] as const

const paths = Object.fromEntries(Object.entries(ROUTES).map(([id, points]) => [id, `M${points.map(p => p.join(' ')).join('L')}`]))
const wires = (Object.keys(SIGNALS) as SignalId[]).filter(id => id in ROUTES)
const plain = wires.filter(id => elementInfo(id).kind !== 'control')
const controlled = wires.filter(id => elementInfo(id).kind === 'control')
const registers = Object.keys(REGISTER_AT) as ElementId[]
const PANELS = [225, 460, 700, 900]
const MUXES: readonly (readonly [number, number, string])[] = [
  [175, 70, '7'], [140, 70, '10'], [620, 240, '1'], [620, 320, '2'], [620, 423, 'E'], [850, 240, '4'], [850, 335, '3'], [1050, 240, '6'], [1050, 330, '5'], [1050, 390, '8'],
]

/** A point on the element, to bring it into view. */
export function locate(id: ElementId): readonly [number, number] {
  const box = REGISTER_AT[id]
  if (box) return [box[0] + 37, box[1] + 7]
  const route = ROUTES[id]!
  return route[Math.floor(route.length / 2)]!
}

/** Long values keep their low digits, except in binary, where the original showed the first ones. */
function short(value: number | bigint, width: number, radix: Radix): string {
  const text = format(value, width === 64 && value < 2n ** 32n ? 32 : width, radix)
  return text.length <= 10 ? text : radix === 2 ? `${text.replaceAll(' ', '').slice(0, 9)}…` : `…${text.slice(-9)}`
}

const Lines = ({ x, y, text }: { x: number; y: number; text: string }) => {
  const [first, ...rest] = text.split(' ')
  return <text x={x} y={y}>{first}<tspan x={x} dy="12">{rest.join(' ')}</tspan></text>
}

export function Detail({ radix, onRegister, ...props }: DiagramProps & { radix: Radix; onRegister: (id: ElementId) => void }) {
  const t = useMessages()
  const { boundary: { machine, observation }, element } = props
  const block = (x: number, y: number, w: number, h: number, label: string) => (
    <g key={label}><rect className="box" x={x} y={y} width={w} height={h} />{label.includes(' ') ? <Lines x={x + w / 2} y={y + h / 2 - 2} text={label} /> : <text x={x + w / 2} y={y + h / 2 + 4}>{label}</text>}</g>
  )
  // A pipeline register is coloured by the instruction that has just been written into it.
  const status = (stage: Stage) => observation?.gates[stage] ?? 'idle'
  return (
    <g className="detail">
      <Arrow />
      <rect className="frame" x={DETAIL[0]} y={DETAIL[1]} width={DETAIL[2]} height={DETAIL[3]} />
      {PANELS.map((x, i) => (
        <g key={x} className={`panelST ${status(STAGES[i]!)}`}>
          <rect x={x} y="5" width="85" height="485" rx="3" />
          <text x={x + 42.5} y="0">{`ST${i + 1}`}</text>
        </g>
      ))}
      {plain.map(id => <Wire key={id} id={id} d={paths[id]!} arrow {...props} />)}
      {props.controls && controlled.map(id => <Wire key={id} id={id} d={paths[id]!} arrow {...props} />)}
      {wires.filter(id => JUNCTIONS.has(id) && (props.controls || elementInfo(id).kind !== 'control')).map(id => {
        const [x, y] = ROUTES[id]![0]!
        return <circle key={id} cx={x} cy={y} r="2" fill={observation?.used.has(id) ? bright(elementInfo(id).stage) : '#48647a'} />
      })}
      <g className="blocks">
        {block(330, 100, 100, 100, t.parts.controlUnit)}
        {block(330, 250, 100, 100, t.parts.bank)}
        {block(165, 200, 45, 45, '+4')}
        {block(585, 330, 23, 20, '×4')}
        {block(596, 360, 11, 12, '4')}
        {block(987, 364, 35, 20, 'CVZN')}
        {block(990, 410, 35, 18, '−4')}
        <rect className="box" x="630" y="560" width="270" height="70" /><Lines x={674} y={574} text={t.parts.decoder} />
        <path className="box" d="M650 250v30l10 10v30l-10 10v30l40-35v-40z" /><text x="675" y="309">ALU</text>
        {MUXES.map(([x, y, name]) => <g key={name}><rect className="box" x={x} y={y} width="20" height="50" /><text x={x + 10} y={y + 22}>M</text><text x={x + 10} y={y + 35}>{name}</text></g>)}
      </g>
      {registers.map(id => {
        const [x, y] = REGISTER_AT[id]!
        const { name, width, stage, kind } = elementInfo(id)
        const value = elementValue(machine, id)
        const used = kind === 'register' || (observation?.used.has(id as SignalId) ?? false)
        const classes = ['register', used && 'used', element === id && 'selected', machine.held.has(id as SignalId) && 'held'].filter(Boolean).join(' ')
        return (
          <g key={id} className={classes} style={{ color: bright(stage) }} data-register={id} onClick={event => { event.stopPropagation(); onRegister(id) }}>
            <title>{`${name} = ${interpretations(value, width)}`}</title>
            <rect x={x} y={y} width="75" height="15" rx="2" />
            <text className="name" x={x + 1} y={y - 2}>{name.replace(/^ST\d/, '')}</text>
            <text className="number" x={x + 37.5} y={y + 11.5}>{short(value, width, radix)}</text>
          </g>
        )
      })}
    </g>
  )
}
