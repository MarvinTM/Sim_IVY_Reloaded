# IVY-1 reference and compatibility record

[Project index](README.md) · [Technical specification](technical-specification.md) · [Machine-readable instruction vectors](isa-vectors.csv)

[Evidence and decisions](#1-evidence-and-decisions) · [Machine model](#2-machine-model) · [Encoding catalog](#3-encoding-catalog) · [Arithmetic and status](#4-arithmetic-and-status) · [Timing examples](#5-timing-examples) · [Reference runs](#6-reference-runs) · [Compatibility checks still needed](#7-compatibility-checks-still-needed) · [Corrected defects](#8-corrected-defects)

## 1. Evidence and decisions

The original [report](../original/Memoria%20del%20Proyecto.pdf) explains the architecture. The shipped [Sim_IVY 1.2 JAR](../original/Sim_IVY%201.2.jar) supplies the compatibility baseline. The [examples](../original/Ejemplos/) supply actual source text. The original source tree is lost, but the JAR keeps its debug information and decompiles cleanly. The result is in [recovered/](../recovered/mypackage/). Use it to answer questions about 1.2 behavior.

Report references below use the printed page number. Add seven to reach the PDF viewer page.

| Printed pages | Use |
|---|---|
| 13–17, 77–100 | Registers, addressing, encodings and instruction semantics |
| 30–48 | Pipeline organization, modes, dependency examples, branches and overwriting instructions |
| 62–66, 70–74 | Arithmetic, original execution order and simulated concurrency |
| 101–125 | Detailed datapath, latches, multiplexers and control logic |
| 126–145, 150 | Old interface, file handling, stepping and the author’s requested improvements |

**Compatibility rule.** Preserve measured results, control timing and the intentional lack of protection in unchecked mode. Defects in 1.2 were never intended and are fixed. Each one is listed under [Corrected defects](#8-corrected-defects), which is the complete set of allowed differences. When a new discrepancy appears, reduce it to a short program, record the observed behavior and either match it or add it to that list. The suggestions for better diagnostics, blank lines, Unicode and bounded history belong to the browser interface.

## 2. Machine model

- Byte-addressed 32-bit space. Uninitialized bytes read as zero. Consecutive instruction addresses differ by 4. Aligned words are stored most significant byte first.
- R0 through R31 each contain 32 bits. R0 is writable. Fresh GPRs, PC, RHI, RLO and flags are zero. Fresh SP is `0xFFFFFFFC`, the address of the next free stack word.
- Status bits from most to least significant are carry C, overflow V, zero Z and negative N. Original condition suffixes are AC, OV, Z, NEG. The mask for Z is 2. Compute N from the selected result’s sign bit, even on an unsigned operation.
- `.b` selects the low 8 bits, `.hw` the low 16, `.w` all 32. Preserve untouched high bits of a partial destination. A narrow load reads bytes beginning at the effective address. A narrow store writes the selected low value starting at that address. Halfword addresses must be even. Words and instruction fetches require a multiple of four.
- The stack grows downward by **four bytes per entry**, also for narrow operands. Push writes at the current SP then subtracts 4. Pop reads at SP + 4 and increments SP. Addresses wrap modulo 2³². A byte push of `EE` onto a fresh stack produces the word `EE000000` at `FFFFFFFC`.

## 3. Encoding catalog

All words are 32 bits. Field ranges are inclusive. Unused fields in canonical output are zero. Table opcodes and extension values below are **decimal**. The CSV stores the full word in hexadecimal. `s` expands in order to `b`, `hw`, `w`. For a range of three codes select the matching code in that order. Letters a, b and d stand for register indices. `i` is an immediate, `k` a shift amount and `p` a word displacement.

| Format | 31…26 | 25…21 | 20…16 | 15…11 | 10…6 | 5…0 |
|---|---|---|---|---|---|---|
| A | opcode | a | b | d | k | extension |
| B | opcode | base | data register | **15…0** immediate | continued | continued |
| C | opcode | **25…0** displacement | continued | continued | continued | continued |

For example, `ADD.w R1,R2,R3` encodes as `001001 00001 00010 00011 00000 000010` or `24221802`. `SUBI.hw R3,#1,R3` is `E8630001`. `JUMP #-1` is `43FFFFFF`. The report’s general format on p. 79 and these vectors establish a 26-bit C displacement. Some later diagrams incorrectly label it 25 bits.

### Format A

| Opcode | Extension | Canonical assembly | Effect |
|---|---|---|---|
| 8 | 0–2 | `MOVE.s Rb,Rd` | Copy low source bits from field b |
| 8 | 3, 4 | `MOVEHI Rd`, `MOVELO Rd` | Copy RHI or RLO |
| 9 | 0–2, 3–5 | `ADD.s Ra,Rb,Rd`, `SUB.s Ra,Rb,Rd` | Add or subtract b from a |
| 9 | 6–8, 9–11 | `MULU.s Ra,Rb,Rd`, `MULS.s Ra,Rb,Rd` | Unsigned or signed product |
| 9 | 12–14, 15–17 | `DIVU.s Ra,Rb,Rd`, `DIVS.s Ra,Rb,Rd` | Unsigned or signed quotient and remainder |
| 10 | 0–2, 3–5 | `AND.s Ra,Rb,Rd`, `OR.s Ra,Rb,Rd` | Bitwise AND or OR |
| 10 | 6–8 | `NOT.s Ra,Rd` | Complement field a |
| 11 | 0–2, 3–5 | `SHIFTL.s Ra,#k,Rd`, `SHIFTR.s Ra,#k,Rd` | Logical shifts, vacated bits zero |
| 11 | 6–8, 9–11 | `ROTL.s Ra,#k,Rd`, `ROTR.s Ra,#k,Rd` | Rotate within the selected width |
| 12 | 0–2, 3–5 | `PUSH.s Rb`, `POP.s Rd` | Store or retrieve one stack entry |

### Format B

| Opcode | Canonical assembly | Field mapping and effect |
|---|---|---|
| 32–34 | `LOAD.s i,Rd` | Absolute byte address i, base field zero |
| 35–37 | `LOAD.s Ra,#i,Rd` | Base a plus signed byte offset i |
| 41–43 | `STORE.s Rd,i` | Absolute store, data from d |
| 44–46 | `STORE.s Rd,Ra,#i` | Store d at a plus signed byte offset i |
| 50, 51 | `LOADST Ra,#i`, `STOREST Ra,#i` | Read low status nibble of a byte or store status in a zero-padded byte |
| 52 | `MOVEI #i,Rd` | Replace only low 16 bits of d |
| 53 | `MOVEIST #i` | Replace status from low four bits |
| 54–56, 57–59 | `ADDI.s Ra,#i,Rd`, `SUBI.s Ra,#i,Rd` | Add or subtract the immediate, sign-extend to word width or truncate to operand width |
| 60, 61 | `ANDI Ra,#i,Rd`, `ORI Ra,#i,Rd` | Bitwise immediate with fixed halfword width |
| 62, 63 | `JUMPR Ra,#p`, `JSUBR Ra,#p` | Target a + 4p. The subroutine form pushes the address following the instruction. |

### Format C and special forms

| Opcode | Canonical assembly | Effect |
|---|---|---|
| 16, 17 | `JUMP #p`, `JSUB #p` | Relative jump or call |
| 18–21 | `JAC #p`, `JOV #p`, `JZ #p`, `JNEG #p` | Branch when C, V, Z or N respectively equals one |
| 22–25 | `JSAC #p`, `JSOV #p`, `JSZ #p`, `JSNEG #p` | Same predicates, push return address only when taken |
| 26 | `RET` | Pop the return PC |
| 27 | `RETE` | Reserved interrupt return. Preserve encoding. On a fresh machine the JAR advances PC normally with no interrupt context. Model that case only. |
| 0 | `NOP` | Canonical word `00000000`. No architectural side effect except normal PC progression. |

Use the **instruction’s own address** A for all relative branches. Target = A + 4 + 4p. A taken call stores A + 4. Example at addresses 0, 4 and 8 with `JSUB #1`, `JUMP #-1`, `RET` produces successive single-cycle PCs of 8, 4, 4. In protected pipeline mode, the call writes PC = 8 at cycle 5 and the return writes PC = 4 at cycle 10.

### Input ranges and reserved words

The proposed strict assembler accepts register indices 0–31, shift counts 0–31, signed 16-bit offsets from −32768 to 32767 and signed C displacements from −33554432 to 33554431. Accept a raw unsigned 16-bit literal through 65535 for `MOVEI`, `MOVEIST`, `ANDI` and `ORI` as well as a signed literal fitting the field. Emit the low 16 bits. Normalize immediate rendering through the instruction descriptor. Absolute short addresses are unsigned 0–65535. A probe of `80038000` read byte address `00008000` even with different data at `FFFF8000`. `MEM` takes an aligned unsigned 32-bit byte address.

All other unassigned opcodes or extensions produce an explicit invalid-instruction diagnostic if executed. Display a raw unknown word in memory without throwing. Treat opcode zero as NOP and emit all-zero bits for a new NOP.

## 4. Arithmetic and status

Use the active width, independent of any preserved upper destination bits. For add, C indicates unsigned carry. For subtraction, C indicates borrow. V checks signed overflow. Constants are interpreted at the operation’s width. Ordinary bitwise, shift and move operations clear C and V and derive Z and N from the selected result. Loads, stores, PUSH, POP, MOVE, MOVEI, MOVEHI and MOVELO do the same with the value transferred, at the operation's width. Status-specific operations directly load or store the nibble. Branches preserve the condition flags.

**Multiply.** Compute a double-width product. A byte multiply writes the low 16 bits of the destination. A halfword multiply replaces all 32 bits. A word multiply puts the low word in the destination and RLO and the high word in RHI. The JAR also updates RLO for narrow products. Clear C and V. Verify negative and zero using the product width. A test with a nonzero high product must distinguish its sign from the low half’s sign.

**Divide.** Copy the quotient to the selected width of the destination and RLO, the remainder to RHI. Signed division truncates toward zero and the remainder takes the dividend’s sign. Narrow observed values in RHI and RLO were zero-padded on a fresh machine. Division by zero in the measured cases sets the quotient and remainder fields to all ones and raises C and V. Do not rely on JavaScript’s divide-by-zero behavior.

**Auxiliary writes.** With RHI and RLO primed to `1234ABCD` and `2234DCBA`, 7 × 2 at all three widths and both signs produced RHI = 0 and RLO = 14. Division of 7 by 2 replaced them with 1 and 3. Replace entire auxiliary registers. Partial writes apply separately to the GPR destination.

### Selected single-cycle probes

Hex values below are raw bit patterns. Unspecified registers are zero. These are measurements from the shipped JAR and make small executable tests. The last column uses C V Z N order.

| Input | Instruction | Observed result | Flags |
|---|---|---|---|
| R1 = ABCD1234 | `MOVEI #-1,R1` | R1 = ABCDFFFF | 0001 |
| Fresh machine | `MOVEI #5,R0` | R0 = 00000005 | 0000 |
| R1 = FF, R2 = 1, R3 = ABCD1234 | `ADD.b R1,R2,R3` | R3 = ABCD1200 | 1010 |
| R1 = 7F, R2 = 1, R3 = ABCD1234 | `ADD.b R1,R2,R3` | R3 = ABCD1280 | 0101 |
| R1 = 1, R2 = 2, R3 = ABCD1234 | `SUB.b R1,R2,R3` | R3 = ABCD12FF | 1001 |
| R1 = FF, R2 = FF, R3 = ABCD1234 | `MULU.b R1,R2,R3` | R3 = ABCDFE01, RLO = 0000FE01 | 0001 |
| R1 = R2 = FFFFFFFF | `MULU.w R1,R2,R3` | RHI = FFFFFFFE, RLO = R3 = 00000001 | 0001 |
| R1 = F9, R2 = 2, R3 = ABCD1234 | `DIVS.b R1,R2,R3` | R3 = ABCD12FD, RHI = FF, RLO = FD | 0001 |
| R1 = 4, R2 = 0 | `DIVU.w R1,R2,R3` | R3 = RHI = RLO = FFFFFFFF | 1101 |
| R1 = 2 | `ADDI.w R1,#-1,R3` | R3 = 00000001 | 1000 |
| R1 = 10 hex | `JUMPR R1,#2` | PC = 00000018 | 0000 |

## 5. Timing examples

### Dependent additions, report pp. 41–43

```asm
ADD.w R1,R2,R3
ADD.w R3,R4,R5
MOVEI #3,R8
```

Use initial values R1 = 7, R2 = 5, R4 = 3. In the table A, B and C denote those instructions in address order. A dash means empty. A held IF slot retains B. Bubble insertion at ID prevents B from advancing. PC values are decimal after each step.

| Cycle | PC | IF | ID | EX | MEM | WB | Observation |
|---|---:|---|---|---|---|---|---|
| 1 | 4 | A | – | – | – | – | Fetch A |
| 2 | 8 | B | A | – | – | – | A samples 7 and 5 |
| 3 | 8 | B | – | A | – | – | Stall, ALU generates 12 |
| 4 | 8 | B | – | – | A | – | Stall, pass the result onward |
| 5 | 8 | B | – | – | – | A | Stall, R3 becomes 12 |
| 6 | 12 | C | B | – | – | – | B samples 12 and 3 |
| 7 | 16 | NOP | C | B | – | – | ALU generates 15 |
| 8 | 20 | NOP | NOP | C | B | – | Result passes through |
| 9 | 24 | NOP | NOP | NOP | C | B | R5 becomes 15 |
| 10 | 28 | NOP | NOP | NOP | NOP | C | R8 becomes 3 |

The thesis illustrates two bubbles. Version 1.2 logs a dependency on **cycles 3, 4 and 5**. The revival follows version 1.2. In unchecked mode B decodes at cycle 3, reads the old zero, and writes 3 into R5 on cycle 6. With two intervening NOPs instead, an unchecked decode on the producer’s WB cycle sees the new register value. The checked detector still holds the read for that cycle.

### Factorial branch, checked mode

At cycle 21 the five addresses from IF through WB are 28, 24, 20, 16, 12. PC is 32. R2 = 5 and R3 = 4. The ST3 ALU result is 3 and ST4 holds 20. At cycle 22 the taken `JUMP #-4` is in EX. IF and ID are empty, PC is 36 and R2 becomes 20. Cycle 23 retains PC 36 and R3 becomes 3. At cycle 24 WB redirects PC to 12. At cycle 25 IF reads address 12 and PC becomes 16. Fetching the final self-loop speculatively at cycle 21 must not stop execution.

### Overwriting instructions in flight

Run `STORE.w R0,X`, `MOVEI #1,R1`, `MOVEI #2,R2`, `JUMP #-1` from address zero in protected pipeline mode. Replace X with the decimal number shown below. R0 starts at zero. The store writes a NOP in MEM on cycle 4. In all three cases PC = 16 after cycle 4. The comparison uses the aligned word address, so a byte or halfword store into an instruction triggers the same recovery.

| X | Required state after cycle 5 | Next fetch |
|---:|---|---|
| 4 | Only the store remains in WB. PC = 4 | NOP at 4 |
| 8 | The first MOVEI reaches MEM. PC = 8 | NOP at 8 |
| 12 | The two moves reach MEM and EX. PC = 12 | NOP at 12 |

Version 1.2 gets the middle case wrong. It never assigns the restart address in that branch, so PC takes the address of the *previous* restart, which is 0 only when there was none. The rule on printed page 46 applies to all three cases: restart at the overwritten instruction.

## 6. Reference runs

The table gives the **first cycle with the terminal self-loop in WB**, counting the initial state as cycle zero. Decimal addresses and values unless a byte sequence is shown. Multicycle counts are five times single-cycle counts. Unchecked execution has no general correctness guarantee.

| Program | Single | Multi | Checked pipeline | Result at observation |
|---|---:|---:|---:|---|
| `factorial.asm` | 25 | 125 | 58 | R2 = 120 |
| `max_comun_divisor.asm` | 17 | 85 | 50 | R4 = 5 |
| `multiplicador.asm` | 96 | 480 | 242 | R3 = 15 |
| `dir_ip.asm` | 6 | 30 | 19 | bytes 32–35 = `C0 A8 01 00` |
| `producto_escalar.asm` | 40 | 200 | 88 | R3 = 70, bytes 80–81 = `00 46` |

- The first three programs need no extra seeds.
- IP example, address 24, bytes `C0 A8 01 29 FF FF FF 00`. These encode 192.168.1.41 and a /24 mask.
- Dot product, address 64, bytes `00 01 00 05 00 02 00 06 00 03 00 07 00 04 00 08`. The two vectors alternate by halfword. Their dot product is 5 + 12 + 21 + 32 = 70.
- The extra dependency case ends at the writeback of the third instruction, cycles 3, 15, 7 and 10 in Java modes 0, 1, 2 and 3 respectively.

### Reusing the evidence

The mockup contains data-only JSON inside `script#recordings`. Extract it as a development fixture once. Never execute the HTML to parse its data. It contains 1,980 boundary states including cycle zero for every run. Production code must be independent of this trace format.

Each entry contains `src`, unique memory windows `mem`, original Spanish `events`, unique decoded instruction strings `ops`, and `modes[mode][cycle]`. The mode indices are 0 single, 1 multi, 2 unchecked and 3 checked. Each frame has 34 scalar entries. Read word patterns with `>>> 0` except for the empty-stage sentinel.

| Indices | Meaning |
|---|---|
| 0–4 | PC, SP, status nibble, RHI, RLO |
| 5–9 | Addresses of IF through WB, −1 for empty |
| 10–17 | ST1PC, ST1Instruccion, ST2Op1, ST2Op2, ST2OpInmediato, ST3ALUResul, ST4DatoLeido, ST4ALUResul |
| 18–26 | R0–R8. R9–R31 were checked to be zero throughout these recordings. |
| 27 | Index into `mem`, an 84-byte hex window starting at zero |
| 28 | Index into `events`. Newlines in Java messages were flattened. |
| 29–33 | Indices into `ops` for IF through WB. `-` means empty. |

The five unchecked recordings end at cycle 72 by choice. Memory above address 83 and the other internal signals are outside this capture. These are display and comparison fixtures, insufficient for restoring an arbitrary live CPU.

The [CSV](isa-vectors.csv) contains 89 individually assembled and disassembled examples. Read `hex32` as an eight-character hexadecimal string. The final six columns are the **decoded Java dependency metadata**, including quirks. For instance, `MOVEI` reports a read of R0, and absolute `STORE.w` reports no GPR read. These fields describe the old hazard detector and are kept as measured evidence. The new detector uses the operands each instruction really reads and writes, which differ in the rows listed under [Corrected defects](#8-corrected-defects).

### Repeating the measurements

Reference binary SHA-256 — `dcd666b0c31309f1558e1865c722882b62dbe96c93a5ccfe876023a842e1bd2c`. The measurements used a temporary Java 21 driver in package `mypackage` with `-Djava.awt.headless=true`. The class writes temporary history files, so run probes from a disposable working directory separate from the repository.

1. Construct `new Microprocesador(32,32,mode)`. Read original files using Java’s `x-MacRoman` charset. Load valid text with `interpretarCadena(text,null)`. Initialize seeds through `obtenerGPR(i).rellenarConDecimal(value)` and `obtenerMemoria().enviarByte(Registro.regDec(32,address), Registro.regDec(8,value))`.
2. Record cycle zero, then call `ejecutarCiclo()` exactly once per boundary. Read `inst1` through `inst5`, `miDireccion`, `obtenerMnemonico()`, `sucesos` and the registers above. Use `valorEnBinario()` to recover exact bit patterns.
3. For an isolated encoding use `new Instruccion(text).palabra` and decode with `new Instruccion(word)`. Inject the four bytes directly for very short mnemonics. The old bulk text loader can open an error dialog for three-character lines even though the instruction constructor recognizes them.
4. Bound the iteration count. Do not expect a halt instruction. Stop before any attempt to run unbounded legacy loops.

## 7. Compatibility checks still needed

The recordings and probes do not establish exhaustive equivalence. Prioritize these small experiments during implementation.

| Question | Test | Proposed behavior pending a measurement |
|---|---|---|
| Branch edge cases | Probe each condition taken and untaken | Start from the rules above. Resolve differences with isolated vectors. |
| Noncanonical words | Probe untouched reserved encodings and nonzero ignored fields | Pause with a diagnostic on unsupported encodings. Do not invent extra instructions or interrupts. |

The report documents labels and logic for many more control lines than are present in the recordings. Use chapter 6 and direct signal probes when implementing the detailed zoom level.

## 8. Corrected defects

These are bugs in 1.2, measured against the JAR. The new simulator implements the intended behavior in the right-hand column. Nothing else may differ.

| ID | Version 1.2 | Sim_IVY Reloaded |
|---|---|---|
| D1 · Borrow | Subtracting zero sets C, because the two's complement of zero produces no carry | C is set only when a < b, unsigned |
| D2 · Subtraction overflow | V is inverted when the subtrahend is the most negative value of the width | V follows the signed overflow rule |
| D3 · Wide product | `MULU.w` and `MULS.w` set Z when only the low 32 bits are zero | Z requires the whole 64-bit product to be zero |
| D4 · Missed dependency | Absolute `STORE.w Rd,i` reports no register read, so a protected pipeline can store a stale value | It reads Rd and waits like the other stores |
| D5 · False dependencies | `MOVEI` reports a read of R0, shifts and rotates report a read of R0, and `MOVEIST` reports a write of R0. Each can cause needless stalls | `MOVEI` reads no register, shifts and rotates read only Ra, `MOVEIST` writes only the status flags |
| D6 · Restart address | Overwriting the instruction in ID restarts at the previous restart address | Restart at the overwritten instruction |
| D7 · Misaligned access | Loads and stores silently round the address down | Alignment fault, as the report requires |
| D8 · Unassigned opcodes | Some run as if they were stores. Opcode 48 acts as a halfword store | Invalid instruction fault |
| D9 · Blank lines | The loader silently ignores everything after the first blank line | Blank lines are skipped |
| D10 · Short mnemonics | The loader rejects lines under four characters, including `NOP` and `RET` | Accepted |
| D11 · Stray byte | Every new machine starts with a 5 at byte address 99 | Memory starts at zero |
| D12 · Discarded side effects | An instruction in EX discarded because its code was overwritten still performs its store or RHI/RLO write | A discarded instruction has no effect |

**Effect on the recordings.** Only two of the 24 change, both unchecked. `max_comun_divisor` executes `SUB.hw` with a zero operand at cycle 5, which changes C (D1). `dir_ip` runs past its final jump into the data word `C0A80129`, opcode 48, so it now stops with a fault (D8). Compare that recording only up to the fault. The other 22 must match exactly.

**Faults are precise.** An invalid instruction or misaligned access is recorded where it happens and raised when that instruction reaches WB, after all older ones have finished. An instruction discarded by a branch never raises a fault.

**Display difference.** While ID waits on a dependency, 1.2 shows control outputs left over from another instruction. The new engine shows those of the instruction that is waiting. Nothing is latched in either case.
