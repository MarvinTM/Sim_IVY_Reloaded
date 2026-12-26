import type { Seed } from '../core'
import { SOURCES } from './example-sources'

export type ExampleId = keyof typeof SOURCES | 'dependency'
export interface Example {
  readonly id: ExampleId
  readonly file: string
  readonly source: string
  readonly seed: Seed
  /** Address of the last instruction, where automatic execution pauses once. */
  readonly stop: number
}

const example = (id: keyof typeof SOURCES, stop: number, seed: Seed = {}): Example => ({ id, file: `${id}.asm`, source: SOURCES[id], seed, stop })

export const EXAMPLES: readonly Example[] = [
  example('factorial', 28),
  example('max_comun_divisor', 44),
  example('multiplicador', 52),
  example('dir_ip', 20, { memory: [{ address: 24, bytes: [0xc0, 0xa8, 1, 0x29, 0xff, 0xff, 0xff, 0] }] }),
  example('producto_escalar', 56, { memory: [{ address: 64, bytes: [0, 1, 0, 5, 0, 2, 0, 6, 0, 3, 0, 7, 0, 4, 0, 8] }] }),
  {
    id: 'dependency', file: 'dependency.asm', stop: 8, seed: { gpr: { 1: 7, 2: 5, 4: 3 } },
    source: '# Dependencia de datos\nADD.w R1,R2,R3\nADD.w R3,R4,R5\nMOVEI #3,R8\n',
  },
]
export const exampleById = (id: string | null): Example | undefined => EXAMPLES.find(e => e.id === id)
