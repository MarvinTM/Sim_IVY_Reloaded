import type { Word } from './bits'
import { encode, INSTRUCTIONS, isRegister, RANGES, type Instruction } from './isa'

export type DiagnosticCode =
  | 'unknown-mnemonic' | 'unsupported-suffix' | 'wrong-operands' | 'invalid-register' | 'invalid-number'
  | 'out-of-range' | 'misaligned-origin' | 'overlap' | 'past-end'

/** Positions are one-based. Text is produced by the interface from code and params. */
export interface Diagnostic {
  readonly code: DiagnosticCode
  readonly line: number
  readonly column: number
  readonly endColumn: number
  readonly params: Readonly<Record<string, string | number>>
}
export interface AssembledWord {
  readonly address: Word
  readonly word: Word
  readonly line: number
}
export interface ProgramImage {
  readonly source: string
  readonly words: readonly AssembledWord[]
}
export type AssemblyResult =
  | { readonly ok: true; readonly image: ProgramImage }
  | { readonly ok: false; readonly diagnostics: readonly Diagnostic[] }

const forms = new Map<string, Instruction[]>()
const suffixes = new Map<string, string[]>()
for (const instruction of INSTRUCTIONS) {
  forms.set(instruction.mnemonic.toUpperCase(), [...(forms.get(instruction.mnemonic.toUpperCase()) ?? []), instruction])
  suffixes.set(instruction.base, [...new Set([...(suffixes.get(instruction.base) ?? []), instruction.suffix])])
}

/** Example of a valid form, such as `ADD.w Ra,Rb,Rd`. */
export function usage(instruction: Instruction): string {
  const names = { a: 'Ra', b: 'Rb', d: 'Rd', shift: '#n', address: 'n', offset: '#n', literal: '#n', disp16: '#n', disp26: '#n' }
  const operands = instruction.operands.map(kind => names[kind]).join(',')
  return operands ? `${instruction.mnemonic} ${operands}` : instruction.mnemonic
}

interface Token { readonly text: string; readonly start: number }

export function assemble(source: string): AssemblyResult {
  const diagnostics: Diagnostic[] = []
  const words: AssembledWord[] = []
  const owner = new Map<Word, number>()
  let cursor = 0

  source.split(/\r\n|\r|\n/).forEach((text, index) => {
    const line = index + 1
    const report = (code: DiagnosticCode, token: Token, params: Diagnostic['params'] = {}) =>
      diagnostics.push({ code, line, column: token.start + 1, endColumn: token.start + 1 + Math.max(1, token.text.length), params: { token: token.text, ...params } })

    const head = /^\s*(\S+)/.exec(text)
    if (!head || head[1]!.startsWith('#')) return
    const mnemonic: Token = { text: head[1]!, start: head[0].length - head[1]!.length }
    const rest = text.slice(head[0].length)
    const operands: Token[] = []
    if (rest.trim()) {
      let at = head[0].length
      for (const part of rest.split(',')) {
        operands.push({ text: part.trim(), start: at + (part.length - part.trimStart().length) })
        at += part.length + 1
      }
    }
    const number = (token: Token, digits: string): number | null => {
      if (/^[+-]?\d+$/.test(digits) && Number.isSafeInteger(Number(digits))) return Number(digits)
      report('invalid-number', token)
      return null
    }

    const name = mnemonic.text.toUpperCase()
    if (name === 'MEM') {
      if (operands.length !== 1) return void report('wrong-operands', mnemonic, { usage: 'MEM n' })
      const value = number(operands[0]!, operands[0]!.text)
      if (value === null) return
      if (value < 0 || value > 0xffff_ffff) return void report('out-of-range', operands[0]!, { min: 0, max: 0xffff_ffff })
      if (value % 4) return void report('misaligned-origin', operands[0]!)
      cursor = value
      return
    }

    // A malformed line still reserves its word, so later addresses stay meaningful.
    const address = cursor
    cursor += 4
    const candidates = forms.get(name)
    if (!candidates) {
      const known = suffixes.get(name.split('.')[0]!)
      if (known) report('unsupported-suffix', mnemonic, { valid: known.map(s => (s ? `.${s}` : name.split('.')[0]!)).join(', ') })
      else report('unknown-mnemonic', mnemonic)
      return
    }
    // The shape of each operand selects between forms, such as absolute and relative loads.
    const shape = (token: Token) => (/^r\d+$/i.test(token.text) ? 'R' : token.text.startsWith('#') ? '#' : 'n')
    const wanted = (i: Instruction) => i.operands.map(kind => (isRegister(kind) ? 'R' : kind === 'address' ? 'n' : '#')).join('')
    const form = candidates.find(i => wanted(i) === operands.map(shape).join(''))
    if (!form) return void report('wrong-operands', operands[0] ?? mnemonic, { usage: candidates.map(usage).join(' · ') })

    let valid = true
    const values = form.operands.map((kind, i) => {
      const token = operands[i]!
      if (isRegister(kind)) {
        const register = Number(token.text.slice(1))
        if (register > 31) { valid = false; report('invalid-register', token) }
        return register
      }
      const value = number(token, kind === 'address' ? token.text : token.text.slice(1).trim())
      if (value === null) { valid = false; return 0 }
      const [min, max] = RANGES[kind]
      if (value < min || value > max) { valid = false; report('out-of-range', token, { min, max }) }
      return value
    })
    if (address > 0xffff_fffc) return void report('past-end', mnemonic)
    const previous = owner.get(address)
    if (previous !== undefined) return void report('overlap', mnemonic, { address, line: previous })
    owner.set(address, line)
    if (valid) words.push({ address, word: encode(form, values), line })
  })

  if (diagnostics.length) return { ok: false, diagnostics }
  return { ok: true, image: { source, words: words.sort((a, b) => a.address - b.address) } }
}
