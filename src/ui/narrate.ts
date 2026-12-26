import { ALU, decode, disassemble, low, signExtend, widthOf, type EventRecord, type Machine, type Observation, type Stage, type Token, type Write } from '../core'
import type { Messages } from '../i18n'
import type { Boundary } from '../session/history'
import { hex } from './format'

export const text = (token: Token): string => disassemble(token.word) ?? hex(token.word, 8)
export const mnemonic = (token: Token): string => text(token).split(' ')[0]!

export interface Note {
  readonly tone: Stage | 'warning'
  readonly title: string
  readonly text: string
  readonly detail: string
}

export function describeEvent(event: EventRecord, t: Messages): { title: string; text: string } {
  if (event.kind === 'branch') return { title: t.branch, text: t.branchText(text(event.token)) }
  if (event.kind === 'overwrite') return { title: t.overwrite, text: t.overwriteText(hex(event.token.address)) }
  const [consumer, producer] = [text(event.consumer), text(event.producer)]
  const reason = event.resource === 'register' ? t.stallRegister(consumer, `R${event.register}`, producer)
    : event.resource === 'status' ? t.stallStatus(consumer, producer) : t.stallStack(consumer, producer)
  return { title: t.stall, text: reason }
}

const SYMBOLS: Record<number, string> = {
  [ALU.add]: '+', [ALU.sub]: '−', [ALU.mulu]: '×', [ALU.muls]: '×', [ALU.divu]: '÷', [ALU.divs]: '÷',
  [ALU.shiftl]: '<<', [ALU.shiftr]: '>>', [ALU.rotl]: '⟲', [ALU.rotr]: '⟳', [ALU.and]: 'AND', [ALU.or]: 'OR',
}
/** The ALU operation of this cycle, from the values it really received. */
export function aluText({ signals }: Machine): string {
  const op = signals.ST2ALUOpALU
  const width = widthOf(signals.ST2TamanyoALUALU)
  const signed = op === ALU.muls || op === ALU.divs
  const operand = (value: number) => (signed ? signExtend(low(value, width), width) : low(value, width))
  const wide = signed ? BigInt.asIntN(op === ALU.muls ? width * 2 : width, signals.ALUST3ALUResul) : signals.ALUST3ALUResul
  // Division returns the remainder in the high half.
  const result = op === ALU.divu || op === ALU.divs ? (signed ? BigInt.asIntN(32, signals.ALUST3ALUResul) : BigInt.asUintN(32, signals.ALUST3ALUResul)) : wide
  const [a, b] = [operand(signals.MUX1ALU), operand(signals.MUX2ALU)]
  if (op === ALU.not) return `NOT ${a} → ${result}`
  return op === ALU.pass ? `${a} → ${result}` : `${a} ${SYMBOLS[op] ?? '?'} ${b} → ${result}`
}

const NAMES = { pc: 'PC', sp: 'SP', status: 'CVZN', hi: 'RHI', lo: 'RLO' } as const
export function writeText({ target, before, after }: Write): string {
  if (target.kind === 'memory') return `[${hex(target.address)}] ${hex(before, target.size * 2)} → ${hex(after, target.size * 2)}`
  if (target.kind === 'gpr') return `R${target.index}  ${before} → ${after}`
  if (target.kind === 'status') return `CVZN  ${before.toString(2).padStart(4, '0')} → ${after.toString(2).padStart(4, '0')}`
  return `${NAMES[target.kind]}  ${hex(before)} → ${hex(after)}`
}

function stageDetail(stage: Stage, token: Token, machine: Machine, { used, writes }: Observation): string {
  const { signals } = machine
  const own = writes.filter(write => write.token === token.id)
  switch (stage) {
    case 'IF': return `[${hex(token.address)}] = ${hex(token.word, 8)}`
    case 'ID': return [
      used.has('regST2Op1') && `R${signals.busOp1} = ${signals.regST2Op1}`, used.has('regST2Op2') && `R${signals.busOp2} = ${signals.regST2Op2}`,
      used.has('controlST2OpInmediato') && `# ${signals.controlST2OpInmediato | 0}`,
    ].filter(Boolean).join(' · ')
    case 'EX': return used.has('ALUST3ALUResul') ? aluText(machine) : ''
    case 'MEM': {
      if (used.has('busDato2ST4DatoLeido') && !own.some(write => write.target.kind === 'memory')) return `[${hex(signals.busDireccion2)}] → ${hex(signals.busDato2ST4DatoLeido, 8)}`
      return own.filter(write => ['memory', 'hi', 'lo'].includes(write.target.kind)).map(writeText).join(' · ')
    }
    case 'WB': return own.filter(write => write.target.kind === 'gpr' || write.target.kind === 'sp' || (write.target.kind === 'pc' && token.taken)
      || (write.target.kind === 'status' && (write.before !== write.after || !own.some(w => w.target.kind === 'gpr')))).map(writeText).join(' · ')
  }
}

/** The short explanation under the diagram. Problems take priority over the selected stage. */
export function narrate({ machine, observation }: Boundary, stage: Stage, t: Messages): Note {
  const token = machine.occupants[stage]
  if (observation?.events.length) {
    const event = observation.events[0]!
    const described = observation.events.map(e => describeEvent(e, t))
    return {
      tone: 'warning', title: [...new Set(described.map(d => d.title))].join(' · '), text: described.map(d => d.text).join(' '),
      detail: event.kind === 'branch' ? observation.discarded.map(mnemonic).join(' · ') : '',
    }
  }
  if (machine.cycle === 0) return { tone: 'EX', title: t.ready, text: t.readyText(hex(machine.regs.pc)), detail: '' }
  const title = `${stage} · ${t.stages[stage]}`
  if (!token || !observation) {
    const waiting = stage === 'IF' && observation?.gates.IF === 'hold'
    return { tone: stage, title, text: token ? text(token) : waiting ? t.waitingBranch : t.emptyStage, detail: token ? `@ ${hex(token.address)}` : '' }
  }
  const instruction = decode(token.word)
  const action = stage === 'EX' && !observation.used.has('ALUST3ALUResul') ? 'EXpass'
    : stage === 'MEM' && !(observation.used.has('busDato2ST4DatoLeido') || observation.writes.some(w => w.token === token.id && w.target.kind === 'memory')) ? 'MEMpass' : stage
  return { tone: stage, title, text: `${text(token)} · ${t.actions[action]}`, detail: instruction ? stageDetail(stage, token, machine, observation) : '' }
}
