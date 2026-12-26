// Writes random IVY programs for the differential test. Usage: node generate-programs.mjs <count> <seed> <out.json>
// Programs avoid the corrected defects that would change timing, and never write R0.
import { writeFileSync } from 'node:fs'
const [count, seed, out] = [Number(process.argv[2]), Number(process.argv[3]), process.argv[4]]
let state = seed >>> 0
const random = n => { state = (Math.imul(state, 1664525) + 1013904223) >>> 0; return Math.floor((state / 2 ** 32) * n) }
const pick = list => list[random(list.length)]
const source = () => `R${random(8)}`
const target = () => `R${1 + random(7)}`
const literal = () => pick([0, 1, -1, 2, 127, 128, 255, 256, 32767, -32768, random(65536) - 32768])
const kinds = [
  s => `${pick(['ADD', 'SUB', 'MULU', 'MULS', 'DIVU', 'DIVS', 'AND', 'OR'])}.${s} ${source()},${source()},${target()}`,
  s => `${pick(['ADDI', 'SUBI'])}.${s} ${source()},#${literal()},${target()}`,
  s => `${pick(['SHIFTL', 'SHIFTR', 'ROTL', 'ROTR'])}.${s} ${source()},#${random(32)},${target()}`,
  s => `${pick(['NOT', 'MOVE'])}.${s} ${source()},${target()}`,
  () => `${pick(['ANDI', 'ORI'])} ${source()},#${literal()},${target()}`,
  () => `MOVEI #${literal()},${target()}`,
  () => `${pick(['MOVEHI', 'MOVELO'])} ${target()}`,
  s => `LOAD.${s} ${pick([`${1024 + 4 * random(8)}`, `R0,#${1024 + 4 * random(8)}`])},${target()}`,
  s => (s === 'w' || random(2) ? `STORE.${s} ${source()},R0,#${1024 + 4 * random(8)}` : `STORE.${s} ${source()},${1024 + 4 * random(8)}`),
  () => `${pick(['LOADST', 'STOREST'])} R0,#${1024 + random(32)}`,
  s => `${pick(['PUSH', 'PUSH', 'POP'])}.${s} ${target()}`,
  () => `${pick(['JUMP', 'JAC', 'JOV', 'JZ', 'JNEG', 'JSUB', 'JSAC', 'JSOV', 'JSZ', 'JSNEG'])} #${pick([-3, -2, 0, 1, 2, 3])}`,
  () => `${pick(['JUMPR', 'JSUBR'])} R0,#${random(16)}`,
  () => pick(['NOP', 'RET', 'RETE']),
  () => `MOVEIST #${random(16)}`,
]
const programs = Array.from({ length: count }, () => ({
  gpr: [0, ...Array.from({ length: 7 }, () => pick([0, 1, 2, 7, 0x80, 0xff, 0x7fff, 0x8000, 0xffff, 0x7fffffff, 0x80000000, 0xffffffff, random(2 ** 32)]))],
  code: Array.from({ length: 16 }, () => pick(kinds)(pick(['b', 'hw', 'w']))),
}))
writeFileSync(out, JSON.stringify(programs))
