# Sim_IVY Reloaded · Technical specification

[Project index](README.md) · [Functional specification](functional-specification.md) · [IVY-1 reference and test data](ivy-1-reference.md)

**Target.** A small, static, client-side application for a single IVY-1 machine. Source code is TypeScript. Java is confined to optional development probes. The application assembles and executes arbitrary valid IVY programs locally. The [HTML design](mockup.html) is a separate trace viewer.

[Architecture and responsibilities](#1-architecture-and-responsibilities) · [State and API contracts](#2-state-and-api-contracts) · [Assembler and instruction encoding](#3-assembler-and-instruction-encoding) · [Integer model and memory](#4-integer-model-and-memory) · [Clock and control](#5-clock-and-control) · [History, playback and edits](#6-history-playback-and-edits) · [UI, accessibility and performance](#7-ui-accessibility-and-performance) · [Local persistence and delivery](#8-local-persistence-and-delivery) · [Verification and implementation order](#9-verification-and-implementation-order)

## 1. Architecture and responsibilities

| Choice | Responsibility | Boundary |
|---|---|---|
| Vite and TypeScript in strict mode | Development, type checking and static production bundle | No runtime application server |
| React | Workspace, inspector, controls and history | Render state and dispatch user intent |
| Inline SVG | Hand-authored IVY-1 schematic and wire selection | Geometry and colors live in the view |
| CodeMirror 6 | Source editing, line markers, syntax and diagnostics | Use the engine’s lexer and source map |
| Zustand | One browser workspace, history position, preferences and commands | One authoritative machine state |
| IndexedDB | Resumable workspace per origin | Best effort with in-memory fallback |
| Vitest | ISA, clock, assembler, history and persistence tests | Most tests run under Node without a browser |
| Playwright | Small end-to-end browser suite | Test production build, keyboard and layout |

Use a single npm project and lockfile. Pin a supported Node version in the repository when implementation starts. Build the first version without a worker, network API, router, external font service or additional component library. At the proposed maximum of ten visible cycles per second the main thread should be adequate. Measure before introducing concurrency.

### Proposed repository layout

```text
original/                         preserved report, JAR and programs
docs/                             design, specifications and reference vectors
src/
  core/
    bits.ts                       width conversion, masks and flags
    isa.ts                        descriptor table and operand definitions
    codec.ts                      encode, decode and canonical text
    assembler.ts                  lexer, diagnostics, image and source map
    memory.ts                     sparse pages and byte transactions
    machine.ts                    initialization, edits and public tick()
    stages.ts                     IF, ID, EX, MEM, WB computations
    control.ts                    mode sequencing, hazards, holds, redirects
    trace.ts                      events, latch and signal observations
  session/
    history.ts                    retained boundaries and intervention policy
    controller.ts                 commands and playback timer
    store.ts                      Zustand subscriptions and selectors
    storage.ts                    versioned IndexedDB records
    examples.ts                   decoded source and input seeds
  i18n/
    es.ts, en.ts                  typed message catalogues with identical keys
    index.ts                      language selection and formatting
  ui/
    Workspace.tsx                 responsive shell and shortcuts
    Transport.tsx
    Program.tsx
    Datapath.tsx
    schematic/                    component geometry and signal bindings
    Inspector.tsx
    Timeline.tsx
    theme.css
  main.tsx
tests/
  fixtures/                       generated expected states and case metadata
  core/                           unit, differential and regression tests
  browser/                        acceptance journeys
scripts/                          development-only fixture import
```

Keep the dependency direction `ui → session → core`. Core imports standard language primitives and local modules only. It must run under Node with no DOM, React, timer, file system or storage. UI components never call stage functions or edit arrays in place. The same engine drives Run, Step and all execution tests.

## 2. State and API contracts

Use one state per **completed clock boundary**. Cycle 0 is the loaded image before any clock. The following declarations specify the public shape. Internal stage payloads should be narrower than the common envelope.

```ts
type Word = number                   // integer in [0, 0xffff_ffff]
type Width = 8 | 16 | 32
type Mode = "single" | "multi" | "unchecked" | "checked"
type Stage = "IF" | "ID" | "EX" | "MEM" | "WB"
type Gate = "advance" | "hold" | "clear" | "idle"

interface Token {
  readonly id: number               // monotonic accepted-fetch sequence
  readonly address: Word
  readonly word: Word
  readonly nextPC: Word
}
interface Registers {
  readonly gpr: Uint32Array         // length 32, no shared writable views
  readonly pc: Word
  readonly sp: Word
  readonly status: number           // lower four bits, C V Z N
  readonly hi: Word
  readonly lo: Word
}
interface StageSample {
  readonly token: Token | null
  readonly gate: Gate
  readonly discarded?: Token
}
interface SignalSample {
  readonly id: string
  readonly width: number
  readonly value: Word
  readonly selected: boolean
  readonly writeEnabled: boolean
}
interface Machine {
  readonly cycle: number
  readonly mode: Mode
  readonly regs: Registers
  readonly memory: MemoryImage
  readonly latches: Latches         // ST1 through ST4
  readonly control: ControlState
  readonly held: ReadonlyMap<string, Word> // signal edits for the next tick
  readonly nextId: number
}
interface Observation {
  readonly cycle: number
  readonly stages: Readonly<Record<Stage, StageSample>>
  readonly signals: readonly SignalSample[]
  readonly writes: readonly Write[]
  readonly events: readonly EventRecord[]
  readonly retired: Token | null
}
type TickResult =
  | { ok: true, machine: Machine, observation: Observation }
  | { ok: false, issue: Fault }

declare function assemble(source: string): AssemblyResult
declare function initial(image: ProgramImage, mode: Mode, seed: Seed): Machine
declare function tick(before: Machine): TickResult
declare function intervene(before: Machine, edit: Edit): EditResult
```

- A token identifies an instruction **instance**. Repeated visits to the same address get new IDs. Hold preserves the token ID. A lost speculative fetch never creates a retired instruction. A fetched NOP is a valid token. An empty slot is null.
- `Latches` represents values carried into the next cycle. `Observation.stages` describes the work and occupancy just presented to the user. WB is a sample, not a fifth interstage latch. In single-cycle mode all five samples can reference the same ID.
- `ControlState` includes multicycle phase, held inputs, pending branch owner and target, fetch inhibition, overwrite recovery and any condition bits sampled for an unresolved instruction. No module-level mutable CPU variables.
- `Edit` targets a register, status, memory bytes, a latch field or a signal, using the identifiers in the [datapath catalogue](datapath-catalog.json). Stage functions publish every signal through one function that applies `held` first, so a held value reaches all its consumers. `tick` returns a machine with `held` empty.
- `Write` is a discriminated record for a register or a memory range with position, width, before and after values, issuing token and stage. Record same-value writes. `EventRecord` covers dependency, hold, bubble, flush, redirect, self-overwrite and intervention. Store facts such as token IDs, addresses, resource and cause. Format readable messages in the UI from the message catalogues. The core returns codes and values, never display text, including for assembler diagnostics and faults.
- `Fault` includes cycle attempted, stage, responsible instruction address, failing address or raw word, and reason. Faults return no partial next state. No alerts, exceptions or browser callbacks inside valid machine transitions.
- Treat typed arrays as immutable once published. Readonly TypeScript properties alone do not prevent mutations to their contents. Allocate a new 32-entry register array at commit if it changes. Keep page buffers behind memory accessors.

### Interstage payloads

| Latch | Information needed downstream |
|---|---|
| ST1 · IF/ID | Token, instruction word and sequential PC |
| ST2 · ID/EX | Token, decoded operation, operand values, immediate, shift count, data and ALU widths, destination, SP, flags, condition decision and controls for stages 3–5 |
| ST3 · EX/MEM | Token, ALU and wide results, candidate status, branch target, stack calculation, store data, transfer width, destination and remaining controls |
| ST4 · MEM/WB | Token, selected load bytes or raw data, ALU/pass-through value, auxiliary results, next SP, redirect address, write selects, destination and candidate flags |

Every latch has an explicit valid bit or a nullable token. A cleared latch’s controls cannot write. Preserve raw sampled values separately if the old display exposes inactive data. Bind observations to stable legacy names such as `ST3ALUResul`. A stale bus value is not a stage occupant.

## 3. Assembler and instruction encoding

The [instruction catalog](ivy-1-reference.md#3-encoding-catalog) and [89 example words](isa-vectors.csv) are the implementation reference. Make **one descriptor per encoded form**. Include mnemonic, suffix, format, opcode, extension, ordered operands, field mapping, immediate interpretation, architectural reads and writes, detector metadata, width and operation. Build both a text lookup and an opcode/extension lookup from that table. Assert uniqueness at initialization in tests.

1. Read local file bytes with `File.arrayBuffer()`. Try strict UTF-8 including a possible BOM. On decoding failure use the Macintosh Roman encoding via `TextDecoder("macintosh")` or a tested local table. The original comments contain non-UTF-8 characters. Normalize internal newlines to LF and remember the input line ending for export. Emit UTF-8 on download.
2. Split by line, preserve original offsets, identify full-line comments and blank lines first. Tokenize punctuation, signed decimal literals, mnemonics, directives and registers. Track line and column as one-based values and UTF-16 offsets for the editor. Parse integers exactly before coercing width. Reject malformed or overflowing values.
3. Start the emission cursor at byte 0. `MEM n` sets an aligned cursor and emits nothing. Build a sparse list of words and a pair of line-to-address and address-to-line maps. Keep the emission cursor as a checked number. The word at `FFFFFFFC` is valid but a subsequent implicit word is past the end. Reject overlapping writes with both line numbers.
4. Match the descriptor against arity, operand order, width and ranges. Pack unused fields as zero. Produce diagnostics for every independent bad line. During recovery reserve a tentative word for malformed instruction lines to keep later addresses understandable. Never install a partly valid image.
5. Produce `ProgramImage` with immutable source, ordered address/word pairs, normalized listing and source maps. Overlay nonoverlapping seeds into a fresh memory image. Reject conflicts before replacing the workspace. A local file gets no implicit data seeds. Keep a separate draft string and revision number.
6. Decode instructions from **current memory at fetch**. Retain the fetched word until the token is discarded or retires. The source map is for navigation. A store can replace executable bytes. Disassemble modified words on demand and mark divergence from the loaded listing.

Bit packing in TypeScript uses unsigned final normalization. These helpers assume already validated fields.

```ts
const A = (op: number, a: number, b: number, d: number, k: number, ext: number) =>
  ((op << 26) | (a << 21) | (b << 16) | (d << 11) | (k << 6) | ext) >>> 0
const B = (op: number, base: number, data: number, imm: number) =>
  ((op << 26) | (base << 21) | (data << 16) | (imm & 0xffff)) >>> 0
const C = (op: number, disp: number) =>
  ((op << 26) | (disp & 0x03ff_ffff)) >>> 0
const signExtend = (field: number, bits: number) =>
  (field << (32 - bits)) >> (32 - bits)
```

For the initial bundle, convert the five supplied example files at build time or via a checked-in generation script. Preserve their source bytes under `original/`. Test that normalized text equals each captured `src`. Ship only decoded examples, the UI and engine. Never include the report, reference JAR or recording library in the production assets.

## 4. Integer model and memory

Use unsigned JS numbers for stored bit patterns. Use explicit signed conversion only at interpretation boundaries. A 32-bit add or subtract fits exactly in a JS number before masking. For products and signed division use local BigInt intermediates. Convert back to numbers after width reduction. Use `BigInt.asUintN` and `BigInt.asIntN`. A mask built with `1 << 32` is incorrect because JS masks shift counts.

```ts
const mask = (w: Width) => w === 32 ? 0xffff_ffff : 2 ** w - 1
const low = (x: number, w: Width) => (x & mask(w)) >>> 0
const merge = (old: Word, x: number, w: Width) =>
  ((old & ~mask(w)) | low(x, w)) >>> 0
```

For addition at width w take a and b modulo 2ʷ. C is true if the full sum reaches 2ʷ. V is true if the operand signs match and the result sign differs. On subtraction C is a < b. V requires different operand signs and a result sign different from a. Check Z and N against the active result field before merging into the destination. For multiply, check the double-width product. For signed division use truncation toward zero, handle zero before invoking division and mask quotient and remainder separately. For rotates reduce the count modulo width. For logical shifts a count at least the width yields zero. See the [measured arithmetic cases](ivy-1-reference.md#4-arithmetic-and-status).

### Sparse memory

- Use `Map<number, Uint8Array>` with 4 KiB pages. Page index = `address >>> 12`, offset = `address & 4095`. Missing pages read zero without allocating. Address `0xFFFFFFFC` must not allocate the preceding 4 GiB.
- Implement `read8`, `read16`, `read32` and staged writes. Validate alignment, width and address range before any write. Use `DataView` with explicit big-endian reads and writes. Memory pages are shared by instruction and data paths. Do not model independent cache contents or latency.
- A transaction starts from the previous page map. Copy the map lazily on the first write, then clone each touched page at most once. Capture old bytes before applying a store. Commit the new map only if the entire tick succeeds. Fetch and the data port may operate in one cycle. The stage ordering below defines their visibility.
- Render a bounded window around a word index. Avoid a 2³⁰-row DOM or scroll element billions of pixels high. Use a page-local scroller with rebasing near the edges, an exact address box, and buttons for PC, SP and writes. A word address is `index * 4`, normalized as unsigned.

## 5. Clock and control

### Shared stage functions

| Stage | Responsibility | Side effects to stage |
|---|---|---|
| IF | Use the old fetch PC, verify alignment, read the word, compute sequential PC | Accepted token and ST1 |
| ID | Decode word, sample operands, SP and flags, generate all remaining control choices | ST2, potential hold or taken decision |
| EX | Select ALU inputs and width, calculate results, address, condition flags and jump target | ST3 and raw signal observations |
| MEM | Apply useful memory transfers, stack operations, and capture wide arithmetic halves | Byte changes, RHI/RLO activity and ST4 |
| WB | Select the register result and effective write width, flags, SP and redirect PC | Architectural writes and retired token |

Calculate a candidate cycle against frozen input latches and a local transaction. Control chooses which candidates commit. Build new latches separately. Never let a new ST2 feed EX during the same pipeline tick. A single-cycle instruction explicitly chains stage outputs within one tick.

### Scheduling by mode

- **Single.** Thread one token through IF → ID → EX → MEM → WB in order. Record all five samples, then increment the cycle once. Apply branch selection in place of the ordinary PC + 4.
- **Multi.** Execute only `control.phase`. Advance that phase modulo five. Preserve PC through the first four stages. WB updates PC and returns to fetch. One instruction retires every fifth tick absent a fault.
- **Unchecked and checked.** Evaluate older work first, as the original did, using separate next latches. Freeze the fetch PC at the start. WB writes are visible to permitted ID reads that cycle. MEM writes can be seen by IF. Visibility is separate from the checked dependency gate. A protected consumer still waits through the producer’s WB tick.

### Protected pipeline transition

```text
capture the old PC and all old latch contents
derive the five candidate occupants from the old boundary
compute detector decisions using those occupants
perform allowed WB and MEM work in a private transaction
evaluate EX using only the captured ST2 values
resolve invalidation, taken-branch and dependency gates
evaluate accepted ID and IF with the permitted read views
select the next PC and build the four next latches
validate all effects, commit once, publish one observation
```

**Data hazards.** Compare the candidate ID consumer in old ST1 with each older producer entering EX, MEM and WB. Match nonempty destination to either reported read register. Also check a status reader against older status writers and simultaneous stack use. Derive reads and writes from the operands the instruction really uses, not from the 1.2 metadata, which misses one read and invents others. During a hold retain PC and ST1, report the held IF token and empty ID with a stall event, inject an invalid ST2 and advance older instructions. Recheck next tick. Do not forward values. For the dependent-add program expect holds on cycles 3, 4 and 5, followed by successful ID on cycle 6.

**Taken branches.** Evaluate conditions only after dependencies clear. When the branch advances from ID into EX, suppress younger effects and clear IF and ID. The original may advance PC once on this flush tick. In the measured factorial case it advances from 32 to 36. Hold fetch while the branch crosses MEM, redirect at WB and resume target fetch on the next tick. An untaken conditional call has no stack effect. Return addresses come from the token’s own sequential PC. In unchecked mode leave younger instructions in flight and use the pre-WB PC for the same cycle’s fetch.

**Stores to code.** At MEM track the written byte range and compare it with younger instruction words. Implement protected recovery with an explicit pending restart. In the measured word cases the recovery becomes visible on the store’s WB cycle. Retain older work and kill the affected instruction and younger work. See the [three exact cases](ivy-1-reference.md#overwriting-instructions-in-flight), all of which restart at the overwritten instruction. Never implement this behavior by testing the example filename.

**Ordering.** A discarded token cannot write or raise a speculative fault. Honor the oldest effective redirect or overwrite first. Then apply a taken flush before a younger stall, then ordinary progression. Multiple events may coexist. For instance, a discarded dependency can still appear in the Java message. Preserve evidence in events without letting the discarded operation block an older redirect. On a real alignment or invalid-instruction fault, stop before committing the candidate boundary. Surface the precise stage and permit inspection, correction and retry.

### Cross-check before drawing

Write one differential test around the [factorial branch](ivy-1-reference.md#factorial-branch-checked-mode) before connecting animation. Verify PC, stage addresses, R2/R3, two ALU latches and the cleared slots for cycles 21–25. The pipeline can return the right factorial with incorrect intermediate timing.

## 6. History, playback and edits

Represent a boundary as `{machine, observation, intervention?, stopArmed}`. Maintain a reset baseline independently. A bounded deque stores retained boundaries and a cursor. Append only at the newest boundary. Back and seek select an existing boundary in constant time. Forward after rewind uses the existing next state until the cursor reaches the newest entry. No inverse arithmetic.

- Aim for 512 previous cycles. Keep 50 previous cycles for ordinary examples even on small displays. If needed, evict the oldest entries based on retained changed pages as well as count. Never evict the current state or reset baseline. Report the first available cycle.
- A confirmed edit at cycle n creates a replacement boundary n, preserving earlier entries and removing later ones. Keep a separate intervention write record. Do not renumber cycle n or rerun that tick. PC changes flush tokens, reset phase and pending control, and start a fresh fetch at the new PC. Other changes preserve latched operands unless the edit targets a latch. Signal edits are stored in `held` and consumed by the next tick. At zero also replace the reset baseline.
- Choose one playback controller outside React rendering. Schedule the next timeout after a completed tick. Each pause, reset, seek, load and mode change increments a generation counter and cancels outstanding timers. Ignore callbacks with an old generation. When a tab is hidden, pause. Never run catch-up cycles on return.
- When the armed terminal address of a built-in example **retires** as `JUMP #-1`, pause automatic execution and disarm that stop. Do not special-case the instruction inside the CPU. Arm again on Reset. User files have no terminal stop. The three-instruction demonstration may pause at the last MOVEI retirement.
- Source changes are separate from CPU state. Lint against the current draft. Reject late diagnostics from earlier revisions. A failed assembly replaces only diagnostics. A successful assembly installs a new baseline, source map and trace atomically.

## 7. UI, accessibility and performance

Use one Zustand store with commands for load, assemble, step, back, seek, play, pause, edit, reset, select, change mode and save. Derive the visible boundary by cursor. Avoid separate register copies per inspector or timer state in each button. Mount CodeMirror once. Apply line and stage markers through editor transactions, avoiding document replacement on clock ticks.

### Datapath rendering

1. Author a stable SVG viewBox with five left-to-right columns, four stage latches and orthogonal routes. Keep reusable shapes for registers, memory blocks, ALU, multiplexers, split points and arrowheads. Draw the writeback path below the data path and control wires above. Preserve meaningful placements from report chapter 6.
2. Define a typed table linking shape ID to stage, signal ID, original label, width, help text and ports. Start from the [datapath catalogue](datapath-catalog.json), which holds all 48 registers and 116 signals of the original with their widths, stages and coordinates. Distinguish a physically present value, selected route and effective write enable. A value of zero can be active. A nonzero value can be irrelevant.
3. Derive all labels and highlights from the same observation. Never recompute sampled operands from current GPR values. Expose useful reads versus incidental bus values. Keep inactive paths dim. Represent holds and flushes with text and shapes as well as color.
4. Use a single transform for pan and zoom. Overview and Detail are separate drawings. Detail opens at a readable size, even if part of it falls outside the panel, and moves to show an element selected in the inspector. Preserve the point beneath the zoom cursor. Clamp to usable bounds. Fit resets the transform. Provide keyboard equivalents and a way to leave expanded view.
5. Animate selected routes only while running. Cancel transitions on seek and mode changes. The engine never waits for a CSS transition. Observe reduced motion. Provide focusable, named controls and an accessible list for each signal.

### Visual language from the mockup

| Element | Implementation guidance |
|---|---|
| Shell | Light grey `#E9EEF0`, white inspection panels, fine `#CBD4DA` separators, compact 12–14 px text |
| Processor | Navy `#101F2D` schematic, subtle 16 px dot grid and contrasting labels |
| Stage colors | IF `#65CAFF`, ID `#B7A3FF`, EX `#50E0BA`, MEM `#FFC36A`, WB `#FF95AC`. Use darker text on light tinted history cells. |
| Numeric data | System monospaced fonts, tabular figures, explicit widths and units |
| Layout | Desktop three columns, center flexible, full-width timeline. Below roughly 1080 px move the processor above the side panels. Below 720 px stack panels. |

Keep only visible timeline columns and memory rows mounted. Use selector subscriptions to avoid refreshing the source editor on every tick. An initial performance check is 10 Hz for a minute with a held or looping program, bounded history, responsive Pause and no growing timer count. Profile before optimizing.

## 8. Local persistence and delivery

Use IndexedDB database `sim-ivy-reloaded`, version 1, object store `workspace`, key `current`. Keep a single record so partial writes cannot mix generations. Use structured-clone-compatible values, typed arrays and page tuples. Do not serialize functions, React components or timers.

| Field group | Saved data |
|---|---|
| Identity | Schema version, engine compatibility version, revision and last saved time |
| Program | Display name, optional built-in ID, current draft, last assembled text, newline preference, seed and optional example stop address |
| Reset | Initial registers, PC, seed overrides and allocated baseline pages |
| Current | Cycle, mode, GPRs, flags, auxiliary registers, pages, all four latches, held signals, token counter, control state, last observation and stop state |
| Preferences | Language, radix, source/listing choice, inspector tab, selected component, speed and control visibility |

Debounce draft saves and flush on successful assembly, pause, completed intervention and reset. Serialize saves through one queue. In a read-write transaction compare the stored revision with the last acknowledged revision and stop on conflicts. Set the saved indicator only on transaction completion. A page may close before a final write completes. Retain the last committed boundary.

Restore paused. Validate schema, mode, array lengths, widths, page sizes, token references and control phase before installation. Reassemble the last good source for its map, then restore the separately saved machine image including modified code and seeds. If incompatible, offer draft recovery and reassembly. On blocked storage or quota exhaustion, preserve the current in-memory session and source export. Do not erase the only valid record automatically.

Bundle static resources locally through Vite. Choose a relative base for subdirectory hosting. Serve the built assets using static HTTP(S). Avoid runtime fetches for program files by bundling the decoded sources. Opening the self-contained **mockup** via `file://` works separately. Full offline relaunch of the installed app can be added later with an explicit cache version if desired. No credentials, analytics, external document connections or server-side program execution.

## 9. Verification and implementation order

### Test strategy

- **Encoding.** Read the CSV with quoted-field support. For each of 89 rows check exact hex, canonical decode, re-encode and detector metadata, applying the metadata [corrections](ivy-1-reference.md#8-corrected-defects). Generate boundary cases for all register indices, widths, immediates and displacements. Check unknown words and ignored fields separately.
- **Data path.** Turn the [arithmetic probes](ivy-1-reference.md#selected-single-cycle-probes) into parameterized tests. Cover partial destination preservation, C versus V, signed remainders, divide by zero, wide products, stack alignment, writable R0, PC wrap and big-endian stores at the highest legal address.
- **Cycle parity.** Extract the embedded JSON as described in the [reference](ivy-1-reference.md#reusing-the-evidence). For all 24 runs initialize from source and declared seeds. Compare cycle zero and each subsequent frame up to the recorded endpoint. Check PC, registers, flags, stage address and identity, memory window, selected latch values and normalized event causes. Compare raw inactive buses separately from functional changes. Report the first divergent cycle, field, previous boundary, expected and actual values. The only allowed differences are the [corrected defects](ivy-1-reference.md#8-corrected-defects), which affect two unchecked recordings. Express them as named exceptions tied to a cycle and field. Never use fixture values as inputs after initialization.
- **Reversibility.** Run each example, rewind across a store, hold and branch, then replay. Compare every visible and pending field. Verify that tick leaves old page and register buffers unchanged. Test eviction, edited history truncation and the independent reset baseline.
- **Session.** Fake timers for pause races, changing speed, hidden tabs and stale callbacks. Test last-good assembly retention, draft recovery, save conflicts, failed writes, schema rejection and restoring a mid-stall state.
- **Browser.** Automate [A01–A13](functional-specification.md#7-acceptance-walkthroughs) against the production build. Exercise a laptop viewport, a narrow viewport and keyboard navigation. Confirm zero external asset requests and no writes to original files.

### Small implementation milestones

| Order | Working result | Exit test |
|---|---|---|
| 1 | Vite shell, pure word helpers, memory, descriptor table, assembler and disassembler | Original five sources load with readable comments. All encoding vectors round-trip. |
| 2 | Shared stage operations, single and multicycle sequencing, minimal code and register views | Ten sequential runs reach the documented results and cycle counts. |
| 3 | Both pipelines, history and trace comparison | All recordings compared, including incorrect unchecked results and the named exceptions. Record and resolve unexpected mismatches. |
| 4 | SVG, inspector, editor and timeline connected to the real machine | Factorial cycles 21–25, dependency stall, branch and store rewind can each be explained directly from the UI. |
| 5 | Local save, import and download, responsive layouts, keyboard and error paths | Acceptance walkthroughs pass. Static build works without Java or an API. |

The first useful personal milestone is smaller than the full sequence. Implement the six mnemonic families in factorial (MOVEI, MOVE, JZ, MULU, SUBI and JUMP) plus NOP, then run its first 25 single-cycle instructions from text. Reuse those same stage functions for the remaining catalog. Avoid a separate shortcut interpreter.

### Suggested repository scripts once scaffolded

```sh
npm ci
npm run dev
npm run typecheck
npm test
npm run build
npm run test:browser
```

Map these to Vite, `tsc --noEmit`, `vitest run`, the production build and Playwright with a local preview server. These are future implementation contracts. This documentation package does not create an npm application.
