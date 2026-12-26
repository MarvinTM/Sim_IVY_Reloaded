import { useState } from 'react'
import { decode, disassemble, registerField, STAGES, type Machine, type Observation, type Token } from '../core'
import { useMessages } from '../i18n'
import { elementEdit, ELEMENTS, elementValue, isSignal } from '../session/elements'
import { previous, selected, type Radix, type Tab } from '../session/store'
import { format, hex, parse } from './format'
import { text } from './narrate'
import { commands, useSession } from './session'
import { stageStyle } from './stage'
import { Switch } from './Switch'
import { ValueField } from './ValueField'

type Target = 'pc' | 'sp' | 'hi' | 'lo' | number

/** Instructions already in flight that will write a general-purpose register. */
function pendingWriters(machine: Machine): Map<number, Token> {
  const writers = new Map<number, Token>()
  if (machine.mode === 'single') return writers
  for (const stage of ['IF', 'ID', 'EX', 'MEM'] as const) {
    const token = machine.occupants[stage]
    const writes = token && decode(token.word)?.writes
    if (writes) writers.set(registerField(token.word, writes), token)
  }
  return writers
}
const wrote = (observation: Observation | null, target: Target) =>
  observation?.writes.some(({ target: t }) => (typeof target === 'number' ? t.kind === 'gpr' && t.index === target : t.kind === target)) ?? false

function RegisterRow({ name, target, machine, before, observation, pending }: { name: string; target: Target; machine: Machine; before: Machine; observation: Observation | null; pending?: Token }) {
  const t = useMessages()
  const radix = useSession(s => s.radix)
  const read = (m: Machine) => (typeof target === 'number' ? m.regs.gpr[target]! : m.regs[target])
  const [value, old] = [read(machine), read(before)]
  const address = target === 'pc' || target === 'sp'
  const written = !address && wrote(observation, target)
  return (
    <div className={`reg ${value !== old ? 'diff' : ''} ${address ? 'special' : ''}`} data-reg={name}>
      <b>{name}</b>
      {written && <span className="dot" title={t.written} aria-label={t.written}>●</span>}
      {pending && <span className="pending" title={t.pendingWrite(text(pending))} aria-label={t.pendingWrite(text(pending))}>◌</span>}
      {value !== old && radix !== 2 && <span className="old" title={t.was}>{format(old, 32, radix, !address)} →</span>}
      <ValueField name={name} value={value} width={32} signed={!address} note={pending && t.pendingWrite(text(pending))}
        edit={v => (typeof target === 'number' ? { kind: 'gpr', index: target, value: Number(v) } : { kind: target, value: Number(v) })} />
    </div>
  )
}

function Registers() {
  const { machine, observation } = useSession(selected)
  const before = useSession(previous).machine
  const pending = pendingWriters(machine)
  const row = (name: string, target: Target) =>
    <RegisterRow key={name} name={name} target={target} machine={machine} before={before} observation={observation} pending={typeof target === 'number' ? pending.get(target) : undefined} />
  return <>{row('PC', 'pc')}{row('SP', 'sp')}{Array.from({ length: 32 }, (_, i) => row(`R${i}`, i))}{row('RHI', 'hi')}{row('RLO', 'lo')}</>
}

