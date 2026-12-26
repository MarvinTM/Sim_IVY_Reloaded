# Sim_IVY Reloaded · Functional specification

[Project index](README.md) · [Interactive design](mockup.html) · [Technical specification](technical-specification.md) · [IVY-1 reference](ivy-1-reference.md)

**Status** — Proposed first release. The functional requirements below describe the working application. The current mockup demonstrates selected interactions using saved traces.

[Purpose and boundaries](#1-purpose-and-boundaries) · [First use and continuity](#2-first-use-and-continuity) · [Workspace](#3-workspace) · [Program and assembler](#4-program-and-assembler) · [Looking inside IVY-1](#5-looking-inside-ivy-1) · [Local workspace](#6-local-workspace) · [Acceptance walkthroughs](#7-acceptance-walkthroughs)

## 1. Purpose and boundaries

Open the browser, recognize the machine from the original project, load one of the old programs and watch data move through IVY-1 again. A successful session might last five minutes. It should take one action to start execution and one action to undo a clock cycle.

Keep the original architecture, all four execution modes, the Spanish comments, the relationship between the schematic and the code, and the freedom to experiment with registers and memory. Offer the whole interface in Spanish and English. Retain the original spelling of identifiers such as `RHI`, `ST2Op1` and `MOVE.hw`. Include the original title, author, dates and version under **About**.

### Release boundary

| Include in the revival | Leave for a later personal project |
|---|---|
| One IVY-1 machine and one active program | Additional ISAs, new CPU designs, forwarding and caches with simulated timing |
| Original instruction set, assembler and four execution modes | Macro language, linker, compiler or source-level debugger |
| Original programs and a small dependency demonstration | Lesson authoring, assignments or student tracking |
| Processor, source, registers, memory, selected internal signals and history | An editable circuit designer |
| Local file import, source download and one resumable workspace | Accounts, collaboration, cloud services, native packages and Java object import |

A Java installation must never be needed to use the web app. The original JAR remains useful for development tests. Old `.ivy` and `.mem` serialized files are outside the first release. Preserve the originals as supplied.

## 2. First use and continuity

### F01 · Start with a working machine

- On first launch, load `factorial.asm` at address 0, assembled and paused at cycle 0. Start in **Pipeline · hazard detection**, with decimal status for the cycle counter and hexadecimal values in the inspector. Use **Execute** as the selected stage. Show the next PC and a short ready message when the stage is empty.
- The mockup opens at cycle 21 to illustrate a full pipeline. The released simulator starts before execution so the first press of **Step** always means cycle 1.
- Present all controls in one workspace. No welcome wizard, mandatory project creation or mode selection dialog.
- If a compatible saved workspace exists, restore it paused. Indicate the restored filename and cycle. An unavailable or corrupt save must leave **Open**, **Examples** and **Download source** usable.

### F02 · Open a program

Offer the five original files in an **Examples** menu. Keep the three-instruction dependency example visually separate from the original files. Each selection loads a fresh copy. The user can always retrieve the original text again. A separate **Open .asm** action reads one local file. Selecting a file never uploads it.

| Example | Input prepared on load | What to check |
|---|---|---|
| `factorial.asm` | 5 in the first immediate | 120 in R2 |
| `max_comun_divisor.asm` | 10 and 15 | 5 in R4 |
| `multiplicador.asm` | 5 and 3 | 15 in R3 |
| `dir_ip.asm` | Two words at decimal addresses 24 and 28 | `C0 A8 01 00` at 32 |
| `producto_escalar.asm` | Four pairs of halfwords beginning at decimal 64 | `00 46` at 80 |
| Dependency from the report | R1 = 7, R2 = 5, R4 = 3 | R5 = 15 with protection or 3 unchecked |

The IP and vector inputs are proposed fixture data. The original files describe their layout and do not include the input bytes. Display them in the inspector and allow changes. Exact seeds are in the [reference](ivy-1-reference.md#6-reference-runs).

A local file whose name matches an example is still a user file. Apply example seeds only when chosen from the menu. If the current source has unsaved user edits, offer **Download and continue**, **Discard edits** or **Cancel** before replacing it. Cancel leaves the machine paused and unchanged. Preserve Spanish accents, comments and line breaks through import and download. Show when a legacy encoding was detected.

### F11 · Language

Support Spanish and English from the first release, covering controls, events, diagnostics, register and signal help, and accessible names. On first launch follow the browser language, using English when it is neither. A switch in the header changes language immediately without touching the machine, and the choice is remembered. Mnemonics, register names, signal names and program comments are never translated. The Spanish register descriptions are the original texts.

## 3. Workspace

[![Proposed desktop workspace](preview.png)](mockup.html)

| Region | Purpose | Default |
|---|---|---|
| Header | Identity, original credits and help | Compact logo and IVY-1 name |
| Transport | Clock controls, cycle, state, speed and mode | Always within reach |
| Program | Original source, editable source and assembled listing | Listing with byte addresses and stage markers |
| Processor | Five-stage strip, SVG schematic, selected component and latest event | Interior overview, controls visible |
| Inspector | Register bank, memory or pipeline internals | Registers, PC and SP first, flags pinned |
| History | Cycle columns, stage rows and time slider | Follow the selected cycle |
| Status | Example input, expected destination or last actionable issue | One compact line |

A single cycle selection governs every region. Selecting a wire, switching an inspector tab or changing number base must leave the CPU untouched. Keep view preferences across resets. Never infer the executing instruction solely from the current PC.

### F03 · Time controls

| Action | Contract |
|---|---|
| **Run** | Start at the current cycle using the selected rate. At an earlier history position, replay saved states up to the latest one, then compute new cycles. |
| **Pause** | Stop after the last complete cycle. A queued timer cannot advance the paused machine. |
| **Step** | Pause, move forward exactly one cycle and highlight changes against the preceding cycle. |
| **Back** | Pause and restore exactly one prior cycle, including all memory writes, pending control state and pipeline registers. Disable at the oldest retained state. |
| **Reset** | Return to the assembled program’s initial state and its input seeds, clear execution history and stay paused. Leave the source and mode intact. |
| **Speed** | Choose 1, 2, 5 or 10 cycles per second. Apply on the next timer interval. Speed changes only the presentation rate. |
| **Mode** | Pause and start the same program and initial inputs at cycle 0 in the new mode. Warn before discarding manual mid-run changes. No partial pipeline state crosses modes. |
| **History** | Select any retained cycle by column or slider. Selecting a cell also focuses its stage. Moving through history never executes new instructions. |

**States.** Ready means cycle 0. Paused and running contain a valid machine. A stale source, failed assembly or processor fault disables forward execution until resolved. **Back** remains available after a processor fault when history exists. Show a cause beside disabled actions. Returning from a hidden browser tab always leaves execution paused.

**Loops.** Each original file ends with `JUMP #-1`. This is a real jump. For the built-in examples in the three protected or sequential modes, pause automatic execution when this final instruction first reaches writeback. Show the observed destination value, with **Continue** to leave that stop behind. Do not trigger on fetch or on a flushed jump. Reset re-arms this convenience. In unchecked mode and for user programs there is no implicit stopping address. An explicit step still executes the loop. The demo’s 72-cycle unchecked limit belongs only to the recording.

### F04 · Execution modes

| Display name | Observable behavior |
|---|---|
| Single-cycle | One instruction completes per click. All five stage views refer to that instruction in that cycle. |
| Multicycle | One instruction occupies one successive stage per click. A second instruction starts only after the fifth cycle. |
| Pipeline · hazards unchecked | Overlap instructions without dependency stalls or corrective branch flushes. Keep a visible warning that results may differ. |
| Pipeline · hazard detection | Hold dependent reads, insert bubbles and discard younger instructions after a taken jump. Show the reason when progress is blocked. |

Use the same assembled bytes in all modes. Executing a move in one mode must not silently change its definition in another. The unchecked machine’s incorrect results are part of the original experience.

## 4. Program and assembler

### F05 · Code and Source

**Code** presents one row per emitted instruction, sorted by byte address. Show a hexadecimal address, mnemonic, operands and the stage or stages containing this address. An active selection must be visually distinct from the PC. Selecting a row displays its encoded word, format and bit fields. Show a small marker if the current bytes differ from the assembled word. Inspect both values on demand.

**Source** uses a plain text editor with line numbers, mnemonic, register, immediate and comment highlighting, undo, redo and inline diagnostics. Preserve the original spacing and comments. The first edit pauses execution and marks the draft **Needs assembly**. The previous machine remains inspectable. **Revert** restores the last assembled text. Include **Assemble** and **Download .asm** beside the editor. Download always exports the current draft, even if it has errors.

**Assemble** validates the entire draft, prepares fresh memory, applies the chosen example’s input seeds and loads the program as a single operation. Successful assembly resets registers, history and PC. Keep the active mode and display preferences. Reject an overlap between example data and newly assembled instructions with the address and an option to remove the example data. Never overwrite code silently. On any failure preserve the last valid CPU state and all input text.

### F06 · Accepted text

- One instruction per line. Accept CRLF, LF, CR, blank lines, indenting, extra spaces around commas and case-insensitive opcodes and register names. Disassemble in the original spelling.
- A `#` at the first non-space position starts a whole-line comment. Elsewhere it introduces a decimal immediate. Keep the two uses separate. Do not remove the operands after the first `#`.
- `MEM 64` moves the insertion address to decimal 64. No bytes are emitted. Reject negative, unaligned, repeated overlapping or overflowing output. Processing continues after blank lines, an intentional improvement.
- Absolute addresses in `LOAD.w 64,R2` and `STORE.w R2,64` have no hash. Relative displacements in `LOAD.w R1,#4,R2` use one. Preserve the original operand order.
- Accept `NOP` and `RET` even though the old text loader can reject short lines. Reject unknown mnemonics, unsupported suffixes, labels, invalid register numbers and out-of-range operands. Give line, column, offending token, cause and a valid form. For example, `Line 4, column 12 — R32 is outside R0–R31.`
- Opening plain assembly initializes the PC to 0 even if a `MEM` directive places the first instruction elsewhere. Offer **Set PC to first instruction** when applicable. It updates the initial PC while paused at cycle 0.

## 5. Looking inside IVY-1

### F07 · Processor diagram

Keep a permanent five-stage strip. Each header shows its abbreviation, full name when space permits, and the actual mnemonic. A stage may be empty, holding a previous instruction, processing an instruction or have just discarded one. Preserve the distinction between an empty slot and an actual `NOP`.

| Stage | Inspectable elements | Typical question |
|---|---|---|
| IF · Fetch | PC, PC + 4, address and fetched word, ST1 | Which bytes just entered the machine? |
| ID · Decode | Instruction fields, control values, source indices and sampled operands, ST2 | Which values were read or held? |
| EX · Execute | Input multiplexers, selected operands, ALU function and result, candidate flags, ST3 | Which operation actually ran? |
| MEM · Memory | Effective address, read/write enable, width, transferred bytes, ST4, RHI/RLO activity | Was this a useful memory transfer? |
| WB · Writeback | Selected result, destination, PC redirection, SP and committed flags | What became visible to the next instruction? |

- Select a stage from the strip, source, schematic or history. Keep its highlight consistent across regions. Selecting a specific instruction instance from history must distinguish different iterations of a loop.
- At overview scale show the same topology as the mockup. Zoom, pan, fit or expand without changing simulation state. Zooming further reveals labels, values, active bus segments and control choices. **Control signals** independently toggles dashed paths. Escape restores the workspace.
- Select a component or line to see its original name, width, value, driver, consumers and whether the value was used this cycle. An inactive but nonzero bus must not appear to have written data. Provide equivalent access through **Internal**.
- The selected stage’s short explanation should use values sampled by that instruction. At cycle 21 in factorial, show `4 − 1 → 3`. R3 is still 4 until its later writeback. A stall or flush takes priority over ordinary commentary. Identify the blocked consumer, producer and resource when known. Retain all events in the cycle detail.
- Animate only active routes during playback. Motion is illustrative. Pausing, stepping or reduced-motion settings expose the final state immediately. Never require interpreting motion to infer a value.

### F08 · Registers, memory and internal state

**Registers.** Show PC, SP, R0–R31, RHI, RLO and the four status flags. Keep the flags visible when scrolling. R0 is writable. Show before and after values for the last cycle, including writes that leave the same value via a separate write marker. Hexadecimal and binary are padded to the register width. Decimal is signed for data registers and unsigned for addresses and individual bytes. Label the base and let the user inspect both interpretations.

**Memory.** Show byte addresses in hex, four bytes per row in increasing address order and optional word disassembly. Jump directly to an address, PC, SP, last write or example data. Align the row down while highlighting the exact byte requested. Simultaneous PC, SP and write markers need distinct symbols. Scrolling across large empty areas must be possible without allocating every address. Zero-filled locations remain readable.

**Editing.** While paused, allow changes to GPRs, RHI/RLO, aligned PC and SP, flags, memory bytes, every pipeline register field and every signal. Offer a field with its radix and legal range. Enter commits, Escape cancels. Reject invalid width or address without partial changes. At cycle 0 these edits change the reset baseline until a new assembly or program load. At later cycles, mark an intervention at the current boundary and discard any later history after confirmation. A PC edit clears in-flight instructions and pending redirects. Other edits affect future reads only. Previously latched operands and instructions remain visible, and can be edited themselves. Explicitly identify a pending write that could replace the edited value.

**Internal.** Group pipeline latches and signals by stage. Filter by active values or inspect the full list. Both can be edited, as in the original. A pipeline register edit replaces the latched value that the next stage will read. A signal edit is held for the next cycle only: it replaces the value the circuit would have computed, then releases. Mark held signals in the diagram and list, and allow releasing them before stepping. The original recomputed most signals before using them, so many of its signal edits had no effect.

### F09 · History and keyboard access

Rows represent stages and columns represent completed clock cycles. Show mnemonic text, stage abbreviation and a distinct current column. Indicate holds, flushes and bubbles with text or shapes. The live application shows only computed history. The recorded mockup also shows later columns for navigation. Expose a minimum of the original 50 previous cycles for normal programs, aiming for 512. Show the oldest available cycle if states have been evicted.

| Key | Action outside text editing |
|---|---|
| Space | Run or pause |
| Left / Right | Previous or next cycle |
| Escape | Cancel an edit or leave expanded view |
| Cmd/Ctrl + Enter | Assemble the draft in the editor |

Native inputs, controls and editor key bindings take precedence. Show keyboard focus. Preserve status meaning without color, pause on tab hide and avoid announcing every animation frame to screen readers. Use a dark schematic on the light workbench, fixed stage colors and a monospaced face for machine values. On narrow screens place the processor first, followed by source, inspector and timeline. Permit local pan or scroll inside the diagram and timeline. Keep transport and actions within the viewport.

## 6. Local workspace

### F10 · Resume and recover

Save the most recent valid workspace locally after significant edits, pauses, resets and successful assembly. Keep the draft and last valid assembled text separate. Restore an exact current boundary including pending pipeline operations and data bytes. Starting a new history at that restored cycle is acceptable. Clearly indicate if earlier cycles are unavailable.

Never require persistence to execute. If saving fails, show **Session only** and offer source download. Do not claim a save that has not completed. If another tab changes the saved workspace, pause automatic replacement and offer to keep the current tab in memory or reload the newer state. Expose **Forget saved workspace** with confirmation. This leaves local source files untouched.

## 7. Acceptance walkthroughs

| ID | Procedure | Required observation |
|---|---|---|
| A01 | Launch with empty site storage, press Step and Back | Factorial, cycle 0 → 1 → 0. PC 0 → 4 → 0. No residual instruction in ST1. |
| A02 | Run factorial in checked mode to cycle 21, Step, Back | Five occupied stages, then a taken jump with a write of 20 to R2, then the exact prior state. |
| A03 | Run each original example in the three sequential or protected modes | All 15 results and terminal writeback cycles match the reference table. |
| A04 | Run the three-instruction dependency in both pipelines | Three held cycles and R5 = 15 versus no holds and R5 = 3. |
| A05 | Load `dir_ip.asm`, step through its store, rewind one cycle | Four output bytes change together and restore together. Use MEM, not WB, to locate the store. |
| A06 | Change the first immediate of factorial to 4, assemble and run | R2 = 24. Download and reopen the text. Comments remain readable. |
| A07 | Introduce `R32`, then an overlapping `MEM 0` | Each error identifies the source location. No output bytes or previous machine state change. |
| A08 | Rewind, edit R3, cancel discard, then confirm the same edit | Cancel preserves the future. Confirm preserves the past and recomputes only subsequent cycles. |
| A09 | Reload during a stall after a successful save | Paused at the same cycle. The next transition matches uninterrupted execution. |
| A10 | Deny storage, use keyboard only and reduce motion | Load, run, stop, inspect and download remain available. No timed animation is necessary. |

| A11 | In factorial at cycle 21, change `ST3ALUResul` from 3 to 9 and run to its writeback | R3 becomes 9. Back restores the edit boundary, and earlier cycles are unchanged. |
| A12 | Hold a control signal, step twice | The first step uses the held value. The second uses the computed one. |
| A13 | Switch language in the middle of a stall | All interface text changes, including the stall reason. Cycle, history and draft are unchanged. |

The first release is complete when these checks pass with a real engine, the encoding catalog round-trips and the remaining compatibility decisions in the reference have test coverage. The mockup alone does not satisfy those criteria.
