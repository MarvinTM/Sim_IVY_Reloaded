import type { ReactNode } from 'react'
import type { SignalId, Stage } from '../../core'
import { useMessages } from '../../i18n'
import { hex } from '../format'
import { bright } from '../stage'
import { Arrow, Wire, type DiagramProps } from './Wire'

export const OVERVIEW = [0, 0, 900, 354] as const

const Label = ({ x, y, children, small = false }: { x: number; y: number; children: ReactNode; small?: boolean }) =>
  <text x={x} y={y} className={small ? 'tiny' : undefined}>{children}</text>
const Box = ({ x, y, w, h, children }: { x: number; y: number; w: number; h: number; children: string }) => (
  <><rect className="box" x={x} y={y} width={w} height={h} rx="5" /><Label x={x + w / 2} y={y + h / 2 + 5}>{children}</Label></>
)
const Mux = ({ x, y }: { x: number; y: number }) => <><path className="box" d={`M${x} ${y}l25 9v38l-25 9z`} /><Label x={x + 12} y={y + 33}>M</Label></>

const WIRES: readonly (readonly [SignalId, string])[] = [
  ['PCDireccion', 'M51 162V189H90V203'], ['DatoInstruc', 'M90 246V262H142V224H170'], ['PCSumador', 'M82 144H105V89'],
  ['SumadorST1PC', 'M130 78H170'], ['MUX10PC', 'M130 60H150V28H36V126'],
  ['ST1InstControl', 'M190 224H207V71H236'], ['busOp1', 'M207 177H228'], ['regST2Op1', 'M311 161H350'], ['regST2Op2', 'M311 200H350'],
  ['ST1PCST2PC', 'M190 112H350'], ['controlST2OpInmediato', 'M318 93V251H350'],
  ['ST2PCMUX1', 'M370 112H400'], ['ST2Op1MUX1', 'M370 161H384V139H400'], ['ST2Op2MUX2', 'M370 200H400'], ['ST2OpInmediatoMUX2', 'M370 251H384V232H400'],
  ['MUX1ALU', 'M425 124H450V139H461'], ['MUX2ALU', 'M425 216H450V206H461'], ['ALUST3ALUResul', 'M517 173H530'],
  ['ST3ALUResulST4ALUResul', 'M550 160H581V110H710'], ['MUX4busDireccion2', 'M550 180H608'], ['MUX3busDato2', 'M550 224H581V201H608'], ['busDato2ST4DatoLeido', 'M686 173H710'],
  ['ST4ALUResulMUX6', 'M730 110H769V149H804'], ['ST4DatoLeidoMUX6', 'M730 173H804'], ['ST4Op2MUX6', 'M730 224H769V196H804'],
  ['MUX6Registros', 'M839 173H867V309H270V218'], ['MUX5RegEstado', 'M839 190H850V251H832'], ['ST4ALUResulMUX7', 'M720 283V328H16V144H22'],
]
const CONTROLS: readonly (readonly [SignalId, string])[] = [
  ['UControlSelecMUX10', 'M260 49V14H60V126'], ['UControlST2ControlST3', 'M324 72H350'],
  ['ControlMUX1', 'M360 57V36H412V100'], ['ControlMUX2', 'M392 36V178H412V192'], ['ST2ALUOpALU', 'M412 36H489V121'],
  ['ControlEscribirMemoria', 'M540 57V36H647V131'], ['ControlMUX6', 'M720 57V36H821V133'],
]
const LATCHES = [180, 360, 540, 720]

export function Overview({ stage, onStage, ...props }: DiagramProps & { stage: Stage; onStage: (stage: Stage) => void }) {
  const t = useMessages()
  const { machine } = props.boundary
  const unit = (id: Stage, children: ReactNode) => (
    <g data-unit={id} className={stage === id ? 'focus' : undefined} style={{ color: machine.occupants[id] ? bright(id) : '#768e9f' }} onClick={() => onStage(id)}>{children}</g>
  )
  return (
    <>
      <Arrow />
      {props.controls && CONTROLS.map(([id, d]) => <Wire key={id} id={id} d={d} {...props} />)}
      {props.controls && <text x="589" y="25" className="tiny">{t.parts.controls}</text>}
      {LATCHES.map((x, i) => (
        <g key={x}>
          <rect x={x - 10} y="57" width="20" height="226" rx="4" className="pipe" />
          <g transform={`translate(${x},259) rotate(-90)`}><Label x={0} y={4} small>{`ST${i + 1}`}</Label></g>
          {[83, 107, 131, 155, 179, 203].map(y => <path key={y} d={`M${x - 5} ${y}h10`} stroke="#7993a5" />)}
        </g>
      ))}
      {WIRES.map(([id, d]) => <Wire key={id} id={id} d={d} {...props} />)}
      {unit('IF', <>
        <Box x={22} y={126} w={60} h={36}>PC</Box><Box x={46} y={203} w={88} h={43}>{t.parts.instructions}</Box><Box x={80} y={49} w={50} h={40}>+4</Box>
        <Label x={70} y={277} small>{hex(machine.regs.pc)}</Label>
      </>)}
      {unit('ID', <>
        <Box x={236} y={49} w={88} h={44}>{t.parts.control}</Box><Box x={228} y={145} w={83} h={73}>{t.parts.registers}</Box>
        <Label x={235} y={236} small>32 × 32</Label>
      </>)}
      {unit('EX', <>
        <Mux x={400} y={96} /><Mux x={400} y={188} />
        <path className="box" d="M461 108L517 135V210L461 237V195L473 173L461 151Z" /><Label x={490} y={178}>ALU</Label>
        <Label x={459} y={272} small>{`ALU ${BigInt.asIntN(32, machine.signals.ALUST3ALUResul)}`}</Label>
      </>)}
      {unit('MEM', <>
        <Box x={608} y={131} w={78} h={87}>{t.parts.data}</Box>
        <Label x={645} y={102} small>{t.parts.result}</Label>
      </>)}
      {unit('WB', <>
        <path className="box" d="M804 126L839 141V205L804 220Z" /><Label x={821} y={178}>M</Label>
        <Box x={759} y={234} w={73} h={34}>{t.parts.status}</Box>
      </>)}
      <Label x={557} y={302} small>{t.parts.writeback}</Label>
      <Label x={90} y={344} small>{t.branch}</Label>
    </>
  )
}
