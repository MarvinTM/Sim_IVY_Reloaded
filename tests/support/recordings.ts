import { readFileSync } from 'node:fs'
import type { Mode, Seed } from '../../src/core'

interface Recording { src: string; mem: string[]; events: string[]; ops: string[]; modes: number[][][] }
/** Traces captured from Sim_IVY 1.2, embedded in the mockup. See section 6 of the IVY-1 reference. */
export const recordings: Record<string, Recording> = JSON.parse(
  /<script id="recordings"[^>]*>([\s\S]*?)<\/script>/.exec(readFileSync(new URL('../../docs/mockup.html', import.meta.url), 'utf8'))![1]!)

export const MODES: readonly Mode[] = ['single', 'multi', 'unchecked', 'checked']
export const seeds: Record<string, Seed> = {
  dir_ip: { memory: [{ address: 24, bytes: [0xc0, 0xa8, 1, 0x29, 255, 255, 255, 0] }] },
  producto_escalar: { memory: [{ address: 64, bytes: [0, 1, 0, 5, 0, 2, 0, 6, 0, 3, 0, 7, 0, 4, 0, 8] }] },
  dependency: { gpr: { 1: 7, 2: 5, 4: 3 } },
}
