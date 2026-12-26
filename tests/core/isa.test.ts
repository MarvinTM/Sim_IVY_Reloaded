import { readFileSync } from 'node:fs'
import { describe, expect, it } from 'vitest'
import { assemble, decode, disassemble, INSTRUCTIONS, registerField } from '../../src/core'

const rows = readFileSync(new URL('../../docs/isa-vectors.csv', import.meta.url), 'utf8').trim().split('\n').slice(1)
  .map(line => [...line.matchAll(/(?:^|,)(?:"([^"]*)"|([^,]*))/g)].map(m => m[1] ?? m[2]!))

describe('instruction vectors from Sim_IVY 1.2', () => {
  it('covers every instruction form', () => {
    expect(rows).toHaveLength(89)
    expect(new Set(rows.map(r => decode(parseInt(r[1]!, 16))))).toEqual(new Set(INSTRUCTIONS))
  })
  it.each(rows)('%s encodes as %s', (assembly, hex, decoded, read1, read2, write, readsStatus, writesStatus, stack) => {
    const word = parseInt(hex!, 16)
    const built = assemble(assembly!)
    expect(built.ok && built.image.words).toEqual([{ address: 0, word, line: 1 }])
    expect(disassemble(word)).toBe(decoded)

    const i = decode(word)!
    const reads = i.reads.map(kind => `R${registerField(word, kind)}`)
    let expectedReads = [read1, read2].filter(Boolean)
    let expectedWrite = write
    // Corrected defects D4 and D5.
    if (assembly === 'STORE.w R3,4') expectedReads = ['R3']
    if (i.base === 'MOVEI' || /^(SHIFT|ROT)/.test(i.base)) expectedReads = expectedReads.filter(r => r !== 'R0')
    if (i.base === 'MOVEIST') expectedWrite = ''
    expect(reads).toEqual(expectedReads)
    expect(i.writes ? `R${registerField(word, i.writes)}` : '').toBe(expectedWrite)
    expect([i.readsStatus, i.writesStatus, i.usesStack].map(String)).toEqual([readsStatus, writesStatus, stack])
  })
})
