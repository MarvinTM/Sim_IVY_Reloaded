# Sim_IVY Reloaded

A browser revival of Antonio Moreno Pérez’s IVY-1 simulator, built around the programs, processor and pipeline from 2005–2006.

**[Open the interactive mockup](mockup.html)** in a browser. Double-click the file in Finder if your Markdown viewer only shows its source. It contains its own styles, icons, diagram and recorded CPU states. It works offline without a server or installation.

[![Sim_IVY Reloaded showing the five stages of factorial.asm at cycle 21](preview.png)](mockup.html)

The application now exists: see the [project README](../README.md) to run it. These documents record its design. The mockup is the earlier design study.

## A tour of the mockup

1. Start at cycle 21 of `factorial.asm`. All five stages are occupied. The ALU is subtracting one from R3, while the preceding multiply has already produced 20. Click **Internal** to inspect the two results in ST3 and ST4.
2. Step forward. R2 becomes 20 and the taken branch clears younger instructions. Step back to see the previous state. Select the execution stage in cycle 20 of the timeline to see the multiply itself.
3. Choose **Source** to read the original comments. Return to **Code** and select a line to see its machine word. Use **Memory** to inspect the corresponding bytes.
4. Choose **Dependency · thesis**. Drag the history slider to cycle 3, then to the end. R5 becomes 15. Switch to **Pipeline · hazards unchecked** and go to the end again. R5 becomes 3. Both results come from the original application.

The mockup plays 24 bounded recordings of Sim_IVY 1.2. It includes the five original programs and one three-instruction example from the report, each in four modes. The diagram is a simplified visual design. The player cannot assemble edits, execute arbitrary programs or save sessions. Each recording ends at a chosen observation point. The real processor can keep running.

## Implementation documents

| Document | What to use it for |
|---|---|
| [Functional specification](functional-specification.md) | Scope, user journeys, controls, interaction states, error handling and acceptance checks |
| [Technical specification](technical-specification.md) | Project structure, engine interfaces, timing, memory, history, rendering, storage, tests and build order |
| [IVY-1 reference](ivy-1-reference.md) | Encoding tables, instruction effects, measured timing, sample inputs, differences between the report and JAR, trace format |
| [Datapath catalogue](datapath-catalog.json) | The original's 48 registers and 116 signals: names, widths, stages, coordinates and Spanish register descriptions |
| [Instruction test vectors](isa-vectors.csv) | 89 assembly examples, their exact 32-bit words, disassembly and decoder dependency metadata |

## The original starting point

Make `factorial.asm` run from its original text using the same clock that drives the diagram. Allow one cycle forward, one cycle back and inspection of any stage. Keep the work local to the browser. The rest of the implementation can grow one original program at a time.

The Markdown files describe the application. The preview and recordings describe this design exercise. The [project report](../original/Memoria%20del%20Proyecto.pdf), [Java binary](../original/Sim_IVY%201.2.jar) and [programs](../original/Ejemplos/) remain the historical sources.