const ROWS = 64
const TOP = 2 ** 32 - ROWS * 4
function MemoryView() {
  const t = useMessages()
  const { machine, observation } = useSession(selected)
  const before = useSession(previous).machine
  const seed = useSession(s => s.seed.memory?.[0]?.address)
  const [base, setBase] = useState(0)
  const [asked, setAsked] = useState<number | null>(null)
  const [query, setQuery] = useState('')
  const [invalid, setInvalid] = useState(false)
  const go = (address: number) => { setBase(Math.min(TOP, Math.floor(address / 4) * 4)); setAsked(address) }
  const last = observation?.writes.flatMap(w => (w.target.kind === 'memory' ? [w.target] : []))[0]
  const covers = (address: number) => last !== undefined && address >= last.address && address < last.address + last.size
  return (
    <>
      <form className="goto" onSubmit={event => {
        event.preventDefault()
        const address = parse(query, 32, 10)
        if (address === null || address > 0xffff_ffff) return setInvalid(true)
        go(Number(address))
      }}>
        <input value={query} placeholder="0x0040 / 64" aria-label={t.goTo} aria-invalid={invalid} onChange={event => { setQuery(event.target.value); setInvalid(false) }} />
        <button>{t.go}</button>
        <div className="row jumps">
          <button type="button" onClick={() => go(machine.regs.pc)}>PC</button><button type="button" onClick={() => go(machine.regs.sp)}>SP</button>
          {last && <button type="button" onClick={() => go(last.address)}>{t.lastWrite}</button>}
          {seed !== undefined && <button type="button" onClick={() => go(seed)}>{t.exampleData}</button>}
          <button type="button" className="square" aria-label={t.previousPage} title={t.previousPage} disabled={base === 0} onClick={() => setBase(Math.max(0, base - ROWS * 4))}>↑</button>
          <button type="button" className="square" aria-label={t.nextPage} title={t.nextPage} disabled={base === TOP} onClick={() => setBase(Math.min(TOP, base + ROWS * 4))}>↓</button>
        </div>
      </form>
      {Array.from({ length: ROWS }, (_, i) => base + i * 4).map(address => (
        <div key={address} className="reg memory" data-address={address}>
          <b className="addr" title={disassemble(machine.memory.read32(address)) ?? undefined}>{hex(address).slice(2)}</b>
          <span className="marks">{address === machine.regs.pc && <i title="PC">▶</i>}{address === (machine.regs.sp & ~3) >>> 0 && <i title="SP">◆</i>}</span>
          <span className="bytes">
            {[0, 1, 2, 3].map(i => {
              const at = address + i, value = machine.memory.read8(at)
              const classes = [covers(at) || value !== before.memory.read8(at) ? 'diff' : '', at === asked ? 'asked' : ''].join(' ')
              return <span key={i} className={classes}><ValueField name={hex(at)} value={value} width={8} edit={v => ({ kind: 'memory', address: at, bytes: [Number(v)] })} /></span>
            })}
          </span>
        </div>
      ))}
    </>
  )
}

function Internal() {
  const t = useMessages()
  const { machine, observation } = useSession(selected)
  const before = useSession(previous).machine
  const element = useSession(s => s.element)
  const [active, setActive] = useState(true)
  const visible = ELEMENTS.filter(({ id }) => !active || observation?.used.has(id as never) || machine.held.has(id as never))
  return (
    <>
      <label className="filter"><input type="checkbox" checked={active} onChange={event => setActive(event.target.checked)} />{t.onlyActive}</label>
      {visible.length === 0 && <p className="blank">{t.noActive}</p>}
      {STAGES.map(stage => {
        const members = visible.filter(e => e.stage === stage)
        return members.length > 0 && (
          <section key={stage}>
            <h3 style={stageStyle(stage)}><b>{stage}</b> {t.stages[stage]}</h3>
            {members.map(({ id, name, width }) => {
              const value = elementValue(machine, id)
              const held = isSignal(id) && machine.held.has(id)
              return (
                <div key={id} className={`reg ${value !== elementValue(before, id) ? 'diff' : ''} ${element === id ? 'hot' : ''}`} data-element={id}>
                  <button className="link" aria-pressed={element === id} title={name} onClick={() => commands().select({ element: id, stage })}>{name}</button>
                  {held && <span className="heldTag">{t.held}</span>}
                  <ValueField name={name} value={value} width={width} edit={v => elementEdit(id, v)} />
                </div>
              )
            })}
          </section>
        )
      })}
    </>
  )
}

const FLAGS = ['C', 'V', 'Z', 'N'] as const
function Flags() {
  const t = useMessages()
  const status = useSession(s => selected(s).machine.regs.status)
  return (
    <div id="flags"><b className="eyebrow">{t.flags}</b>
      {FLAGS.map((name, i) => {
        const bit = 8 >> i, set = (status & bit) !== 0
        return <button key={name} className={set ? 'set' : ''} aria-pressed={set} aria-label={t.flagNames[i]} title={`${t.flagNames[i]} · ${t.edit(name)}`}
          onClick={() => { commands().pause(); commands().edit({ kind: 'status', value: status ^ bit }) }}>{name} {set ? 1 : 0}</button>
      })}
    </div>
  )
}

export function Inspector() {
  const t = useMessages()
  const tab = useSession(s => s.tab)
  const radix = useSession(s => s.radix)
  const tabs: readonly Tab[] = ['registers', 'memory', 'internal']
  return (
    <section className="panel inspector" aria-label={t.registers}>
      <div id="tabs">{tabs.map(id => <button key={id} aria-pressed={tab === id} onClick={() => commands().select({ tab: id })}>{t[id]}</button>)}</div>
      <div id="radix"><span className="dim small">{t.display}</span>
        <Switch<Radix> label={t.display} value={radix} options={[[16, t.hex], [10, t.dec], [2, t.bin]]} onChange={value => commands().select({ radix: value })} />
      </div>
      <div id="details">{tab === 'registers' ? <Registers /> : tab === 'memory' ? <MemoryView /> : <Internal />}</div>
      <Flags />
    </section>
  )
}
