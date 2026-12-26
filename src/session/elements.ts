import { LATCHES, SIGNALS, type Edit, type LatchId, type Machine, type SignalId, type Stage } from '../core'

/** Registers drawn in the diagram that are not part of a pipeline register. */
const SPECIAL = {
  pc: { name: 'PC', width: 32, stage: 1, edit: 'pc' },
  RegPila: { name: 'SP', width: 32, stage: 5, edit: 'sp' },
  RegEstado: { name: 'RegEstado', width: 4, stage: 5, edit: 'status' },
  RHI: { name: 'RHI', width: 32, stage: 4, edit: 'hi' },
  RLO: { name: 'RLO', width: 32, stage: 4, edit: 'lo' },
} as const
export type SpecialId = keyof typeof SPECIAL
export type ElementId = SignalId | LatchId | SpecialId
export type ElementKind = 'register' | 'latch' | 'bus' | 'control'
export interface ElementInfo {
  readonly id: ElementId
  readonly name: string
  readonly width: number
  readonly stage: Stage
  readonly kind: ElementKind
}

const STAGE: readonly Stage[] = ['IF', 'ID', 'EX', 'MEM', 'WB']
export const isLatch = (id: ElementId): id is LatchId => id in LATCHES
export const isSignal = (id: ElementId): id is SignalId => id in SIGNALS

/** Several select lines are catalogued as buses. Their names say what they are. */
const isControl = (id: SignalId) => SIGNALS[id].kind === 'control' || /^(ControlMUX|UControl)/.test(id)

export function elementInfo(id: ElementId): ElementInfo {
  if (isLatch(id)) return { id, name: LATCHES[id].name, width: LATCHES[id].width, stage: STAGE[LATCHES[id].stage - 1]!, kind: 'latch' }
  if (isSignal(id)) return { id, name: SIGNALS[id].name, width: SIGNALS[id].width, stage: STAGE[SIGNALS[id].stage - 1]!, kind: isControl(id) ? 'control' : 'bus' }
  const { name, width, stage } = SPECIAL[id]
  return { id, name, width, stage: STAGE[stage - 1]!, kind: 'register' }
}
/** The value on show. A held signal shows what it will carry in the next cycle. */
export function elementValue(machine: Machine, id: ElementId): number | bigint {
  if (isLatch(id)) return machine.latches[id]
  if (isSignal(id)) return machine.held.get(id) ?? machine.signals[id]
  return machine.regs[SPECIAL[id].edit]
}
export function elementEdit(id: ElementId, value: number | bigint): Edit {
  if (isLatch(id)) return { kind: 'latch', id, value }
  if (isSignal(id)) return { kind: 'signal', id, value }
  return { kind: SPECIAL[id].edit, value: Number(value) }
}
export const ELEMENTS: readonly ElementInfo[] = [...Object.keys(LATCHES), ...Object.keys(SIGNALS)].map(id => elementInfo(id as ElementId))
