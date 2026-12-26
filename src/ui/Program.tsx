import { useEffect, useMemo, useRef } from 'react'
import { decode, disassemble, formatOf, STAGES } from '../core'
import { useMessages } from '../i18n'
import { EXAMPLES, type ExampleId } from '../session/examples'
import { isStale, selected } from '../session/store'
import { Editor } from './Editor'
import { hex } from './format'
import { Icon } from './Icon'
import { commands, download, openFile, useSession } from './session'
import { stageStyle } from './stage'
import { Switch } from './Switch'

const FIELDS = { A: [6, 5, 5, 5, 5, 6], B: [6, 5, 5, 16], C: [6, 26] } as const

function Instruction({ source }: { source: string }) {
  const [mnemonic, operands = ''] = source.split(' ')
  return <span><b>{mnemonic}</b> {operands.split(/(#-?\d+)/).map((part, i) => (part.startsWith('#') ? <span key={i} className="imm">{part}</span> : part))}</span>
}

function Listing({ address }: { address: number | null }) {
  const t = useMessages()
  const words = useSession(s => s.image.words)
  const machine = useSession(s => selected(s).machine)
  const stage = useSession(s => s.stage)
  const sorted = useMemo(() => [...words].sort((a, b) => a.address - b.address), [words])
  const list = useRef<HTMLDivElement>(null)
  useEffect(() => { list.current?.querySelector('.selected')?.scrollIntoView({ block: 'nearest' }) }, [address])

  const current = address === null ? undefined : sorted.find(w => w.address === address)
  const word = address === null ? 0 : machine.memory.read32(address)
  const bits = word.toString(2).padStart(32, '0')
  const format = formatOf(word)
  let offset = 0
  return (
    <>
      <div id="listing" ref={list}>
        {sorted.map(({ address: at, word: assembled }) => {
          const now = machine.memory.read32(at)
          const holding = machine.mode === 'single' ? (machine.occupants.EX?.address === at ? [stage] : []) : STAGES.filter(id => machine.occupants[id]?.address === at)
          return (
            <button key={at} className={`inst ${at === address ? 'selected' : ''}`} aria-pressed={at === address}
              onClick={() => { commands().pause(); commands().select(holding.length ? { stage: holding.at(-1)!, address: at, element: null } : { address: at, element: null }) }}>
              <span className="addr">{hex(at).slice(2)}</span>
              <Instruction source={disassemble(now) ?? hex(now, 8)} />
              <span className="tags">
                {now !== assembled && <span className="modified" title={t.modified}>✎</span>}
                {machine.regs.pc === at && <span className="pc" title="PC">PC</span>}
                {holding.map(id => <span key={id} className="tag" style={stageStyle(id)}>{machine.mode === 'single' ? '1–5' : id}</span>)}
              </span>
            </button>
          )
        })}
      </div>
      <div id="word">
        {address === null ? <span>{t.noInstruction}</span> : <>
          <div className="row"><strong>{hex(word, 8)}</strong><span>{hex(address)} · {decode(word) ? `${t.format} ${format}` : '—'}</span></div>
          <div className="bits">{FIELDS[format].map((width, i) => <i key={i}>{bits.slice(offset, offset += width)}</i>)}</div>
          {current && current.word !== word && <div className="changed">{t.modified} · {t.loaded}: {hex(current.word, 8)}</div>}
        </>}
      </div>
    </>
  )
}

export function Program() {
  const t = useMessages()
  const example = useSession(s => s.example)
  const file = useSession(s => s.file)
  const view = useSession(s => s.view)
  const stale = useSession(isStale)
  const diagnostics = useSession(s => s.diagnostics)
  const words = useSession(s => s.image.words)
  const machine = useSession(s => selected(s).machine)
  const stage = useSession(s => s.stage)
  const chosen = useSession(s => s.address)
  const picker = useRef<HTMLInputElement>(null)

  const followed = machine.occupants[stage]?.address ?? machine.regs.pc
  const address = chosen ?? (words.some(w => w.address === followed) ? followed : null)
  const line = stale ? null : words.find(w => w.address === address)?.line ?? null
  const first = Math.min(...words.map(w => w.address))
  const offerStart = machine.cycle === 0 && words.length > 0 && !words.some(w => w.address === machine.regs.pc)

  return (
    <section className="panel source" aria-label={t.program}>
      <div className="bar"><h2><Icon name="file" />{t.program}</h2>
        <Switch label={t.program} value={view} options={[['code', t.code], ['source', t.source]]} onChange={value => commands().select({ view: value })} />
      </div>
      <div className="picker">
        <select id="program" aria-label={t.example} value={example ?? ''} onChange={event => commands().loadExample(event.target.value as ExampleId)}>
          {!example && <option value="">{file}</option>}
          <optgroup label={t.examples}>{EXAMPLES.slice(0, -1).map(e => <option key={e.id} value={e.id}>{t.exampleNames[e.id]}</option>)}</optgroup>
          <optgroup label={t.demonstrations}><option value="dependency">{t.exampleNames.dependency}</option></optgroup>
        </select>
        <button className="square" aria-label={t.open} title={t.open} onClick={() => picker.current!.click()}><Icon name="open" /></button>
        <button className="square" aria-label={t.download} title={t.download} onClick={download}><Icon name="download" /></button>
        <input ref={picker} type="file" accept=".asm,.txt,text/plain" hidden aria-label={t.open} onChange={event => {
          const chosenFile = event.target.files?.[0]
          event.target.value = ''
          if (chosenFile) void openFile(chosenFile)
        }} />
      </div>
      {stale && (
        <div className="stale">
          <span>{t.needsAssembly}</span>
          <div className="row">
            <button className="primary" onClick={() => commands().assembleDraft()}>{t.assemble}</button>
            <button onClick={() => commands().revert()}>{t.revert}</button>
          </div>
        </div>
      )}
      {offerStart && <div className="stale"><button onClick={() => commands().edit({ kind: 'pc', value: first })}>{t.startAtFirst(first)}</button></div>}
      {view === 'code' && <Listing address={address} />}
      <Editor line={line} visible={view === 'source'} />
      {view === 'source' && diagnostics.length > 0 && (
        <ul id="problems" aria-label={t.problems(diagnostics.length)}>
          {diagnostics.map((d, i) => <li key={i}><b>{t.line} {d.line}, {t.column} {d.column}</b> {t.diagnostics[d.code](d.params)}</li>)}
        </ul>
      )}
    </section>
  )
}
