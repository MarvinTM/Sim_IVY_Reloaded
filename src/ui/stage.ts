import type { CSSProperties } from 'react'
import type { Stage } from '../core'

const COLORS: Record<Stage, readonly [bright: string, tint: string, tone: string]> = {
  IF: ['#65caff', '#dceefc', '#175a88'], ID: ['#b7a3ff', '#ede8fd', '#594098'], EX: ['#50e0ba', '#d7f3eb', '#076955'],
  MEM: ['#ffc36a', '#fdf0d8', '#8e5307'], WB: ['#ff95ac', '#fbe3ea', '#973954'],
}
export const bright = (stage: Stage): string => COLORS[stage][0]
export const stageStyle = (stage: Stage): CSSProperties =>
  ({ '--col': COLORS[stage][0], '--tint': COLORS[stage][1], '--tone': COLORS[stage][2] }) as CSSProperties
