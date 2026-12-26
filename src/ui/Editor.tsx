import { useEffect, useRef } from 'react'
import { basicSetup } from 'codemirror'
import { HighlightStyle, StreamLanguage, syntaxHighlighting } from '@codemirror/language'
import { setDiagnostics } from '@codemirror/lint'
import { Compartment, Prec, StateEffect, StateField } from '@codemirror/state'
import { Decoration, EditorView, keymap, type DecorationSet } from '@codemirror/view'
import { tags } from '@lezer/highlight'
import { useMessages } from '../i18n'
import { commands, session, useSession } from './session'

const language = StreamLanguage.define<{ operands: boolean }>({
  startState: () => ({ operands: false }),
  token(stream, state) {
    if (stream.sol()) state.operands = false
    if (stream.eatSpace()) return null
    if (!state.operands) {
      if (stream.peek() === '#') { stream.skipToEnd(); return 'comment' }
      state.operands = true
      stream.match(/^[^\s,]+/) || stream.next()
      return 'keyword'
    }
    if (stream.match(/^[rR]\d+\b/)) return 'variableName'
    if (stream.match(/^#?-?\d+\b/)) return 'number'
    stream.next()
    return null
  },
  languageData: { commentTokens: { line: '#' } },
})
const colors = HighlightStyle.define([
  { tag: tags.comment, color: '#387865', fontStyle: 'italic' }, { tag: tags.keyword, color: '#205595', fontWeight: '600' },
  { tag: tags.number, color: '#9e4c15' },
])
const mark = StateEffect.define<number | null>()
const marker = StateField.define<DecorationSet>({
  create: () => Decoration.none,
  update(value, transaction) {
    let next = value.map(transaction.changes)
    for (const effect of transaction.effects) if (effect.is(mark)) {
      const line = effect.value
      next = line === null || line > transaction.state.doc.lines ? Decoration.none
        : Decoration.set([Decoration.line({ class: 'cm-current' }).range(transaction.state.doc.line(line).from)])
    }
    return next
  },
  provide: field => EditorView.decorations.from(field),
})

/** Mounted once. Clock ticks only move the line marker. */
export function Editor({ line, visible }: { line: number | null; visible: boolean }) {
  const t = useMessages()
  const host = useRef<HTMLDivElement>(null)
  const view = useRef<EditorView | null>(null)
  const label = useRef(new Compartment())
  const draft = useSession(s => s.draft)
  const diagnostics = useSession(s => s.diagnostics)

  useEffect(() => {
    const editor = new EditorView({
      parent: host.current!, doc: session.getState().draft,
      extensions: [
        Prec.highest(keymap.of([{ key: 'Mod-Enter', run: () => { commands().assembleDraft(); return true } }])),
        basicSetup, language, syntaxHighlighting(colors), marker, label.current.of([]),
        EditorView.updateListener.of(update => { if (update.docChanged) commands().setDraft(update.state.doc.toString()) }),
      ],
    })
    view.current = editor
    return () => { editor.destroy(); view.current = null }
  }, [])
  useEffect(() => {
    const editor = view.current!
    if (editor.state.doc.toString() !== draft) editor.dispatch({ changes: { from: 0, to: editor.state.doc.length, insert: draft } })
  }, [draft])
  useEffect(() => {
    view.current!.dispatch({ effects: label.current.reconfigure(EditorView.contentAttributes.of({ 'aria-label': t.source })) })
  }, [t])
  useEffect(() => {
    const editor = view.current!
    const { doc } = editor.state
    editor.dispatch(setDiagnostics(editor.state, diagnostics.filter(d => d.line <= doc.lines).map(d => {
      const row = doc.line(d.line)
      const from = Math.min(row.from + d.column - 1, row.to)
      return { from, to: Math.max(from, Math.min(row.from + d.endColumn - 1, row.to)), severity: 'error' as const, message: t.diagnostics[d.code](d.params) }
    })))
  }, [diagnostics, draft, t])
  useEffect(() => { view.current!.dispatch({ effects: mark.of(line) }) }, [line, draft])
  useEffect(() => { if (visible) view.current!.requestMeasure() }, [visible])

  /** Moves the cursor to the first error after a failed assembly. */
  useEffect(() => {
    const editor = view.current!, first = diagnostics[0]
    if (!first || first.line > editor.state.doc.lines) return
    const row = editor.state.doc.line(first.line)
    const anchor = Math.min(row.from + first.column - 1, row.to)
    editor.dispatch({ selection: { anchor }, effects: EditorView.scrollIntoView(anchor, { y: 'center', x: 'end' }) })
  }, [diagnostics])
  return <div id="editor" ref={host} hidden={!visible} />
}
