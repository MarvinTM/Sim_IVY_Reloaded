import type { SignalId } from '../../core'

/**
 * Driver and consumers of each signal. Lower-case names are looked up in the messages.
 * Everything else is an original identifier and is shown as it is.
 */
export const ENDS: Record<SignalId, readonly [from: string, to: string]> = {
  busDatos: ['imem', 'busDato'], busDirecciones: ['busDireccion', 'imem'], DatoInstruc: ['busDato', 'ST1Instruccion'],
  PCSumador: ['PC', 'adder'], SumadorST1PC: ['adder', 'ST1PC, MUX7'], PCDireccion: ['PC', 'busDireccion'],
  busOp1: ['word', 'bank'], busOp2: ['word', 'bank'], ST1InstControl: ['ST1Instruccion', 'control'], ST1PCST2PC: ['ST1PC', 'ST2PC'],
  controlST2OpInmediato: ['word', 'ST2OpInmediato'], controlST2TamanyoALU: ['control', 'ST2TamañoALU'], RegEstadoUControl: ['status', 'control'],
  RegEstadoST2RegEstado: ['status', 'ST2RegEstado'], controlST2Tamanyo: ['control', 'ST2Tamaño'], controlST2RegResul: ['word', 'ST2RegResul'],
  regST2Op1: ['bank', 'ST2Op1'], regST2Op2: ['bank', 'ST2Op2'], controlST2ALUOp: ['control', 'ST2ALUOp'], RegPilaST2RegPila: ['SP', 'ST2RegPila'],
  UControlST2ControlST3: ['control', 'ST2ControlST3'], UControlST2ControlST4: ['control', 'ST2ControlST4'], UControlST2ControlST5: ['control', 'ST2ControlST5'],
  ST2PCST3PC: ['ST2PC', 'ST3PC'], ST2ALUOpALU: ['ST2ALUOp', 'ALU'], ST2OpInmediatoST3OpInmediato: ['ST2OpInmediato', 'ST3OpInmediato'],
  ST2TamanyoALUALU: ['ST2TamañoALU', 'ALU'], ST2Op2ST3Op2: ['ST2Op2', 'ST3Op2'], ST2RegPilaST3RegPila: ['ST2RegPila', 'ST3RegPila'],
  ST2RegResulST3RegResul: ['ST2RegResul', 'ST3RegResul'], ST2PCMUX1: ['ST2PC', 'MUX1'], ST2Op1MUX1: ['ST2Op1', 'MUX1'], ST2RegPilaMUX1: ['ST2RegPila', 'MUX1'],
  ST2Op2MUX2: ['ST2Op2', 'MUX2'], ST2OpInmediatoMUX2: ['ST2OpInmediato', 'MUX2'], ST2OpInmediatoSHIFT: ['ST2OpInmediato', 'shift'], SHIFTMUX2: ['shift', 'MUX2'],
  _4MUX2: ['constant', 'MUX2'], ALUST3ALUResul: ['ALU', 'ST3ALUResul'], MUX1ALU: ['MUX1', 'ALU'], MUX2ALU: ['MUX2', 'ALU'],
  ST2TamanyoST3Tamanyo: ['ST2Tamaño', 'ST3Tamaño'], ALUSelectEstado: ['ALU', 'select'], ST2RegEstadoSelectEstado: ['ST2RegEstado', 'select'],
  SelectEstadoST3RegEstado: ['select', 'ST3RegEstado'], ST2ControlST4ST3ControlST4: ['ST2ControlST4', 'ST3ControlST4'], ST2ControlST5ST3ControlST5: ['ST2ControlST5', 'ST3ControlST5'],
  ControlMUX1: ['ST2ControlST3', 'MUX1'], ControlMUX2: ['ST2ControlST3', 'MUX2'], ControlSelectEstado: ['ST2ControlST3', 'select'],
  ST3OpInmediatoST4OpInmediato: ['ST3OpInmediato', 'ST4OpInmediato'], ST3TamanyoST4Tamanyo: ['ST3Tamaño', 'ST4Tamaño'], ST3RegEstadoST4RegEstado: ['ST3RegEstado', 'ST4RegEstado'],
  ST3RegPilaST4RegPila: ['ST3RegPila', 'ST4RegPila'], ST3RegResulST4RegResul: ['ST3RegResul', 'ST4RegResul'], ST3ALUResulST4ALUResul: ['ST3ALUResul', 'ST4ALUResul'],
  ST3ALUResulRHI: ['ST3ALUResul', 'RHI'], ST3ALUResulRLO: ['ST3ALUResul', 'RLO'], ST3PCMUX3: ['ST3PC', 'MUX3'], ST3RegEstadoMUX3: ['ST3RegEstado', 'MUX3'],
  ST3Op2MUX3: ['ST3Op2', 'MUX3'], ST3Op2ST4Op2: ['ST3Op2', 'ST4Op2'], ST3OpInmediatoMUX4: ['ST3OpInmediato', 'MUX4'], ST3ALUResulMUX4: ['ST3ALUResul', 'MUX4'],
  ST3RegPilaMUX4: ['ST3RegPila', 'MUX4'], RHIST4RHI: ['RHI', 'ST4RHI'], RLOST4RL0: ['RLO', 'ST4RLO'], ST3ControlST5ST4ControlST5: ['ST3ControlST5', 'ST4ControlST5'],
  ControlEscribirRLO: ['ST3ControlST4', 'RLO'], ControlEscribirRHI: ['ST3ControlST4', 'RHI'], ControlMUX4: ['ST3ControlST4', 'MUX4'], ControlMUX3: ['ST3ControlST4', 'MUX3'],
  ControlEscribirMemoria: ['ST3ControlST4', 'dmem'], MUX4busDireccion2: ['MUX4', 'decoder'], MUX3busDato2: ['MUX3', 'decoder'], busDatos2: ['decoder', 'dmem'],
  busDirecciones2: ['decoder', 'dmem'], busDato2ST4DatoLeido: ['decoder', 'ST4DatoLeido'], ST3TamanyoDecod: ['ST3Tamaño', 'decoder'], DecodBytes: ['decoder', 'dmem'],
  palabraEscritaUControl: ['decoder', 'control'], ST4RLOMUX6: ['ST4RLO', 'MUX6'], ST4RHIMUX6: ['ST4RHI', 'MUX6'], ST4OpInmediatoMUX6: ['ST4OpInmediato', 'MUX6'],
  ST4Op2MUX6: ['ST4Op2', 'MUX6'], ST4ALUResulMUX6: ['ST4ALUResul', 'MUX6'], ST4DatoLeidoMUX6: ['ST4DatoLeido', 'MUX6'], ST4OpInmediatoMUX5: ['ST4OpInmediato', 'MUX5'],
  ST4DatoLeidoMUX5: ['ST4DatoLeido', 'MUX5'], MUX6GenRegEst: ['MUX6', 'generate'], GenRegEstMUX5: ['generate', 'MUX5'], ST4TamanyoGenRegEst: ['ST4Tamaño', 'generate'],
  ST4RegEstadoMUX5: ['ST4RegEstado', 'MUX5'], MUX5RegEstado: ['MUX5', 'status'], MUX6Registros: ['MUX6', 'bank'], MUX8RegPila: ['MUX8', 'SP'],
  ST4RegPilaREST: ['ST4RegPila', 'subtract'], RESTMUX8: ['subtract', 'MUX8'], ST4ALUResulMUX8: ['ST4ALUResul', 'MUX8'], ControlMUX8: ['ST4ControlST5', 'MUX8'],
  ST4RegResulOpResul: ['ST4RegResul', 'bank'], ST4ALUResulMUX7: ['ST4ALUResul', 'MUX7'], ST4DatoLeidoMUX7: ['ST4DatoLeido', 'MUX7'], PC4MUX7: ['adder', 'MUX7'],
  MUX7MUX10: ['MUX7', 'MUX10'], MUX10PC: ['MUX10', 'PC'], UControlNPC: ['control', 'MUX10'], UControlSelecMUX10: ['control', 'MUX10'], bloqueoPC: ['control', 'PC'],
  ST4TamanyoRegistros: ['ST4Tamaño', 'bank'], ControlMUX6: ['ST4ControlST5', 'MUX6'], ControlMUX5: ['ST4ControlST5', 'MUX5'], ControlMUX7: ['ST4ControlST5', 'MUX7'],
  ControlEscribirRegistro: ['ST4ControlST5', 'bank'], ControlEscribirRegEstado: ['ST4ControlST5', 'status'], ControlEscribirRegPila: ['ST4ControlST5', 'SP'],
  busDato: ['imem', 'ST1Instruccion'], busDireccion: ['PC', 'imem'], busDato2: ['MUX3, decoder', 'decoder, ST4DatoLeido'], busDato2Mem: ['decoder', 'dmem, busDato2'],
  busDireccion2: ['MUX4', 'decoder'], busDireccion2Mem: ['decoder', 'dmem'], bytesAct: ['decoder', 'dmem'],
}
