import type { descriptions as spanish } from './descriptions.es'

const latch = (stage: number, text: string) => `Part of the stage ${stage} register. It holds ${text}.`
const immediate = 'the immediate value in the instruction word, if there is one. It may be sign-extended, depending on the instruction'
const second = 'the value of the second general-purpose register read'
const oldSP = 'the value the stack pointer had when the instruction started'
const size = 'the data size used to access memory or write to the register bank'
const target = 'the number of the general-purpose register written at the end of execution'
const status = 'the new status produced by the ALU, or the status when the instruction started'
const control = (stage: number) => `the control codes needed to run stage ${stage}`

export const descriptions: Record<keyof typeof spanish, string> = {
  busDato: 'The data bus register holds the four bytes read from instruction memory.',
  busDireccion: 'The address bus register holds the address being read in instruction memory.',
  pc: 'The program counter holds the address of the instruction after the one being fetched.',
  ST1Instruccion: latch(1, 'the instruction read from memory'),
  ST1PC: latch(1, 'the output of the program counter adder, which is the address of the next instruction'),
  RegPila: 'The stack pointer holds the address of the first free position of the stack.',
  RegEstado: 'Four bits describing the last result: C (carry), V (overflow), Z (zero) and N (negative).',
  ST2PC: latch(2, 'the address of the instruction after the one in stage 2'),
  ST2ALUOp: latch(2, 'the code of the operation the ALU performs in the next cycle'),
  ST2OpInmediato: latch(2, immediate),
  ST2TamanyoALU: latch(2, 'the data size the ALU must use'),
  ST2Op1: latch(2, 'the value of the first general-purpose register read'),
  ST2Op2: latch(2, second),
  ST2Tamanyo: latch(2, size),
  ST2RegPila: latch(2, oldSP),
  ST2RegEstado: latch(2, 'the status when the instruction started'),
  ST2RegResul: latch(2, target),
  ST2ControlST3: latch(2, control(3)),
  ST2ControlST4: latch(2, control(4)),
  ST2ControlST5: latch(2, control(5)),
  ST3PC: latch(3, 'the address of the instruction after the one in this stage'),
  ST3OpInmediato: latch(3, immediate),
  ST3ALUResul: latch(3, 'the result produced by the ALU'),
  ST3Op2: latch(3, second),
  ST3RegPila: latch(3, oldSP),
  ST3RegEstado: latch(3, status),
  ST3RegResul: latch(3, target),
  ST3Tamanyo: latch(3, size),
  ST3ControlST4: latch(3, control(4)),
  ST3ControlST5: latch(3, control(5)),
  ST4OpInmediato: latch(4, immediate),
  ST4Op2: latch(4, second),
  ST4RegEstado: latch(4, status),
  ST4ALUResul: latch(4, 'the result produced by the ALU'),
  ST4DatoLeido: latch(4, 'the data read from or written to memory'),
  ST4Tamanyo: latch(4, size),
  ST4RegPila: latch(4, oldSP),
  ST4RegResul: latch(4, target),
  RHI: 'Holds the high part of the result of some arithmetic instructions.',
  RLO: 'Holds the low part of the result of some arithmetic instructions.',
  ST4RHI: latch(4, 'the value of RHI'),
  ST4RLO: latch(4, 'the value of RLO'),
  ST4ControlST5: latch(4, control(5)),
  busDato2: 'Holds the data about to be written or just read.',
  busDato2Mem: 'Holds the data about to be written or just read, moved to its position within the memory word.',
  busDireccion2: 'Holds the memory address to access.',
  busDireccion2Mem: 'Holds the address of the memory word to access.',
  bytesAct: 'Four bits selecting which bytes of the data bus take part in the memory access.',
}
