package mypackage;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Polygon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Vector;
import javax.swing.JOptionPane;

public class Microprocesador implements Serializable {
   public final int CONST_DESFASEV;
   public final int CONST_DESFASEH;
   protected Memoria mem;
   protected int num_bits;
   protected int num_registros;
   protected Signal bloqueoPC;
   protected Signal busDatos;
   protected Signal busDirecciones;
   protected Signal DatoInstruc;
   protected Signal ST1PCST2PC;
   protected Signal PCSumador;
   protected Signal SumadorST1PC;
   protected Signal PCDireccion;
   protected Signal ST1InstControl;
   protected Signal busOp1;
   protected Signal busOp2;
   protected Signal controlST2OpInmediato;
   protected Signal controlST2Tamanyo;
   protected Signal controlST2TamanyoALU;
   protected Signal controlST2RegResul;
   protected Signal regST2Op1;
   protected Signal regST2Op2;
   protected Signal controlST2ALUOp;
   protected Signal RegPilaST2RegPila;
   protected Signal RegEstadoST2RegEstado;
   protected Signal UControlST2ControlST3;
   protected Signal UControlST2ControlST4;
   protected Signal UControlST2ControlST5;
   protected Signal RegEstadoUControl;
   protected Signal ST2PCST3PC;
   protected Signal ST2ALUOpALU;
   protected Signal ST2TamanyoALUALU;
   protected Signal ST2OpInmediatoST3OpInmediato;
   protected Signal ST2Op2ST3Op2;
   protected Signal ST2RegPilaST3RegPila;
   protected Signal ST2RegResulST3RegResul;
   protected Signal ST2OpInmediatoSHIFT;
   protected Signal ST2Op1MUX1;
   protected Signal ST2PCMUX1;
   protected Signal ST2RegPilaMUX1;
   protected Signal SHIFTMUX2;
   protected Signal ST2OpInmediatoMUX2;
   protected Signal ST2Op2MUX2;
   protected Signal _4MUX2;
   protected Signal ALUST3ALUResul;
   protected Signal MUX1ALU;
   protected Signal MUX2ALU;
   protected Signal ST2TamanyoST3Tamanyo;
   protected Signal ST2ControlST4ST3ControlST4;
   protected Signal ST2ControlST5ST3ControlST5;
   protected Signal ST2RegEstadoSelectEstado;
   protected Signal ALUSelectEstado;
   protected Signal SelectEstadoST3RegEstado;
   protected Signal ST3OpInmediatoST4OpInmediato;
   protected Signal ST3TamanyoST4Tamanyo;
   protected Signal ST3ALUResulST4ALUResul;
   protected Signal ST3RegPilaST4RegPila;
   protected Signal ST3RegEstadoST4RegEstado;
   protected Signal ST3RegResulST4RegResul;
   protected Signal ST3ALUResulRHI;
   protected Signal ST3ALUResulRLO;
   protected Signal ST3PCMUX3;
   protected Signal ST3RegEstadoMUX3;
   protected Signal ST3Op2MUX3;
   protected Signal ST3Op2ST4Op2;
   protected Signal ST3OpInmediatoMUX4;
   protected Signal ST3ALUResulMUX4;
   protected Signal ST3RegPilaMUX4;
   protected Signal RHIST4RHI;
   protected Signal RLOST4RL0;
   protected Signal ST3ControlST5ST4ControlST5;
   protected Signal busDatos2;
   protected Signal busDirecciones2;
   protected Signal MUX4busDireccion2;
   protected Signal MUX3busDato2;
   protected Signal busDato2ST4DatoLeido;
   protected Signal ST3TamanyoDecod;
   protected Signal DecodBytes;
   protected Signal palabraEscritaUControl;
   protected Signal ST4OpInmediatoMUX5;
   protected Signal ST4RegEstadoMUX5;
   protected Signal ST4DatoLeidoMUX5;
   protected Signal MUX6GenRegEst;
   protected Signal GenRegEstMUX5;
   protected Signal ST4TamanyoGenRegEst;
   protected Signal ST4RLOMUX6;
   protected Signal ST4RHIMUX6;
   protected Signal ST4OpInmediatoMUX6;
   protected Signal ST4ALUResulMUX6;
   protected Signal ST4DatoLeidoMUX6;
   protected Signal ST4Op2MUX6;
   protected Signal MUX5RegEstado;
   protected Signal MUX6Registros;
   protected Signal ST4RegResulOpResul;
   protected Signal ST4ALUResulMUX7;
   protected Signal ST4DatoLeidoMUX7;
   protected Signal PC4MUX7;
   protected Signal MUX7MUX10;
   protected Signal MUX10PC;
   protected Signal MUX8RegPila;
   protected Signal ST4RegPilaREST;
   protected Signal RESTMUX8;
   protected Signal ST4ALUResulMUX8;
   protected Signal ST4TamanyoRegistros;
   protected Signal UControlSelecMUX10;
   protected Signal UControlNPC;
   protected Signal ControlMUX1;
   protected Signal ControlMUX2;
   protected Signal ControlSelectEstado;
   protected Signal ControlEscribirRLO;
   protected Signal ControlEscribirRHI;
   protected Signal ControlMUX3;
   protected Signal ControlMUX4;
   protected Signal ControlEscribirMemoria;
   protected Signal ControlMUX5;
   protected Signal ControlMUX6;
   protected Signal ControlMUX7;
   protected Signal ControlEscribirRegistro;
   protected Signal ControlEscribirRegEstado;
   protected Signal ControlEscribirRegPila;
   protected Signal ControlMUX8;
   protected Registro[] regs;
   protected Registro busDato;
   protected Registro busDireccion;
   protected Registro pc;
   protected Registro ST1PC;
   protected Registro ST1Instruccion;
   protected Registro RegPila;
   protected Registro RegEstado;
   protected Registro ST2PC;
   protected Registro ST2ALUOp;
   protected Registro ST2OpInmediato;
   protected Registro ST2Op1;
   protected Registro ST2Op2;
   protected Registro ST2Tamanyo;
   protected Registro ST2TamanyoALU;
   protected Registro ST2RegPila;
   protected Registro ST2RegEstado;
   protected Registro ST2RegResul;
   protected Registro ST2ControlST3;
   protected Registro ST2ControlST4;
   protected Registro ST2ControlST5;
   protected Registro ST3PC;
   protected Registro ST3OpInmediato;
   protected Registro ST3ALUResul;
   protected Registro ST3Op2;
   protected Registro ST3RegPila;
   protected Registro ST3RegEstado;
   protected Registro ST3RegResul;
   protected Registro ST3Tamanyo;
   protected Registro ST3ControlST4;
   protected Registro ST3ControlST5;
   protected Registro ST4OpInmediato;
   protected Registro ST4RegEstado;
   protected Registro ST4ALUResul;
   protected Registro ST4DatoLeido;
   protected Registro ST4Tamanyo;
   protected Registro ST4RegPila;
   protected Registro ST4RegResul;
   protected Registro ST4RHI;
   protected Registro ST4RLO;
   protected Registro ST4ControlST5;
   protected Registro ST4Op2;
   protected Registro RHI;
   protected Registro RLO;
   protected Registro busDato2;
   protected Registro busDireccion2;
   protected Registro busDato2Mem;
   protected Registro busDireccion2Mem;
   protected Registro bytesAct;
   protected Vector vectorRegistros;
   protected Vector vectorSignals;
   protected int tipo;
   protected int etapa;
   protected Instruccion inst1;
   protected Instruccion inst2;
   protected Instruccion inst3;
   protected Instruccion inst4;
   protected Instruccion inst5;
   protected boolean[] etapaFrita;
   protected boolean[] etapaParada;
   static int numCiclosAnteriores = 0;
   static int numeroMicroActual = 0;
   static final int NUM_FICHEROS_MAX = 50;
   boolean verSignals;
   boolean verDescodificador;
   boolean[] verRegEtapa;
   boolean[] verSignalEtapa;
   protected Color[] colorActivada;
   protected Color[] colorDesactivada;
   protected Vector coloresActivada;
   protected Vector coloresDesactivada;
   protected String sucesos;

   void $init$() {
      this.CONST_DESFASEV = -30;
      this.CONST_DESFASEH = 120;
      this.etapa = 0;
      this.etapaFrita = new boolean[4];
      this.etapaParada = new boolean[4];
      this.verSignals = true;
      this.verDescodificador = true;
      this.verRegEtapa = new boolean[5];
      this.verSignalEtapa = new boolean[5];
      this.colorActivada = new Color[5];
      this.colorDesactivada = new Color[5];
      this.coloresActivada = new Vector();
      this.coloresDesactivada = new Vector();
      this.sucesos = "";
   }

   public Microprocesador(int num_registros_, int num_bits_, int tipo_) {
      this.$init$();
      this.num_registros = num_registros_;
      this.num_bits = num_bits_;
      this.tipo = tipo_;

      for (int i = 0; i < 5; i++) {
         this.verRegEtapa[i] = true;
         this.verSignalEtapa[i] = true;
      }

      if (this.tipo == 2 || this.tipo == 3) {
         this.colorActivada[0] = new Color(0, 255, 0);
         this.colorDesactivada[0] = new Color(190, 255, 103);
         this.colorActivada[1] = new Color(255, 255, 0);
         this.colorDesactivada[1] = new Color(100, 100, 0);
         this.colorActivada[2] = new Color(255, 0, 255);
         this.colorDesactivada[2] = new Color(255, 200, 207);
         this.colorActivada[3] = new Color(255, 255, 255);
         this.colorDesactivada[3] = new Color(50, 50, 50);
         this.colorActivada[4] = new Color(0, 255, 255);
         this.colorDesactivada[4] = new Color(128, 0, 255);

         for (int i = 0; i < 5; i++) {
            this.coloresActivada.add(this.colorActivada[i]);
            this.coloresDesactivada.add(this.colorDesactivada[i]);
         }
      }

      this.vectorRegistros = new Vector();
      this.regs = new Registro[this.num_registros];

      for (int i = 0; i < this.num_registros; i++) {
         this.regs[i] = new Registro(this.num_bits);
      }

      this.busDato = new Registro(32, "Dato", 0, 1, 135, 400);
      this.busDato.rellenarEtapa(1);
      this.busDato.rellenarDescripcion("El registro del bus de datos almacena los cuatro bytes leídos de la memoria de instrucciones.");
      this.vectorRegistros.add(this.busDato);
      this.busDireccion = new Registro(32, "Dirección", 2, 1, 135, 340);
      this.busDireccion.rellenarEtapa(1);
      this.busDireccion.rellenarDescripcion("El registro del bus de direcciones almacena la dirección que se lee en la memoria de instrucciones.");
      this.vectorRegistros.add(this.busDireccion);
      this.pc = new Registro(32, "PC", 0, 1, 135, 270);
      this.pc.rellenarConDecimal(0);
      this.pc.rellenarEtapa(1);
      this.pc.rellenarDescripcion("El contador de programa almacena la dirección de la instrucción siguiente a la que se está ejecutando actualmente.");
      this.vectorRegistros.add(this.pc);
      this.ST1Instruccion = new Registro(32, "ST1Instruccion", 0, 1, 230, 200);
      this.ST1Instruccion.rellenarConDecimal(0);
      this.ST1Instruccion.rellenarEtapa(1);
      this.ST1Instruccion.rellenarDescripcion("Este registro, parte del Registro de la Etapa 1, almacena la instrucción que se ha leído de la memoria.");
      this.vectorRegistros.add(this.ST1Instruccion);
      this.ST1PC = new Registro(32, "ST1PC", 0, 1, 230, 20);
      this.ST1PC.rellenarConDecimal(0);
      this.ST1PC.rellenarEtapa(1);
      this.ST1PC
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 1, almacena el valor devuelto por el sumador del contador de programa, es decir, la dirección de la instrucción siguiente a la actual."
         );
      this.vectorRegistros.add(this.ST1PC);
      this.RegPila = new Registro(32, "RegPila", 0, 1, 330, 410);
      this.RegPila.rellenarConBinario("11111111111111111111111111111100");
      this.RegPila.rellenarEtapa(2);
      this.RegPila.rellenarDescripcion("Este registro almacena el puntero de pila, una dirección que apunta a la primera posición libre de la pila.");
      this.vectorRegistros.add(this.RegPila);
      this.RegEstado = new Registro(4, "RegEstado", 1, 1, 330, 440);
      this.RegEstado.rellenarConDecimal(0);
      this.RegEstado.rellenarEtapa(2);
      this.RegEstado
         .rellenarDescripcion(
            "Este registro contiene cuatro bits que indican el resultado de la última operación realizada. Los bits son A(acarreo), O(overflow), Z(valor cero) y N(valor negativo)"
         );
      this.vectorRegistros.add(this.RegEstado);
      this.ST2PC = new Registro(32, "ST2PC", 0, 1, 465, 20);
      this.ST2PC.rellenarConDecimal(0);
      this.ST2PC.rellenarEtapa(2);
      this.ST2PC
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena la dirección de la instrucción siguiente a la instrucción presente en la etapa 2."
         );
      this.vectorRegistros.add(this.ST2PC);
      this.ST2ALUOp = new Registro(4, "ST2ALUOp", 0, 1, 465, 160);
      this.ST2ALUOp.rellenarConDecimal(0);
      this.ST2ALUOp.rellenarEtapa(2);
      this.ST2ALUOp
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el código de la operación que la ALU tendrá que realizar en el ciclo siguiente."
         );
      this.vectorRegistros.add(this.ST2ALUOp);
      this.ST2OpInmediato = new Registro(32, "ST2OpInmediato", 0, 1, 465, 220);
      this.ST2OpInmediato.rellenarConDecimal(0);
      this.ST2OpInmediato.rellenarEtapa(2);
      this.ST2OpInmediato
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el valor inmediato contenido en la palabra de instrucción, si es que hay uno. Este valor puede estar extendido en signo, en función de la instrucción."
         );
      this.vectorRegistros.add(this.ST2OpInmediato);
      this.ST2TamanyoALU = new Registro(2, "ST2TamañoALU", 0, 1, 465, 250);
      this.ST2TamanyoALU.rellenarConDecimal(0);
      this.ST2TamanyoALU.rellenarEtapa(2);
      this.ST2TamanyoALU
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el tamaño de datos que debe utilizar la ALU para realizar su operación."
         );
      this.vectorRegistros.add(this.ST2TamanyoALU);
      this.ST2Op1 = new Registro(32, "ST2Op1", 0, 1, 465, 280);
      this.ST2Op1.rellenarConDecimal(0);
      this.ST2Op1.rellenarEtapa(2);
      this.ST2Op1.rellenarDescripcion("Este registro, parte del Registro de la Etapa 2, almacena el valor del primer registro de propósito general leído.");
      this.vectorRegistros.add(this.ST2Op1);
      this.ST2Op2 = new Registro(32, "ST2Op2", 0, 1, 465, 310);
      this.ST2Op2.rellenarConDecimal(0);
      this.ST2Op2.rellenarEtapa(2);
      this.ST2Op2.rellenarDescripcion("Este registro, parte del Registro de la Etapa 2, almacena el valor del segundo registro de propósito general leído.");
      this.vectorRegistros.add(this.ST2Op2);
      this.ST2Tamanyo = new Registro(2, "ST2Tamaño", 0, 1, 465, 380);
      this.ST2Tamanyo.rellenarConDecimal(0);
      this.ST2Tamanyo.rellenarEtapa(2);
      this.ST2Tamanyo
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el tamaño de datos que se debe utilizar a la hora de realizar una operación de acceso a la memoria o de escribir en el banco de registros."
         );
      this.vectorRegistros.add(this.ST2Tamanyo);
      this.ST2RegPila = new Registro(32, "ST2RegPila", 0, 1, 465, 410);
      this.ST2RegPila.rellenarConDecimal(0);
      this.ST2RegPila.rellenarEtapa(2);
      this.ST2RegPila
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el valor que tenía el Registro de Pila cuando la instrucción comenzó a ejecutarse."
         );
      this.vectorRegistros.add(this.ST2RegPila);
      this.ST2RegEstado = new Registro(4, "ST2RegEstado", 0, 1, 465, 440);
      this.ST2RegEstado.rellenarConDecimal(0);
      this.ST2RegEstado.rellenarEtapa(2);
      this.ST2RegEstado
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el valor que tenía el Registro de Estado cuando la instrucción comenzó a ejecutarse."
         );
      this.vectorRegistros.add(this.ST2RegEstado);
      this.ST2RegResul = new Registro(5, "ST2RegResul", 1, 1, 465, 470);
      this.ST2RegResul.rellenarConDecimal(0);
      this.ST2RegResul.rellenarEtapa(2);
      this.ST2RegResul
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 2, almacena el código que identifica al registro de propósito general en el que se va a escribir al final de la ejecución."
         );
      this.vectorRegistros.add(this.ST2RegResul);
      this.ST2ControlST3 = new Registro(5, "ST2ControlST3", 1, 1, 465, 110);
      this.ST2ControlST3.rellenarConDecimal(0);
      this.ST2ControlST3.rellenarEtapa(2);
      this.ST2ControlST3
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 2, almacena los códigos de control necesarios para ejecutar la Etapa 3.");
      this.vectorRegistros.add(this.ST2ControlST3);
      this.ST2ControlST4 = new Registro(6, "ST2ControlST4", 1, 1, 465, 80);
      this.ST2ControlST4.rellenarConDecimal(0);
      this.ST2ControlST4.rellenarEtapa(2);
      this.ST2ControlST4
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 2, almacena los códigos de control necesarios para ejecutar la Etapa 4.");
      this.vectorRegistros.add(this.ST2ControlST4);
      this.ST2ControlST5 = new Registro(11, "ST2ControlST5", 1, 1, 465, 50);
      this.ST2ControlST5.rellenarConDecimal(0);
      this.ST2ControlST5.rellenarEtapa(2);
      this.ST2ControlST5
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 2, almacena los códigos de control necesarios para ejecutar la Etapa 5.");
      this.vectorRegistros.add(this.ST2ControlST5);
      this.ST3PC = new Registro(32, "ST3PC", 0, 1, 705, 20);
      this.ST3PC.rellenarConDecimal(0);
      this.ST3PC.rellenarEtapa(3);
      this.ST3PC
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 3, almacena la dirección de la instrucción siguiente a la instrucción presente en esta etapa."
         );
      this.vectorRegistros.add(this.ST3PC);
      this.ST3OpInmediato = new Registro(32, "ST3OpInmediato", 0, 1, 705, 220);
      this.ST3OpInmediato.rellenarConDecimal(0);
      this.ST3OpInmediato.rellenarEtapa(3);
      this.ST3OpInmediato
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 3, almacena el valor inmediato contenido en la palabra de instrucción, si es que hay uno. Este valor puede estar extendido en signo, en función de la instrucción."
         );
      this.vectorRegistros.add(this.ST3OpInmediato);
      this.ST3ALUResul = new Registro(64, "ST3ALUResul", 0, 1, 705, 300);
      this.ST3ALUResul.rellenarConDecimal(0);
      this.ST3ALUResul.rellenarEtapa(3);
      this.ST3ALUResul.rellenarDescripcion("Este registro, parte del Registro de la Etapa 3, almacena el resultado obtenido por la ALU.");
      this.vectorRegistros.add(this.ST3ALUResul);
      this.ST3Op2 = new Registro(32, "ST3Op2", 0, 1, 705, 350);
      this.ST3Op2.rellenarConDecimal(0);
      this.ST3Op2.rellenarEtapa(3);
      this.ST3Op2.rellenarDescripcion("Este registro, parte del Registro de la Etapa 3, almacena el valor del segundo registro de propósito general leído.");
      this.vectorRegistros.add(this.ST3Op2);
      this.ST3RegPila = new Registro(32, "ST3RegPila", 0, 1, 705, 410);
      this.ST3RegPila.rellenarConDecimal(0);
      this.ST3RegPila.rellenarEtapa(3);
      this.ST3RegPila
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 3, almacena el valor que tenía el Registro de Pila cuando la instrucción comenzó a ejecutarse."
         );
      this.vectorRegistros.add(this.ST3RegPila);
      this.ST3RegEstado = new Registro(4, "ST3RegEstado", 0, 1, 705, 440);
      this.ST3RegEstado.rellenarConDecimal(0);
      this.ST3RegEstado.rellenarEtapa(3);
      this.ST3RegEstado
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 3, almacena el valor del nuevo Registro de Estado proporcionado por la ALU, o el valor que tenía el Registro de Estado cuando la instrucción comenzó a ejecutarse."
         );
      this.vectorRegistros.add(this.ST3RegEstado);
      this.ST3RegResul = new Registro(5, "ST3RegResul", 0, 1, 705, 470);
      this.ST3RegResul.rellenarConDecimal(0);
      this.ST3RegResul.rellenarEtapa(3);
      this.ST3RegResul
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 3, almacena el código que identifica al registro de propósito general en el que se va a escribir al final de la ejecución."
         );
      this.vectorRegistros.add(this.ST3RegResul);
      this.ST3Tamanyo = new Registro(2, "ST3Tamaño", 0, 1, 705, 380);
      this.ST3Tamanyo.rellenarConDecimal(0);
      this.ST3Tamanyo.rellenarEtapa(3);
      this.ST3Tamanyo
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 3, almacena el tamaño de datos que se debe utilizar a la hora de realizar una operación de acceso a la memoria o de escribir en el banco de registros."
         );
      this.vectorRegistros.add(this.ST3Tamanyo);
      this.ST3ControlST4 = new Registro(6, "ST3ControlST4", 1, 1, 705, 80);
      this.ST3ControlST4.rellenarConDecimal(0);
      this.ST3ControlST4.rellenarEtapa(3);
      this.ST3ControlST4
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 3, almacena los códigos de control necesarios para ejecutar la Etapa 4.");
      this.vectorRegistros.add(this.ST3ControlST4);
      this.ST3ControlST5 = new Registro(11, "ST3ControlST5", 1, 1, 705, 50);
      this.ST3ControlST5.rellenarConDecimal(0);
      this.ST3ControlST5.rellenarEtapa(3);
      this.ST3ControlST5
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 3, almacena los códigos de control necesarios para ejecutar la Etapa 5.");
      this.vectorRegistros.add(this.ST3ControlST5);
      this.ST4OpInmediato = new Registro(32, "ST4OpInmediato", 0, 1, 905, 220);
      this.ST4OpInmediato.rellenarConDecimal(0);
      this.ST4OpInmediato.rellenarEtapa(4);
      this.ST4OpInmediato
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 4, almacena el valor inmediato contenido en la palabra de instrucción, si es que hay uno. Este valor puede estar extendido en signo, en función de la instrucción."
         );
      this.vectorRegistros.add(this.ST4OpInmediato);
      this.ST4Op2 = new Registro(32, "ST4Op2", 0, 1, 905, 250);
      this.ST4Op2.rellenarConDecimal(0);
      this.ST4Op2.rellenarEtapa(4);
      this.ST4Op2.rellenarDescripcion("Este registro, parte del Registro de la Etapa 4, almacena el valor del segundo registro de propósito general leído.");
      this.vectorRegistros.add(this.ST4Op2);
      this.ST4RegEstado = new Registro(4, "ST4RegEstado", 1, 1, 905, 440);
      this.ST4RegEstado.rellenarConDecimal(0);
      this.ST4RegEstado.rellenarEtapa(4);
      this.ST4RegEstado
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 4, almacena el valor del nuevo Registro de Estado proporcionado por la ALU, o el valor que tenía el Registro de Estado cuando la instrucción comenzó a ejecutarse."
         );
      this.vectorRegistros.add(this.ST4RegEstado);
      this.ST4ALUResul = new Registro(32, "ST4ALUResul", 0, 1, 905, 300);
      this.ST4ALUResul.rellenarConDecimal(0);
      this.ST4ALUResul.rellenarEtapa(4);
      this.ST4ALUResul.rellenarDescripcion("Este registro, parte del Registro de la Etapa 4, almacena el resultado obtenido por la ALU.");
      this.vectorRegistros.add(this.ST4ALUResul);
      this.ST4DatoLeido = new Registro(32, "ST4DatoLeido", 0, 1, 905, 350);
      this.ST4DatoLeido.rellenarConDecimal(0);
      this.ST4DatoLeido.rellenarEtapa(4);
      this.ST4DatoLeido
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 4, almacena el dato leído de la memoria, o el dato escrito en la memoria.");
      this.vectorRegistros.add(this.ST4DatoLeido);
      this.ST4Tamanyo = new Registro(2, "ST4Tamaño", 0, 1, 905, 380);
      this.ST4Tamanyo.rellenarConDecimal(0);
      this.ST4Tamanyo.rellenarEtapa(4);
      this.ST4Tamanyo
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 4, almacena el tamaño de datos que se debe utilizar a la hora de realizar una operación de acceso a la memoria o de escribir en el banco de registros."
         );
      this.vectorRegistros.add(this.ST4Tamanyo);
      this.ST4RegPila = new Registro(32, "ST4RegPila", 0, 1, 905, 410);
      this.ST4RegPila.rellenarConDecimal(0);
      this.ST4RegPila.rellenarEtapa(4);
      this.ST4RegPila
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 4, almacena el valor que tenía el Registro de Pila cuando la instrucción comenzó a ejecutarse."
         );
      this.vectorRegistros.add(this.ST4RegPila);
      this.ST4RegResul = new Registro(5, "ST4RegResul", 0, 1, 905, 470);
      this.ST4RegResul.rellenarConDecimal(0);
      this.ST4RegResul.rellenarEtapa(4);
      this.ST4RegResul
         .rellenarDescripcion(
            "Este registro, parte del Registro de la Etapa 4, almacena el código que identifica al registro de propósito general en el que se va a escribir al final de la ejecución."
         );
      this.vectorRegistros.add(this.ST4RegResul);
      this.RHI = new Registro(32, "RHI", 0, 1, 820, 190);
      this.RHI.rellenarConDecimal(0);
      this.RHI.rellenarEtapa(4);
      this.RHI.rellenarDescripcion("Este registro almacena, en algunas instrucciones aritméticas, la parte alta del resultado.");
      this.vectorRegistros.add(this.RHI);
      this.RLO = new Registro(32, "RLO", 0, 1, 820, 160);
      this.RLO.rellenarConDecimal(0);
      this.RLO.rellenarEtapa(4);
      this.RLO.rellenarDescripcion("Este registro almacena, en algunas instrucciones aritméticas, la parte baja del resultado.");
      this.vectorRegistros.add(this.RLO);
      this.ST4RHI = new Registro(32, "ST4RHI", 0, 1, 905, 190);
      this.ST4RHI.rellenarConDecimal(0);
      this.ST4RHI.rellenarEtapa(4);
      this.ST4RHI.rellenarDescripcion("Este registro, parte del Registro de la Etapa 4, almacena el valor del registro RHI.");
      this.vectorRegistros.add(this.ST4RHI);
      this.ST4RLO = new Registro(32, "ST4RLO", 0, 1, 905, 160);
      this.ST4RLO.rellenarConDecimal(0);
      this.ST4RLO.rellenarEtapa(4);
      this.ST4RLO.rellenarDescripcion("Este registro, parte del Registro de la Etapa 4, almacena el valor del registro RLO.");
      this.vectorRegistros.add(this.ST4RLO);
      this.ST4ControlST5 = new Registro(11, "ST4ControlST5", 1, 1, 905, 50);
      this.ST4ControlST5.rellenarConDecimal(0);
      this.ST4ControlST5.rellenarEtapa(4);
      this.ST4ControlST5
         .rellenarDescripcion("Este registro, parte del Registro de la Etapa 4, almacena los códigos de control necesarios para ejecutar la Etapa 5.");
      this.vectorRegistros.add(this.ST4ControlST5);
      this.busDato2 = new Registro(32, "busDato2", 0, 1, 810, 580);
      this.busDato2.rellenarConDecimal(0);
      this.busDato2.rellenarEtapa(4);
      this.busDato2.rellenarDescripcion("Este registro almacena el dato que va a ser escrito, o el dato que acaba de ser leído.");
      this.vectorRegistros.add(this.busDato2);
      this.busDato2Mem = new Registro(32, "busDato2M", 0, 1, 810, 610);
      this.busDato2Mem.rellenarConDecimal(0);
      this.busDato2Mem.rellenarEtapa(4);
      this.busDato2Mem
         .rellenarDescripcion(
            "Este registro almacena el dato que va a ser escrito, o el dato que acaba de ser leído, pero ajustado a la posición correcta de la memoria.."
         );
      this.vectorRegistros.add(this.busDato2Mem);
      this.busDireccion2 = new Registro(32, "busDireccion2", 0, 1, 720, 580);
      this.busDireccion2.rellenarConDecimal(0);
      this.busDireccion2.rellenarEtapa(4);
      this.busDireccion2.rellenarDescripcion("Este registro almacena la dirección de la memoria a la que se quiere acceder.");
      this.vectorRegistros.add(this.busDireccion2);
      this.busDireccion2Mem = new Registro(32, "busDireccion2M", 0, 1, 720, 610);
      this.busDireccion2Mem.rellenarConDecimal(0);
      this.busDireccion2Mem.rellenarEtapa(4);
      this.busDireccion2Mem.rellenarDescripcion("Este registro almacena la dirección de la palabra de la memoria a la que se quiere acceder.");
      this.vectorRegistros.add(this.busDireccion2Mem);
      this.bytesAct = new Registro(4, "bytesAct", 1, 1, 640, 610);
      this.bytesAct.rellenarConDecimal(0);
      this.bytesAct.rellenarEtapa(4);
      this.bytesAct
         .rellenarDescripcion(
            "Este registro, de cuatro bits, especifica cuáles de los 4 bytes del bus de datos deben activarse a la hora de realizar el acceso a la memoria."
         );
      this.vectorRegistros.add(this.bytesAct);
      this.mem = new Memoria(32, 4, 1073741824);
      Registro dir = new Registro(32);
      dir.rellenarConDecimal(99);
      Registro dat = new Registro(8);
      dat.rellenarConDecimal(5);
      this.mem.enviarByte(dir, dat);
      this.vectorSignals = new Vector();
      Vector v = new Vector();
      v.add(new Point(85, 410));
      v.add(new Point(135, 410));
      this.busDatos = new Bus("Bus de Datos CachéI", v, 32, 1);
      this.busDatos.rellenarEtapa(1);
      this.vectorSignals.add(this.busDatos);
      v = new Vector();
      v.add(new Point(551, 220));
      v.add(new Point(599, 220));
      this.busDatos.rellenarPuntosExteriores(v);
      v = new Vector();
      v.add(new Point(85, 350));
      v.add(new Point(135, 350));
      this.busDirecciones = new Bus("Bus de Direcciones CachéI", v, 32, 1);
      this.busDirecciones.rellenarEtapa(1);
      this.vectorSignals.add(this.busDirecciones);
      v = new Vector();
      v.add(new Point(551, 210));
      v.add(new Point(599, 210));
      this.busDirecciones.rellenarPuntosExteriores(v);
      v = new Vector();
      v.add(new Point(210, 408));
      v.add(new Point(220, 408));
      v.add(new Point(220, 208));
      v.add(new Point(230, 208));
      this.DatoInstruc = new Bus("Dato-ST1Instruc", v, 32, 1);
      this.DatoInstruc.rellenarEtapa(1);
      this.vectorSignals.add(this.DatoInstruc);
      v = new Vector();
      v.add(new Point(215, 280));
      v.add(new Point(215, 250));
      v.add(new Point(187, 250));
      v.add(new Point(187, 245));
      this.PCSumador = new Bus("PC-Sumador", v, 32, 1);
      this.PCSumador.rellenarEmpalma(true);
      this.PCSumador.rellenarEtapa(1);
      this.vectorSignals.add(this.PCSumador);
      v = new Vector();
      v.add(new Point(187, 200));
      v.add(new Point(187, 180));
      v.add(new Point(215, 180));
      v.add(new Point(215, 30));
      v.add(new Point(230, 30));
      this.SumadorST1PC = new Bus("Sumador-ST1PC", v, 32, 1);
      this.SumadorST1PC.rellenarEtapa(1);
      this.vectorSignals.add(this.SumadorST1PC);
      v = new Vector();
      v.add(new Point(210, 280));
      v.add(new Point(215, 280));
      v.add(new Point(215, 350));
      v.add(new Point(210, 350));
      this.PCDireccion = new Bus("PC-Direccion", v, 32, 1);
      this.PCDireccion.rellenarEtapa(1);
      this.vectorSignals.add(this.PCDireccion);
      v = new Vector();
      v.add(new Point(345, 200));
      v.add(new Point(345, 250));
      this.busOp1 = new Bus("Op1", v, 5, 2);
      this.busOp1.rellenarEtapa(2);
      this.vectorSignals.add(this.busOp1);
      v = new Vector();
      v.add(new Point(360, 200));
      v.add(new Point(360, 250));
      this.busOp2 = new Bus("Op2", v, 5, 2);
      this.busOp2.rellenarEtapa(2);
      this.vectorSignals.add(this.busOp2);
      v = new Vector();
      v.add(new Point(305, 208));
      v.add(new Point(322, 208));
      v.add(new Point(322, 180));
      v.add(new Point(330, 180));
      this.ST1InstControl = new Bus("Inst-UControl", v, 32, 2);
      this.ST1InstControl.rellenarEtapa(2);
      this.vectorSignals.add(this.ST1InstControl);
      v = new Vector();
      v.add(new Point(305, 30));
      v.add(new Point(465, 30));
      this.ST1PCST2PC = new Bus("ST1PC-ST2PC", v, 32, 2);
      this.ST1PCST2PC.rellenarEtapa(2);
      this.vectorSignals.add(this.ST1PCST2PC);
      v = new Vector();
      v.add(new Point(388, 200));
      v.add(new Point(388, 225));
      v.add(new Point(465, 225));
      this.controlST2OpInmediato = new Bus("UControl-ST2OpInmediato", v, 32, 2);
      this.controlST2OpInmediato.rellenarEtapa(2);
      this.vectorSignals.add(this.controlST2OpInmediato);
      v = new Vector();
      v.add(new Point(383, 200));
      v.add(new Point(383, 230));
      v.add(new Point(455, 230));
      v.add(new Point(455, 258));
      v.add(new Point(465, 258));
      this.controlST2TamanyoALU = new Bus("UControl-ST2TamañoALU", v, 2, 2);
      this.controlST2TamanyoALU.rellenarEtapa(2);
      this.vectorSignals.add(this.controlST2TamanyoALU);
      v = new Vector();
      v.add(new Point(440, 448));
      v.add(new Point(440, 245));
      v.add(new Point(368, 245));
      v.add(new Point(368, 200));
      this.RegEstadoUControl = new Bus("RegEstado-UControl", v, 4, 2);
      this.RegEstadoUControl.rellenarEtapa(2);
      this.RegEstadoUControl.rellenarEmpalma(true);
      this.vectorSignals.add(this.RegEstadoUControl);
      v = new Vector();
      v.add(new Point(405, 448));
      v.add(new Point(465, 448));
      this.RegEstadoST2RegEstado = new Bus("RegEstado-ST2RegEstado", v, 4, 2);
      this.RegEstadoST2RegEstado.rellenarEtapa(2);
      this.vectorSignals.add(this.RegEstadoST2RegEstado);
      v = new Vector();
      v.add(new Point(378, 200));
      v.add(new Point(378, 235));
      v.add(new Point(450, 235));
      v.add(new Point(450, 388));
      v.add(new Point(465, 388));
      this.controlST2Tamanyo = new Bus("UControl-ST2Tamaño", v, 2, 2);
      this.controlST2Tamanyo.rellenarEtapa(2);
      this.vectorSignals.add(this.controlST2Tamanyo);
      v = new Vector();
      v.add(new Point(373, 200));
      v.add(new Point(373, 240));
      v.add(new Point(445, 240));
      v.add(new Point(445, 478));
      v.add(new Point(465, 478));
      this.controlST2RegResul = new Bus("UControl-ST2RegResul", v, 5, 2);
      this.controlST2RegResul.rellenarEtapa(2);
      this.vectorSignals.add(this.controlST2RegResul);
      v = new Vector();
      v.add(new Point(430, 287));
      v.add(new Point(465, 287));
      this.regST2Op1 = new Bus("BRegistros-ST2Op1", v, 32, 2);
      this.regST2Op1.rellenarEtapa(2);
      this.vectorSignals.add(this.regST2Op1);
      v = new Vector();
      v.add(new Point(430, 317));
      v.add(new Point(465, 317));
      this.regST2Op2 = new Bus("BRegistros-ST2Op2", v, 32, 2);
      this.regST2Op2.rellenarEtapa(2);
      this.vectorSignals.add(this.regST2Op2);
      v = new Vector();
      v.add(new Point(430, 168));
      v.add(new Point(465, 168));
      this.controlST2ALUOp = new Bus("UControl-ST2ALUOp", v, 4, 2);
      this.controlST2ALUOp.rellenarEtapa(2);
      this.vectorSignals.add(this.controlST2ALUOp);
      v = new Vector();
      v.add(new Point(405, 418));
      v.add(new Point(465, 418));
      this.RegPilaST2RegPila = new Bus("RegPila-ST2RegPila", v, 32, 2);
      this.RegPilaST2RegPila.rellenarEtapa(2);
      this.vectorSignals.add(this.RegPilaST2RegPila);
      v = new Vector();
      v.add(new Point(430, 118));
      v.add(new Point(465, 118));
      this.UControlST2ControlST3 = new Bus("UControl-ST2ControlST3", v, 5, 2);
      this.UControlST2ControlST3.rellenarEtapa(2);
      this.vectorSignals.add(this.UControlST2ControlST3);
      v = new Vector();
      v.add(new Point(425, 100));
      v.add(new Point(425, 88));
      v.add(new Point(465, 88));
      this.UControlST2ControlST4 = new Bus("UControl-ST2ControlST4", v, 6, 2);
      this.UControlST2ControlST4.rellenarEtapa(2);
      this.vectorSignals.add(this.UControlST2ControlST4);
      v = new Vector();
      v.add(new Point(410, 100));
      v.add(new Point(410, 58));
      v.add(new Point(465, 58));
      this.UControlST2ControlST5 = new Bus("UControl-ST2ControlST5", v, 11, 2);
      this.UControlST2ControlST5.rellenarEtapa(2);
      this.vectorSignals.add(this.UControlST2ControlST5);
      v = new Vector();
      v.add(new Point(540, 30));
      v.add(new Point(705, 30));
      this.ST2PCST3PC = new Bus("ST2PC-ST3PC", v, 32, 3);
      this.ST2PCST3PC.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2PCST3PC);
      v = new Vector();
      v.add(new Point(540, 168));
      v.add(new Point(670, 168));
      v.add(new Point(670, 267));
      this.ST2ALUOpALU = new Bus("ST2ALUOp-ALU", v, 4, 3);
      this.ST2ALUOpALU.rellenarEtapa(3);
      this.ST2ALUOpALU.rellenarControl(true);
      this.vectorSignals.add(this.ST2ALUOpALU);
      v = new Vector();
      v.add(new Point(540, 228));
      v.add(new Point(705, 228));
      this.ST2OpInmediatoST3OpInmediato = new Bus("ST2OpInmediato-ST3OpInmediato", v, 32, 3);
      this.ST2OpInmediatoST3OpInmediato.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2OpInmediatoST3OpInmediato);
      v = new Vector();
      v.add(new Point(540, 255));
      v.add(new Point(570, 255));
      v.add(new Point(570, 214));
      v.add(new Point(680, 214));
      v.add(new Point(680, 275));
      this.ST2TamanyoALUALU = new Bus("ST2TamañoALU-ALU", v, 2, 3);
      this.ST2TamanyoALUALU.rellenarEtapa(3);
      this.ST2TamanyoALUALU.rellenarControl(true);
      this.vectorSignals.add(this.ST2TamanyoALUALU);
      v = new Vector();
      v.add(new Point(540, 318));
      v.add(new Point(550, 318));
      v.add(new Point(550, 378));
      v.add(new Point(690, 378));
      v.add(new Point(690, 358));
      v.add(new Point(705, 358));
      this.ST2Op2ST3Op2 = new Bus("ST2Op2-ST3Op2", v, 32, 3);
      this.ST2Op2ST3Op2.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2Op2ST3Op2);
      v = new Vector();
      v.add(new Point(540, 418));
      v.add(new Point(705, 418));
      this.ST2RegPilaST3RegPila = new Bus("ST2RegPila-ST3RegPila", v, 32, 3);
      this.ST2RegPilaST3RegPila.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2RegPilaST3RegPila);
      v = new Vector();
      v.add(new Point(540, 478));
      v.add(new Point(705, 478));
      this.ST2RegResulST3RegResul = new Bus("ST2RegResul-ST3RegResul", v, 5, 3);
      this.ST2RegResulST3RegResul.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2RegResulST3RegResul);
      v = new Vector();
      v.add(new Point(580, 30));
      v.add(new Point(580, 245));
      v.add(new Point(620, 245));
      this.ST2PCMUX1 = new Bus("ST2PC-MUX1", v, 32, 3);
      this.ST2PCMUX1.rellenarEtapa(3);
      this.ST2PCMUX1.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST2PCMUX1);
      v = new Vector();
      v.add(new Point(540, 288));
      v.add(new Point(570, 288));
      v.add(new Point(570, 260));
      v.add(new Point(620, 260));
      this.ST2Op1MUX1 = new Bus("ST2Op1-MUX1", v, 32, 3);
      this.ST2Op1MUX1.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2Op1MUX1);
      v = new Vector();
      v.add(new Point(575, 418));
      v.add(new Point(575, 270));
      v.add(new Point(620, 270));
      this.ST2RegPilaMUX1 = new Bus("ST2RegPila-MUX1", v, 32, 3);
      this.ST2RegPilaMUX1.rellenarEtapa(3);
      this.ST2RegPilaMUX1.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST2RegPilaMUX1);
      v = new Vector();
      v.add(new Point(550, 355));
      v.add(new Point(620, 355));
      this.ST2Op2MUX2 = new Bus("ST2Op2-MUX2", v, 32, 3);
      this.ST2Op2MUX2.rellenarEtapa(3);
      this.ST2Op2MUX2.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST2Op2MUX2);
      v = new Vector();
      v.add(new Point(560, 228));
      v.add(new Point(560, 325));
      v.add(new Point(620, 325));
      this.ST2OpInmediatoMUX2 = new Bus("ST2OpInmediato-MUX2", v, 32, 3);
      this.ST2OpInmediatoMUX2.rellenarEtapa(3);
      this.ST2OpInmediatoMUX2.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST2OpInmediatoMUX2);
      v = new Vector();
      v.add(new Point(560, 325));
      v.add(new Point(560, 338));
      v.add(new Point(585, 338));
      this.ST2OpInmediatoSHIFT = new Bus("ST2OpInmediato-SHIFT", v, 32, 3);
      this.ST2OpInmediatoSHIFT.rellenarEtapa(3);
      this.ST2OpInmediatoSHIFT.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST2OpInmediatoSHIFT);
      v = new Vector();
      v.add(new Point(608, 338));
      v.add(new Point(620, 338));
      this.SHIFTMUX2 = new Bus("SHIFT-MUX2", v, 32, 3);
      this.SHIFTMUX2.rellenarEtapa(3);
      this.vectorSignals.add(this.SHIFTMUX2);
      v = new Vector();
      v.add(new Point(608, 365));
      v.add(new Point(620, 365));
      this._4MUX2 = new Bus("4-MUX2", v, 32, 3);
      this._4MUX2.rellenarEtapa(3);
      this.vectorSignals.add(this._4MUX2);
      v = new Vector();
      v.add(new Point(690, 308));
      v.add(new Point(705, 308));
      this.ALUST3ALUResul = new Bus("ALU-ST3ALUResul", v, 64, 3);
      this.ALUST3ALUResul.rellenarEtapa(3);
      this.vectorSignals.add(this.ALUST3ALUResul);
      v = new Vector();
      v.add(new Point(640, 267));
      v.add(new Point(650, 267));
      this.MUX1ALU = new Bus("MUX1-ALU", v, 32, 3);
      this.MUX1ALU.rellenarEtapa(3);
      this.vectorSignals.add(this.MUX1ALU);
      v = new Vector();
      v.add(new Point(640, 347));
      v.add(new Point(650, 347));
      this.MUX2ALU = new Bus("MUX2-ALU", v, 32, 3);
      this.MUX2ALU.rellenarEtapa(3);
      this.vectorSignals.add(this.MUX2ALU);
      v = new Vector();
      v.add(new Point(540, 388));
      v.add(new Point(705, 388));
      this.ST2TamanyoST3Tamanyo = new Bus("ST2Tamanyo-ST3Tamanyo", v, 2, 3);
      this.ST2TamanyoST3Tamanyo.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2TamanyoST3Tamanyo);
      v = new Vector();
      v.add(new Point(670, 343));
      v.add(new Point(670, 400));
      v.add(new Point(590, 400));
      v.add(new Point(590, 435));
      v.add(new Point(620, 435));
      this.ALUSelectEstado = new Bus("ALU-SelectEstado", v, 4, 3);
      this.ALUSelectEstado.rellenarEtapa(3);
      this.vectorSignals.add(this.ALUSelectEstado);
      v = new Vector();
      v.add(new Point(540, 448));
      v.add(new Point(570, 448));
      v.add(new Point(570, 458));
      v.add(new Point(620, 458));
      this.ST2RegEstadoSelectEstado = new Bus("ST2RegEstado-SelectEstado", v, 4, 3);
      this.ST2RegEstadoSelectEstado.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2RegEstadoSelectEstado);
      v = new Vector();
      v.add(new Point(640, 448));
      v.add(new Point(705, 448));
      this.SelectEstadoST3RegEstado = new Bus("SelectEstado-ST3RegEstado", v, 4, 3);
      this.SelectEstadoST3RegEstado.rellenarEtapa(3);
      this.vectorSignals.add(this.SelectEstadoST3RegEstado);
      v = new Vector();
      v.add(new Point(540, 88));
      v.add(new Point(705, 88));
      this.ST2ControlST4ST3ControlST4 = new Bus("ST2ControlST4-ST3ControlST4", v, 6, 3);
      this.ST2ControlST4ST3ControlST4.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2ControlST4ST3ControlST4);
      v = new Vector();
      v.add(new Point(540, 58));
      v.add(new Point(705, 58));
      this.ST2ControlST5ST3ControlST5 = new Bus("ST2ControlST5-ST3ControlST5", v, 11, 3);
      this.ST2ControlST5ST3ControlST5.rellenarEtapa(3);
      this.vectorSignals.add(this.ST2ControlST5ST3ControlST5);
      v = new Vector();
      v.add(new Point(473, 125));
      v.add(new Point(473, 135));
      v.add(new Point(630, 135));
      v.add(new Point(630, 240));
      this.ControlMUX1 = new Bus("ControlMUX1", v, 2, 3);
      this.ControlMUX1.rellenarEtapa(3);
      this.ControlMUX1.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX1);
      v = new Vector();
      v.add(new Point(485, 125));
      v.add(new Point(485, 143));
      v.add(new Point(550, 143));
      v.add(new Point(550, 300));
      v.add(new Point(630, 300));
      v.add(new Point(630, 320));
      this.ControlMUX2 = new Bus("ControlMUX2", v, 2, 3);
      this.ControlMUX2.rellenarEtapa(3);
      this.ControlMUX2.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX2);
      v = new Vector();
      v.add(new Point(493, 125));
      v.add(new Point(493, 130));
      v.add(new Point(555, 130));
      v.add(new Point(555, 410));
      v.add(new Point(630, 410));
      v.add(new Point(630, 424));
      this.ControlSelectEstado = new CSignal("ControlSelectEstado", v, 3);
      this.ControlSelectEstado.rellenarEtapa(3);
      this.ControlSelectEstado.rellenarControl(true);
      this.vectorSignals.add(this.ControlSelectEstado);
      v = new Vector();
      v.add(new Point(780, 228));
      v.add(new Point(905, 228));
      this.ST3OpInmediatoST4OpInmediato = new Bus("ST3OpInmediato-ST4OpInmediato", v, 32, 4);
      this.ST3OpInmediatoST4OpInmediato.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3OpInmediatoST4OpInmediato);
      v = new Vector();
      v.add(new Point(780, 388));
      v.add(new Point(905, 388));
      this.ST3TamanyoST4Tamanyo = new Bus("ST3Tamanyo-ST4Tamanyo", v, 2, 4);
      this.ST3TamanyoST4Tamanyo.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3TamanyoST4Tamanyo);
      v = new Vector();
      v.add(new Point(780, 448));
      v.add(new Point(905, 448));
      this.ST3RegEstadoST4RegEstado = new Bus("ST3RegEstado-ST4RegEstado", v, 4, 4);
      this.ST3RegEstadoST4RegEstado.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3RegEstadoST4RegEstado);
      v = new Vector();
      v.add(new Point(780, 418));
      v.add(new Point(905, 418));
      this.ST3RegPilaST4RegPila = new Bus("ST3RegPila-ST4RegPila", v, 32, 4);
      this.ST3RegPilaST4RegPila.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3RegPilaST4RegPila);
      v = new Vector();
      v.add(new Point(780, 478));
      v.add(new Point(905, 478));
      this.ST3RegResulST4RegResul = new Bus("ST3RegResul-ST4RegResul", v, 5, 4);
      this.ST3RegResulST4RegResul.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3RegResulST4RegResul);
      v = new Vector();
      v.add(new Point(805, 308));
      v.add(new Point(905, 308));
      this.ST3ALUResulST4ALUResul = new Bus("ST3ALUResul-ST4ALUResul", v, 32, 4);
      this.ST3ALUResulST4ALUResul.rellenarEtapa(4);
      this.ST3ALUResulST4ALUResul.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3ALUResulST4ALUResul);
      v = new Vector();
      v.add(new Point(720, 315));
      v.add(new Point(720, 325));
      v.add(new Point(814, 325));
      v.add(new Point(814, 196));
      v.add(new Point(820, 196));
      this.ST3ALUResulRHI = new Bus("ST3ALUResul-RHI", v, 32, 4);
      this.ST3ALUResulRHI.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3ALUResulRHI);
      v = new Vector();
      v.add(new Point(750, 315));
      v.add(new Point(750, 320));
      v.add(new Point(805, 320));
      v.add(new Point(805, 166));
      v.add(new Point(820, 166));
      this.ST3ALUResulRLO = new Bus("ST3ALUResul-RLO", v, 32, 4);
      this.ST3ALUResulRLO.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3ALUResulRLO);
      v = new Vector();
      v.add(new Point(780, 30));
      v.add(new Point(790, 30));
      v.add(new Point(790, 338));
      v.add(new Point(850, 338));
      this.ST3PCMUX3 = new Bus("ST3PC-MUX3", v, 32, 4);
      this.ST3PCMUX3.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3PCMUX3);
      v = new Vector();
      v.add(new Point(793, 448));
      v.add(new Point(793, 345));
      v.add(new Point(850, 345));
      this.ST3RegEstadoMUX3 = new Bus("ST3RegEstado-MUX3", v, 4, 4);
      this.ST3RegEstadoMUX3.rellenarEtapa(4);
      this.ST3RegEstadoMUX3.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3RegEstadoMUX3);
      v = new Vector();
      v.add(new Point(780, 358));
      v.add(new Point(850, 358));
      this.ST3Op2MUX3 = new Bus("ST3Op2-MUX3", v, 32, 4);
      this.ST3Op2MUX3.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3Op2MUX3);
      v = new Vector();
      v.add(new Point(820, 358));
      v.add(new Point(820, 315));
      v.add(new Point(890, 315));
      v.add(new Point(890, 258));
      v.add(new Point(905, 258));
      this.ST3Op2ST4Op2 = new Bus("ST3Op2-ST4Op2", v, 32, 4);
      this.ST3Op2ST4Op2.rellenarEtapa(4);
      this.ST3Op2ST4Op2.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3Op2ST4Op2);
      v = new Vector();
      v.add(new Point(835, 228));
      v.add(new Point(835, 248));
      v.add(new Point(850, 248));
      this.ST3OpInmediatoMUX4 = new Bus("ST3OpInmediato-MUX4", v, 32, 4);
      this.ST3OpInmediatoMUX4.rellenarEtapa(4);
      this.ST3OpInmediatoMUX4.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3OpInmediatoMUX4);
      v = new Vector();
      v.add(new Point(835, 308));
      v.add(new Point(835, 258));
      v.add(new Point(850, 258));
      this.ST3ALUResulMUX4 = new Bus("ST3ALUResul-MUX4", v, 32, 4);
      this.ST3ALUResulMUX4.rellenarEtapa(4);
      this.ST3ALUResulMUX4.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3ALUResulMUX4);
      v = new Vector();
      v.add(new Point(840, 418));
      v.add(new Point(840, 268));
      v.add(new Point(850, 268));
      this.ST3RegPilaMUX4 = new Bus("ST3RegPila-MUX4", v, 32, 4);
      this.ST3RegPilaMUX4.rellenarEtapa(4);
      this.ST3RegPilaMUX4.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3RegPilaMUX4);
      v = new Vector();
      v.add(new Point(895, 198));
      v.add(new Point(905, 198));
      this.RHIST4RHI = new Bus("RHI-ST4RHI", v, 32, 4);
      this.RHIST4RHI.rellenarEtapa(4);
      this.vectorSignals.add(this.RHIST4RHI);
      v = new Vector();
      v.add(new Point(895, 168));
      v.add(new Point(905, 168));
      this.RLOST4RL0 = new Bus("RLO-ST4RLO", v, 32, 4);
      this.RLOST4RL0.rellenarEtapa(4);
      this.vectorSignals.add(this.RLOST4RL0);
      v = new Vector();
      v.add(new Point(780, 58));
      v.add(new Point(905, 58));
      this.ST3ControlST5ST4ControlST5 = new Bus("ST3ControlST5-ST4ControlST5", v, 11, 4);
      this.ST3ControlST5ST4ControlST5.rellenarEtapa(4);
      this.vectorSignals.add(this.ST3ControlST5ST4ControlST5);
      v = new Vector();
      v.add(new Point(710, 95));
      v.add(new Point(710, 100));
      v.add(new Point(816, 100));
      v.add(new Point(816, 172));
      v.add(new Point(820, 172));
      this.ControlEscribirRLO = new CSignal("ControlEscribirRLO", v, 4);
      this.ControlEscribirRLO.rellenarEtapa(4);
      this.ControlEscribirRLO.rellenarControl(true);
      this.vectorSignals.add(this.ControlEscribirRLO);
      v = new Vector();
      v.add(new Point(816, 172));
      v.add(new Point(816, 192));
      v.add(new Point(820, 192));
      this.ControlEscribirRHI = new CSignal("ControlEscribirRHI", v, 4);
      this.ControlEscribirRHI.rellenarEtapa(4);
      this.ControlEscribirRHI.rellenarControl(true);
      this.vectorSignals.add(this.ControlEscribirRHI);
      v = new Vector();
      v.add(new Point(719, 95));
      v.add(new Point(719, 105));
      v.add(new Point(795, 105));
      v.add(new Point(795, 235));
      v.add(new Point(860, 235));
      v.add(new Point(860, 240));
      this.ControlMUX4 = new Bus("ControlMUX4", v, 2, 4);
      this.ControlMUX4.rellenarEtapa(4);
      this.ControlMUX4.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX4);
      v = new Vector();
      v.add(new Point(730, 95));
      v.add(new Point(730, 110));
      v.add(new Point(800, 110));
      v.add(new Point(800, 330));
      v.add(new Point(860, 330));
      v.add(new Point(860, 335));
      this.ControlMUX3 = new Bus("ControlMUX3", v, 2, 4);
      this.ControlMUX3.rellenarEtapa(4);
      this.ControlMUX3.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX3);
      v = new Vector();
      v.add(new Point(740, 95));
      v.add(new Point(740, 115));
      v.add(new Point(809, 115));
      v.add(new Point(809, 490));
      v.add(new Point(809, 540));
      v.add(new Point(620, 540));
      v.add(new Point(620, 900));
      this.ControlEscribirMemoria = new CSignal("ControlEscribirMemoria", v, 4);
      this.ControlEscribirMemoria.rellenarEtapa(4);
      this.ControlEscribirMemoria.rellenarControl(true);
      this.vectorSignals.add(this.ControlEscribirMemoria);
      v = new Vector();
      v.add(new Point(680, 300));
      v.add(new Point(680, 350));
      this.ControlEscribirMemoria.rellenarPuntosExteriores(v);
      v = new Vector();
      v.add(new Point(870, 265));
      v.add(new Point(880, 265));
      v.add(new Point(880, 550));
      v.add(new Point(760, 550));
      v.add(new Point(760, 560));
      this.MUX4busDireccion2 = new Bus("MUX4-busDireccion2", v, 32, 4);
      this.MUX4busDireccion2.rellenarEtapa(4);
      this.vectorSignals.add(this.MUX4busDireccion2);
      v = new Vector();
      v.add(new Point(870, 360));
      v.add(new Point(885, 360));
      v.add(new Point(885, 555));
      v.add(new Point(850, 555));
      v.add(new Point(850, 560));
      this.MUX3busDato2 = new Bus("MUX3-busDato2", v, 32, 4);
      this.MUX3busDato2.rellenarEtapa(4);
      this.vectorSignals.add(this.MUX3busDato2);
      v = new Vector();
      v.add(new Point(840, 630));
      v.add(new Point(840, 900));
      this.busDatos2 = new Bus("Bus de Datos CachéD", v, 32, 4);
      this.busDatos2.rellenarEtapa(4);
      this.vectorSignals.add(this.busDatos2);
      v = new Vector();
      v.add(new Point(735, 300));
      v.add(new Point(735, 350));
      this.busDatos2.rellenarPuntosExteriores(v);
      v = new Vector();
      v.add(new Point(750, 630));
      v.add(new Point(750, 900));
      this.busDirecciones2 = new Bus("Bus de Direcciones CachéD", v, 32, 4);
      this.busDirecciones2.rellenarEtapa(4);
      this.vectorSignals.add(this.busDirecciones2);
      v = new Vector();
      v.add(new Point(715, 300));
      v.add(new Point(715, 350));
      this.busDirecciones2.rellenarPuntosExteriores(v);
      v = new Vector();
      v.add(new Point(900, 585));
      v.add(new Point(920, 585));
      v.add(new Point(920, 555));
      v.add(new Point(895, 555));
      v.add(new Point(895, 360));
      v.add(new Point(905, 360));
      this.busDato2ST4DatoLeido = new Bus("busDato2-ST4DatoLeido", v, 32, 4);
      this.busDato2ST4DatoLeido.rellenarEtapa(4);
      this.vectorSignals.add(this.busDato2ST4DatoLeido);
      v = new Vector();
      v.add(new Point(820, 388));
      v.add(new Point(820, 545));
      v.add(new Point(665, 545));
      v.add(new Point(665, 560));
      this.ST3TamanyoDecod = new Bus("ST3Tamanyo-Decod", v, 2, 4);
      this.ST3TamanyoDecod.rellenarEtapa(4);
      this.ST3TamanyoDecod.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST3TamanyoDecod);
      v = new Vector();
      v.add(new Point(655, 630));
      v.add(new Point(655, 900));
      this.DecodBytes = new Bus("BytesActivados", v, 4, 4);
      this.DecodBytes.rellenarEtapa(4);
      this.vectorSignals.add(this.DecodBytes);
      v = new Vector();
      v.add(new Point(700, 300));
      v.add(new Point(700, 350));
      this.DecodBytes.rellenarPuntosExteriores(v);
      v = new Vector();
      v.add(new Point(630, 590));
      v.add(new Point(315, 590));
      v.add(new Point(315, 240));
      v.add(new Point(335, 240));
      v.add(new Point(335, 200));
      this.palabraEscritaUControl = new Bus("palabraEscrita-UControl", v, 32, 4);
      this.palabraEscritaUControl.rellenarEtapa(4);
      this.vectorSignals.add(this.palabraEscritaUControl);
      v = new Vector();
      v.add(new Point(980, 168));
      v.add(new Point(1040, 168));
      v.add(new Point(1040, 246));
      v.add(new Point(1050, 246));
      this.ST4RLOMUX6 = new Bus("ST4RLO-MUX6", v, 32, 5);
      this.ST4RLOMUX6.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4RLOMUX6);
      v = new Vector();
      v.add(new Point(980, 198));
      v.add(new Point(1035, 198));
      v.add(new Point(1035, 251));
      v.add(new Point(1050, 251));
      this.ST4RHIMUX6 = new Bus("ST4RHIM-MUX6", v, 32, 5);
      this.ST4RHIMUX6.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4RHIMUX6);
      v = new Vector();
      v.add(new Point(980, 228));
      v.add(new Point(1030, 228));
      v.add(new Point(1030, 256));
      v.add(new Point(1050, 256));
      this.ST4OpInmediatoMUX6 = new Bus("ST4OpInmediato-MUX6", v, 32, 5);
      this.ST4OpInmediatoMUX6.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4OpInmediatoMUX6);
      v = new Vector();
      v.add(new Point(980, 261));
      v.add(new Point(1050, 261));
      this.ST4Op2MUX6 = new Bus("ST4Op2-MUX6", v, 32, 5);
      this.ST4Op2MUX6.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4Op2MUX6);
      v = new Vector();
      v.add(new Point(980, 308));
      v.add(new Point(1030, 308));
      v.add(new Point(1030, 266));
      v.add(new Point(1050, 266));
      this.ST4ALUResulMUX6 = new Bus("ST4ALUResul-MUX6", v, 32, 5);
      this.ST4ALUResulMUX6.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4ALUResulMUX6);
      v = new Vector();
      v.add(new Point(980, 358));
      v.add(new Point(1040, 358));
      v.add(new Point(1040, 271));
      v.add(new Point(1050, 271));
      this.ST4DatoLeidoMUX6 = new Bus("ST4DatoLeido-MUX6", v, 32, 5);
      this.ST4DatoLeidoMUX6.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4DatoLeidoMUX6);
      v = new Vector();
      v.add(new Point(1005, 228));
      v.add(new Point(1005, 340));
      v.add(new Point(1050, 340));
      this.ST4OpInmediatoMUX5 = new Bus("ST4OpInmediato-MUX5", v, 4, 5);
      this.ST4OpInmediatoMUX5.rellenarEtapa(5);
      this.ST4OpInmediatoMUX5.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST4OpInmediatoMUX5);
      v = new Vector();
      v.add(new Point(1040, 350));
      v.add(new Point(1050, 350));
      this.ST4DatoLeidoMUX5 = new Bus("ST4DatoLeido-MUX5", v, 4, 5);
      this.ST4DatoLeidoMUX5.rellenarEtapa(5);
      this.ST4DatoLeidoMUX5.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST4DatoLeidoMUX5);
      v = new Vector();
      v.add(new Point(1090, 295));
      v.add(new Point(1010, 295));
      v.add(new Point(1010, 364));
      this.MUX6GenRegEst = new Bus("MUX6-GenRegEst", v, 32, 5);
      this.MUX6GenRegEst.rellenarEtapa(5);
      this.MUX6GenRegEst.rellenarEmpalma(true);
      this.vectorSignals.add(this.MUX6GenRegEst);
      v = new Vector();
      v.add(new Point(1021, 369));
      v.add(new Point(1050, 369));
      this.GenRegEstMUX5 = new Bus("GenRegEst-MUX5", v, 4, 5);
      this.GenRegEstMUX5.rellenarEtapa(5);
      this.vectorSignals.add(this.GenRegEstMUX5);
      v = new Vector();
      v.add(new Point(1010, 389));
      v.add(new Point(1010, 385));
      this.ST4TamanyoGenRegEst = new Bus("ST4Tamanyo-GenRegEst", v, 2, 5);
      this.ST4TamanyoGenRegEst.rellenarEtapa(5);
      this.ST4TamanyoGenRegEst.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST4TamanyoGenRegEst);
      v = new Vector();
      v.add(new Point(980, 448));
      v.add(new Point(1045, 448));
      v.add(new Point(1045, 375));
      v.add(new Point(1050, 375));
      this.ST4RegEstadoMUX5 = new Bus("ST4RegEstado-MUX5", v, 4, 5);
      this.ST4RegEstadoMUX5.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4RegEstadoMUX5);
      v = new Vector();
      v.add(new Point(1070, 350));
      v.add(new Point(1080, 350));
      v.add(new Point(1080, 520));
      v.add(new Point(360, 520));
      v.add(new Point(360, 455));
      this.MUX5RegEstado = new Bus("MUX5-RegEstado", v, 4, 5);
      this.MUX5RegEstado.rellenarEtapa(5);
      this.vectorSignals.add(this.MUX5RegEstado);
      v = new Vector();
      v.add(new Point(1070, 260));
      v.add(new Point(1090, 260));
      v.add(new Point(1090, 525));
      v.add(new Point(415, 525));
      v.add(new Point(415, 360));
      v.add(new Point(395, 360));
      v.add(new Point(395, 350));
      this.MUX6Registros = new Bus("MUX6-Registros", v, 32, 5);
      this.MUX6Registros.rellenarEtapa(5);
      this.vectorSignals.add(this.MUX6Registros);
      v = new Vector();
      v.add(new Point(1070, 418));
      v.add(new Point(1100, 418));
      v.add(new Point(1100, 530));
      v.add(new Point(410, 530));
      v.add(new Point(410, 435));
      v.add(new Point(392, 435));
      v.add(new Point(392, 425));
      this.MUX8RegPila = new Bus("MUX8RegPila", v, 32, 5);
      this.MUX8RegPila.rellenarEtapa(5);
      this.vectorSignals.add(this.MUX8RegPila);
      v = new Vector();
      v.add(new Point(980, 418));
      v.add(new Point(990, 418));
      this.ST4RegPilaREST = new Bus("ST4RegPilaREST", v, 32, 5);
      this.ST4RegPilaREST.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4RegPilaREST);
      v = new Vector();
      v.add(new Point(1025, 418));
      v.add(new Point(1050, 418));
      this.RESTMUX8 = new Bus("RESTMUX8", v, 32, 5);
      this.RESTMUX8.rellenarEtapa(5);
      this.vectorSignals.add(this.RESTMUX8);
      v = new Vector();
      v.add(new Point(1030, 308));
      v.add(new Point(1030, 405));
      v.add(new Point(1050, 405));
      this.ST4ALUResulMUX8 = new Bus("ST4ALUResulMUX8", v, 32, 5);
      this.ST4ALUResulMUX8.rellenarEtapa(5);
      this.ST4ALUResulMUX8.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST4ALUResulMUX8);
      v = new Vector();
      v.add(new Point(968, 65));
      v.add(new Point(968, 125));
      v.add(new Point(1100, 125));
      v.add(new Point(1100, 385));
      v.add(new Point(1060, 385));
      v.add(new Point(1060, 390));
      this.ControlMUX8 = new CSignal("ControlMUX8", v, 5);
      this.ControlMUX8.rellenarEtapa(5);
      this.ControlMUX8.rellenarEmpalma(true);
      this.vectorSignals.add(this.ControlMUX8);
      v = new Vector();
      v.add(new Point(980, 478));
      v.add(new Point(1110, 478));
      v.add(new Point(1110, 535));
      v.add(new Point(320, 535));
      v.add(new Point(320, 325));
      v.add(new Point(330, 325));
      this.ST4RegResulOpResul = new Bus("ST4RegResul-OpResul", v, 5, 5);
      this.ST4RegResulOpResul.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4RegResulOpResul);
      v = new Vector();
      v.add(new Point(997, 308));
      v.add(new Point(997, 120));
      v.add(new Point(1025, 120));
      v.add(new Point(1025, -5));
      v.add(new Point(205, -5));
      v.add(new Point(205, 90));
      v.add(new Point(195, 90));
      this.ST4ALUResulMUX7 = new Bus("ST4ALUResul-MUX7", v, 32, 5);
      this.ST4ALUResulMUX7.rellenarEtapa(5);
      this.ST4ALUResulMUX7.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST4ALUResulMUX7);
      v = new Vector();
      v.add(new Point(991, 358));
      v.add(new Point(991, 115));
      v.add(new Point(1020, 115));
      v.add(new Point(1020, 0));
      v.add(new Point(210, 0));
      v.add(new Point(210, 95));
      v.add(new Point(195, 95));
      this.ST4DatoLeidoMUX7 = new Bus("ST4DatoLeido-MUX7", v, 32, 5);
      this.ST4DatoLeidoMUX7.rellenarEtapa(5);
      this.ST4DatoLeidoMUX7.rellenarEmpalma(true);
      this.vectorSignals.add(this.ST4DatoLeidoMUX7);
      v = new Vector();
      v.add(new Point(215, 85));
      v.add(new Point(195, 85));
      this.PC4MUX7 = new Bus("PC4-MUX7", v, 32, 5);
      this.PC4MUX7.rellenarEtapa(5);
      this.PC4MUX7.rellenarEmpalma(true);
      this.vectorSignals.add(this.PC4MUX7);
      v = new Vector();
      v.add(new Point(175, 100));
      v.add(new Point(160, 100));
      this.MUX7MUX10 = new Bus("MUX7-MUX10", v, 32, 5);
      this.MUX7MUX10.rellenarEtapa(5);
      this.vectorSignals.add(this.MUX7MUX10);
      v = new Vector();
      v.add(new Point(140, 100));
      v.add(new Point(130, 100));
      v.add(new Point(130, 275));
      v.add(new Point(135, 275));
      this.MUX10PC = new Bus("MUX10-PC", v, 32, 5);
      this.MUX10PC.rellenarEtapa(5);
      this.vectorSignals.add(this.MUX10PC);
      v = new Vector();
      v.add(new Point(360, 100));
      v.add(new Point(360, -15));
      v.add(new Point(165, -15));
      v.add(new Point(165, 90));
      v.add(new Point(160, 90));
      this.UControlNPC = new Bus("UControl-MUX10", v, 32, 5);
      this.UControlNPC.rellenarEtapa(5);
      this.vectorSignals.add(this.UControlNPC);
      v = new Vector();
      v.add(new Point(370, 100));
      v.add(new Point(370, -19));
      v.add(new Point(150, -19));
      v.add(new Point(150, 70));
      this.UControlSelecMUX10 = new CSignal("UControlSelecMUX10", v, 5);
      this.UControlSelecMUX10.rellenarEtapa(5);
      this.UControlSelecMUX10.rellenarControl(true);
      this.vectorSignals.add(this.UControlSelecMUX10);
      v = new Vector();
      v.add(new Point(380, 100));
      v.add(new Point(380, -22));
      v.add(new Point(126, -22));
      v.add(new Point(126, 280));
      v.add(new Point(135, 280));
      this.bloqueoPC = new CSignal("bloqueoPC", v, 5);
      this.bloqueoPC.rellenarEtapa(5);
      this.bloqueoPC.rellenarControl(true);
      this.vectorSignals.add(this.bloqueoPC);
      v = new Vector();
      v.add(new Point(980, 388));
      v.add(new Point(1040, 388));
      v.add(new Point(1040, 500));
      v.add(new Point(425, 500));
      v.add(new Point(425, 365));
      v.add(new Point(360, 365));
      v.add(new Point(360, 350));
      this.ST4TamanyoRegistros = new Bus("ST4Tamanyo-BancoDeRegistros", v, 2, 5);
      this.ST4TamanyoRegistros.rellenarEtapa(5);
      this.vectorSignals.add(this.ST4TamanyoRegistros);
      v = new Vector();
      v.add(new Point(913, 65));
      v.add(new Point(913, 105));
      v.add(new Point(1060, 105));
      v.add(new Point(1060, 240));
      this.ControlMUX6 = new Bus("ControlMUX6", v, 3, 5);
      this.ControlMUX6.rellenarEtapa(5);
      this.ControlMUX6.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX6);
      v = new Vector();
      v.add(new Point(927, 65));
      v.add(new Point(927, 95));
      v.add(new Point(1080, 95));
      v.add(new Point(1080, 310));
      v.add(new Point(1060, 310));
      v.add(new Point(1060, 330));
      this.ControlMUX5 = new Bus("ControlMUX5", v, 2, 5);
      this.ControlMUX5.rellenarEtapa(5);
      this.ControlMUX5.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX5);
      v = new Vector();
      v.add(new Point(942, 65));
      v.add(new Point(942, 90));
      v.add(new Point(1030, 90));
      v.add(new Point(1030, -10));
      v.add(new Point(185, -10));
      v.add(new Point(185, 70));
      this.ControlMUX7 = new Bus("ControlMUX7", v, 2, 5);
      this.ControlMUX7.rellenarEtapa(5);
      this.ControlMUX7.rellenarControl(true);
      this.vectorSignals.add(this.ControlMUX7);
      v = new Vector();
      v.add(new Point(951, 65));
      v.add(new Point(951, 85));
      v.add(new Point(1105, 85));
      v.add(new Point(1105, 505));
      v.add(new Point(420, 505));
      v.add(new Point(420, 350));
      this.ControlEscribirRegistro = new CSignal("ControlEscribirRegistro", v, 5);
      this.ControlEscribirRegistro.rellenarEtapa(5);
      this.ControlEscribirRegistro.rellenarControl(true);
      this.vectorSignals.add(this.ControlEscribirRegistro);
      v = new Vector();
      v.add(new Point(957, 65));
      v.add(new Point(957, 80));
      v.add(new Point(1110, 80));
      v.add(new Point(1110, 510));
      v.add(new Point(327, 510));
      v.add(new Point(327, 445));
      v.add(new Point(330, 445));
      this.ControlEscribirRegEstado = new CSignal("ControlEscribirRegEstado", v, 5);
      this.ControlEscribirRegEstado.rellenarEtapa(5);
      this.ControlEscribirRegEstado.rellenarControl(true);
      this.vectorSignals.add(this.ControlEscribirRegEstado);
      v = new Vector();
      v.add(new Point(963, 65));
      v.add(new Point(963, 75));
      v.add(new Point(1115, 75));
      v.add(new Point(1115, 515));
      v.add(new Point(324, 515));
      v.add(new Point(324, 420));
      v.add(new Point(330, 420));
      this.ControlEscribirRegPila = new CSignal("ControlEscribirRegPila", v, 5);
      this.ControlEscribirRegPila.rellenarEtapa(5);
      this.ControlEscribirRegPila.rellenarControl(true);
      this.vectorSignals.add(this.ControlEscribirRegPila);
   }

   public Memoria obtenerMemoria() {
      return this.mem;
   }

   public Vector obtenerVectorRegistros() {
      return this.vectorRegistros;
   }

   public Vector obtenerVectorSignals() {
      return this.vectorSignals;
   }

   public Registro obtenerPC() {
      return this.pc;
   }

   public Registro obtenerRegPila() {
      return this.RegPila;
   }

   public Registro obtenerGPR(int indice) {
      return this.regs[indice];
   }

   public void dibujarExterior(Graphics2D g2) {
      g2.setPaint(Color.BLACK);
      g2.drawRect(600, 100, 200, 200);
      g2.drawString("Microprocesador IVY-1", 620, 200);
      g2.drawRect(450, 100, 100, 200);
      g2.drawString("Caché", 475, 200);
      g2.drawString("Instrucciones", 455, 215);
      g2.drawRect(600, 350, 200, 100);
      g2.drawString("Caché Datos", 650, 400);
      g2.drawRect(450, 350, 100, 100);
      g2.drawString("Controlador", 465, 400);
      g2.drawString("Bus", 490, 415);
      g2.drawRect(400, 75, 450, 400);
      g2.drawRect(399, 74, 452, 402);
      g2.drawRect(200, 75, 125, 400);
      g2.drawRect(199, 74, 127, 402);
      g2.drawString("Memoria", 230, 200);
      g2.drawString("Principal", 230, 230);
      Font f = g2.getFont();
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      g2.drawString("Esc", 674, 298);
      g2.drawString("Act", 692, 298);
      g2.drawString("Dir", 710, 298);
      g2.drawString("Dato", 725, 298);
      g2.drawString("Dir", 602, 213);
      g2.drawString("Dato", 602, 225);
      g2.setPaint(new Color(210, 210, 210));
      g2.drawLine(327, 400, 449, 400);
      g2.drawLine(327, 401, 449, 401);
      g2.drawLine(327, 402, 449, 402);
      g2.drawLine(499, 349, 499, 301);
      g2.drawLine(500, 349, 500, 301);
      g2.drawLine(501, 349, 501, 301);
      g2.drawLine(551, 400, 599, 400);
      g2.drawLine(551, 401, 599, 401);
      g2.drawLine(551, 402, 599, 402);
      Iterator it = this.vectorSignals.iterator();

      while (it.hasNext()) {
         ((Signal)it.next()).dibujarExterior(g2);
      }
   }

   public String obtenerDescripcionExterior(Point p) {
      return "";
   }

   public boolean clicEnMicroExterior(Point p) {
      return p.x >= 600 && p.x <= 800 && p.y >= 100 && p.y <= 300;
   }

   public void dibujar(Graphics2D g2, int desfaseHorizontal, int desfaseVertical) {
      Font f = g2.getFont();
      int tamanyo_anterior = f.getSize();
      g2.setPaint(Color.BLACK);
      int dH = desfaseHorizontal + 120;
      int dV = desfaseVertical + -30;
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      g2.drawRect(122 - dH, -25 - dV, 998, 665);
      if (this.verSignals) {
         this.dibujarSumadorFijo(g2, 165 - dH, 200 - dV, 4);
         this.dibujarMUX(g2, 175 - dH, 70 - dV);
         this.dibujarMUX(g2, 140 - dH, 70 - dV);
      }

      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      int x = 330 - dH;
      int y = 100 - dV;
      g2.drawRect(x, y, 100, 100);
      g2.drawString("Unidad de", x + 15, y + 30);
      g2.drawString("Control", x + 22, y + 45);
      x = 330 - dH;
      y = 250 - dV;
      g2.drawRect(x, y, 100, 100);
      g2.setFont(new Font(f.getFontName(), 1, 12));
      g2.drawString("Banco de", x + 2, y + 40);
      g2.drawString("Registros", x + 2, y + 55);
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      g2.drawString("R1", x + 9, y + 15);
      g2.drawString("R2", x + 25, y + 15);
      g2.drawString("DatoEscr", x + 2, y + 80);
      g2.drawString("Tamaño", x + 7, y + 98);
      g2.drawString("Resul", x + 50, y + 98);
      g2.drawString("Esc", x + 83, y + 98);
      g2.drawString("Dato1", x + 70, y + 40);
      g2.drawString("Dato2", x + 70, y + 70);
      this.dibujarAluH(g2, 650 - dH, 250 - dV);
      this.dibujarOp(g2, dH, dV);
      if (this.verSignals) {
         g2.drawRect(585 - dH, 330 - dV, 23, 20);
         g2.drawString("Shift", 586 - dH, 340 - dV);
         g2.drawString("   2", 587 - dH, 349 - dV);
         g2.drawRect(596 - dH, 360 - dV, 11, 12);
         g2.drawString("4", 598 - dH, 370 - dV);
         this.dibujarMUX(g2, 620 - dH, 240 - dV);
         this.dibujarMUX(g2, 620 - dH, 320 - dV);
         this.dibujarMUX(g2, 620 - dH, 423 - dV);
      }

      if (this.verSignals) {
         this.dibujarMUX(g2, 850 - dH, 240 - dV);
         this.dibujarMUX(g2, 850 - dH, 335 - dV);
         g2.drawRect(987 - dH, 364 - dV, 35, 20);
         g2.drawString("Genera", 988 - dH, 374 - dV);
         g2.drawString("RegEst", 988 - dH, 383 - dV);
      }

      g2.drawRect(630 - dH, 560 - dV, 270, 70);
      g2.drawString("Tamaño", 645 - dH, 575 - dV);
      if (!this.verDescodificador) {
         g2.drawString("Descodificador de la Memoria de Datos", 670 - dH, 605 - dV);
      }

      if (this.verSignals) {
         this.dibujarMUX(g2, 1050 - dH, 240 - dV);
         this.dibujarMUX(g2, 1050 - dH, 330 - dV);
         this.dibujarMUX(g2, 1050 - dH, 390 - dV);
         this.dibujarRestadorFijo(g2, 990 - dH, 410 - dV, 4);
      }

      this.dibujarRegistros(g2, desfaseHorizontal + 120, desfaseVertical + -30);
      this.dibujarSignals(g2, desfaseHorizontal + 120, desfaseVertical + -30);
      g2.setFont(new Font(f.getFontName(), f.getStyle(), tamanyo_anterior));
   }

   public void dibujarOp(Graphics2D g2, int desfaseHorizontal, int desfaseVertical) {
      int dH = desfaseHorizontal;
      int dV = desfaseVertical;
      String op = "";
      if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0000")) {
         op = "  ";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0001")) {
         op = "+";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0010")) {
         op = "-";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0011")) {
         op = "x";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0100")) {
         op = "x";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0101")) {
         op = "/";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0110")) {
         op = "/";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0111")) {
         op = "sl";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1000")) {
         op = "sr";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1001")) {
         op = "rl";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1010")) {
         op = "rr";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1011")) {
         op = "and";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1100")) {
         op = "or";
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1101")) {
         op = "not";
      }

      g2.setPaint(Color.lightGray);
      g2.fillRect(665 - dH, 310 - dV, 18, 18);
      g2.setFont(new Font(g2.getFont().getFontName(), g2.getFont().getStyle(), 10));
      g2.setPaint(Color.black);
      g2.drawString("(" + op + ")", 665 - dH, 325 - dV);
   }

   public void dibujarRegistros(Graphics2D g2, int desfaseHorizontal, int desfaseVertical) {
      int dH = desfaseHorizontal;
      int dV = desfaseVertical;
      if (this.etapaFrita[0]) {
         g2.setPaint(Color.RED);
      } else if (this.etapaParada[0]) {
         g2.setPaint(Color.YELLOW);
      } else {
         g2.setPaint(Color.LIGHT_GRAY);
      }

      g2.fillRect(225 - dH, 5 - dV, 85, 485);
      g2.setPaint(Color.BLACK);
      g2.drawRect(225 - dH, 5 - dV, 85, 485);
      if (this.etapaFrita[1]) {
         g2.setPaint(Color.RED);
      } else if (this.etapaParada[1]) {
         g2.setPaint(Color.YELLOW);
      } else {
         g2.setPaint(Color.LIGHT_GRAY);
      }

      g2.fillRect(460 - dH, 5 - dV, 85, 485);
      g2.setPaint(Color.BLACK);
      g2.drawRect(460 - dH, 5 - dV, 85, 485);
      if (this.etapaFrita[2]) {
         g2.setPaint(Color.RED);
      } else if (this.etapaParada[2]) {
         g2.setPaint(Color.YELLOW);
      } else {
         g2.setPaint(Color.LIGHT_GRAY);
      }

      g2.fillRect(700 - dH, 5 - dV, 85, 485);
      g2.setPaint(Color.BLACK);
      g2.drawRect(700 - dH, 5 - dV, 85, 485);
      if (this.etapaFrita[3]) {
         g2.setPaint(Color.RED);
      } else if (this.etapaParada[3]) {
         g2.setPaint(Color.YELLOW);
      } else {
         g2.setPaint(Color.LIGHT_GRAY);
      }

      g2.fillRect(900 - dH, 5 - dV, 85, 485);
      g2.setPaint(Color.BLACK);
      g2.drawRect(900 - dH, 5 - dV, 85, 485);
      g2.setPaint(Color.BLACK);

      for (Registro r : this.vectorRegistros) {
         if ((
               this.verDescodificador
                  || !r.obtenerNombre().equals("busDato2")
                     && !r.obtenerNombre().equals("busDato2M")
                     && !r.obtenerNombre().equals("busDireccion2")
                     && !r.obtenerNombre().equals("busDireccion2M")
                     && !r.obtenerNombre().equals("bytesAct")
            )
            && (
               !r.nombre.substring(0, 2).equals("ST")
                  || r.nombre.substring(0, 2).equals("ST") && this.verRegEtapa[Integer.parseInt(r.nombre.substring(2, 3)) - 1]
            )) {
            r.dibujar(g2, dH, dV);
         }
      }

      this.corregirRegEtapa(g2, desfaseHorizontal, desfaseVertical);
   }

   public void dibujarSignals(Graphics2D g2, int desfaseHorizontal, int desfaseVertical) {
      int dH = desfaseHorizontal;
      int dV = desfaseVertical;
      if (this.verSignals) {
         for (Signal s : this.vectorSignals) {
            if (this.verSignalEtapa[s.obtenerEtapa() - 1]) {
               s.dibujar(g2, dH, dV);
            }
         }
      }

      this.corregirRegEtapa(g2, desfaseHorizontal, desfaseVertical);
   }

   public void corregirRegEtapa(Graphics2D g2, int desfaseHorizontal, int desfaseVertical) {
      int dH = desfaseHorizontal;
      int dV = desfaseVertical;
      Font f = g2.getFont();
      g2.setFont(new Font(f.getFontName(), f.getStyle(), 10));
      int des = 1;
      if (!this.verRegEtapa[0]) {
         if (this.etapaFrita[0]) {
            g2.setPaint(Color.RED);
         } else if (this.etapaParada[0]) {
            g2.setPaint(Color.YELLOW);
         } else {
            g2.setPaint(Color.LIGHT_GRAY);
         }

         g2.fillRect(225 - dH + des, 5 - dV + des, 85 - des, 485 - des);
         g2.setPaint(Color.BLACK);
         g2.drawString("Registro\nEtapa\n1", 230 - dH, 200 - dV);
      }

      if (!this.verRegEtapa[1]) {
         if (this.etapaFrita[1]) {
            g2.setPaint(Color.RED);
         } else if (this.etapaParada[1]) {
            g2.setPaint(Color.YELLOW);
         } else {
            g2.setPaint(Color.LIGHT_GRAY);
         }

         g2.fillRect(460 - dH + des, 5 - dV + des, 85 - des, 485 - des);
         g2.setPaint(Color.BLACK);
         g2.drawString("Registro\nEtapa\n2", 465 - dH, 200 - dV);
      }

      if (!this.verRegEtapa[2]) {
         if (this.etapaFrita[2]) {
            g2.setPaint(Color.RED);
         } else if (this.etapaParada[2]) {
            g2.setPaint(Color.YELLOW);
         } else {
            g2.setPaint(Color.LIGHT_GRAY);
         }

         g2.fillRect(700 - dH + des, 5 - dV + des, 85 - des, 485 - des);
         g2.setPaint(Color.BLACK);
         g2.drawString("Registro\nEtapa\n3", 705 - dH, 200 - dV);
      }

      if (!this.verRegEtapa[3]) {
         if (this.etapaFrita[3]) {
            g2.setPaint(Color.RED);
         } else if (this.etapaParada[3]) {
            g2.setPaint(Color.YELLOW);
         } else {
            g2.setPaint(Color.LIGHT_GRAY);
         }

         g2.fillRect(900 - dH + des, 5 - dV + des, 85 - des, 485 - des);
         g2.setPaint(Color.BLACK);
         g2.drawString("Registro\nEtapa\n4", 905 - dH, 200 - dV);
      }
   }

   private void dibujarAluV(Graphics2D g2, int x, int y) {
      Polygon p = new Polygon();
      p.addPoint(x, y);
      p.addPoint(x + 30, y);
      p.addPoint(x + 50, y + 20);
      p.addPoint(x + 80, y + 20);
      p.addPoint(x + 100, y);
      p.addPoint(x + 130, y);
      p.addPoint(x + 95, y + 40);
      p.addPoint(x + 35, y + 40);
      p.addPoint(x, y);
      g2.drawPolygon(p);
      g2.drawString("ALU", x + 54, y + 35);
   }

   private void dibujarSumador(Graphics2D g2, int x, int y) {
      int x2 = y;
      int y2 = x;
      x = x2;
      y = y2;
      Polygon p = new Polygon();
      p.addPoint(y, x);
      p.addPoint(y, x + 30);
      p.addPoint(y + 10, x + 40);
      p.addPoint(y + 10, x + 70);
      p.addPoint(y, x + 80);
      p.addPoint(y, x + 110);
      p.addPoint(y + 40, x + 75);
      p.addPoint(y + 40, x + 35);
      p.addPoint(y, x);
      g2.drawPolygon(p);
      g2.drawString("ADD", y + 13, x + 60);
   }

   private void dibujarSumadorFijo(Graphics2D g2, int x, int y, int magnitud) {
      g2.drawRect(x, y, 45, 45);
      g2.drawString("ADD +" + magnitud, x + 4, y + 27);
   }

   private void dibujarRestadorFijo(Graphics2D g2, int x, int y, int magnitud) {
      g2.drawRect(x, y, 35, 18);
      g2.drawString("SUB-" + magnitud, x + 2, y + 12);
   }

   private void dibujarAluH(Graphics2D g2, int x, int y) {
      int x2 = y;
      int y2 = x;
      x = x2;
      y = y2;
      Polygon p = new Polygon();
      p.addPoint(y, x);
      p.addPoint(y, x + 30);
      p.addPoint(y + 10, x + 40);
      p.addPoint(y + 10, x + 70);
      p.addPoint(y, x + 80);
      p.addPoint(y, x + 110);
      p.addPoint(y + 40, x + 75);
      p.addPoint(y + 40, x + 35);
      p.addPoint(y, x);
      g2.drawPolygon(p);
      g2.drawString("ALU", y + 13, x + 60);
   }

   private void dibujarMUX(Graphics2D g2, int x, int y) {
      g2.drawRect(x, y, 20, 50);
      g2.drawString("M", x + 5, y + 20);
      g2.drawString("U", x + 6, y + 32);
      g2.drawString("X", x + 6, y + 44);
   }

   public boolean estaEnPosicion(Point p, int x, int y, int anch, int alt) {
      return p.getX() >= x && p.getX() <= x + anch && p.getY() >= y && p.getY() <= y + alt;
   }

   public String obtenerDescripcion(Point p, int desfaseHorizontal, int desfaseVertical) {
      int dH = desfaseHorizontal;
      int dV = desfaseVertical;
      String descrip = "";
      if (this.estaEnPosicion(p, 330 - dH, 100 - dV, 100, 100)) {
         descrip = "La Unidad de Control es la encargada de descodificar cada instrucción, y controlar su ejecución.";
      } else if (this.estaEnPosicion(p, 330 - dH, 250 - dV, 100, 100)) {
         descrip = "En este bloque están colocados todos los registros de propósito general.";
      } else if (this.estaEnPosicion(p, 650 - dH, 250 - dV, 40, 130)) {
         descrip = "La ALU (unidad aritmético-lógica) es la encargada de ejecutar cada una de las operaciones aritméticas o lógicas admitidas en la arquitectura IVY (suma, resta, multiplicación, ...).";
      } else if (this.estaEnPosicion(p, 585 - dH, 330 - dV, 25, 20)) {
         descrip = "Este bloque desplaza la entrada dos bits hacia la izquierda. Esto sirve para ejecutar más eficientemente las instrucciones de salto.";
      } else if (this.estaEnPosicion(p, 620 - dH, 240 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el primer operando de entrada de la ALU.";
      } else if (this.estaEnPosicion(p, 620 - dH, 320 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el segundo operando de entrada de la ALU.";
      } else if (this.estaEnPosicion(p, 620 - dH, 423 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el valor del registro de estado propagado: o bien el generado por la ALU, o bien el que había anteriormente.";
      } else if (this.estaEnPosicion(p, 850 - dH, 240 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el valor correcto para el bus de direcciones.";
      } else if (this.estaEnPosicion(p, 850 - dH, 335 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el valor correcto para el bus de datos, en una operación de escritura en la memoria.";
      } else if (this.estaEnPosicion(p, 987 - dH, 364 - dV, 35, 20)) {
         descrip = "Este pequeño bloque genera un valor del registro de estado correcto para un valor de entrada. El valor generado siempre posee bits de acarreo y overflow con valor cero.";
      } else if (this.estaEnPosicion(p, 1050 - dH, 330 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el nuevo valor del Registro de Estado.";
      } else if (this.estaEnPosicion(p, 1050 - dH, 240 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el valor a escribir en un registro de propósito general.";
      } else if (this.estaEnPosicion(p, 1050 - dH, 390 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el nuevo valor del Registro de Pila.";
      } else if (this.estaEnPosicion(p, 175 - dH, 70 - dV, 20, 50)) {
         descrip = "Este multiplexor permite seleccionar el valor con el que se debe reescribir el Registro Contador de Programa.";
      } else if (this.estaEnPosicion(p, 140 - dH, 70 - dV, 20, 50)) {
         descrip = "Este multiplexor adicional permite seleccionar el nuevo valor del Contador de Programa entre el valor seleccionado por el multiplexor anterior, y un valor proporcionado por la unidad de control.";
      } else if (this.estaEnPosicion(p, 165 - dH, 200 - dV, 45, 45)) {
         descrip = "Este sumador calcula la dirección de la instrucción siguiente a la instrucción actual.";
      } else if (this.estaEnPosicion(p, 990 - dH, 410 - dV, 35, 18)) {
         descrip = "Este bloque resta cuatro unidades a la entrada. Se utiliza en las instrucciones de salto a subrutina, para calcular la nueva dirección del puntero de pila.";
      } else {
         Iterator it = this.vectorRegistros.iterator();
         Registro r = (Registro)it.next();

         while (it.hasNext() && !r.estaEnPosicion(p, dH, dV)) {
            r = (Registro)it.next();
         }

         if (r.estaEnPosicion(p, dH, dV)) {
            descrip = r.obtenerDescripcion();
         } else {
            it = this.vectorSignals.iterator();
            Signal s = (Signal)it.next();

            while (it.hasNext() && !s.estaEnPosicion(p, dH, dV)) {
               s = (Signal)it.next();
            }

            if (s.estaEnPosicion(p, dH, dV)) {
               descrip = s.obtenerDescripcion();
            }
         }
      }

      return descrip;
   }

   public void verSignals(boolean b) {
      this.verSignals = b;
   }

   public boolean obtenerVerSignals() {
      return this.verSignals;
   }

   public void verDescodificador(boolean b) {
      this.verDescodificador = b;
   }

   public boolean obtenerVerDescodificador() {
      return this.verDescodificador;
   }

   public void verRegEtapa(int etapa, boolean b) {
      this.verRegEtapa[etapa - 1] = b;
   }

   public boolean obtenerVerRegEtapa(int etapa) {
      return this.verRegEtapa[etapa - 1];
   }

   public void verSignalEtapa(int etapa, boolean b) {
      this.verSignalEtapa[etapa - 1] = b;
   }

   public boolean obtenerVerSignalEtapa(int etapa) {
      return this.verSignalEtapa[etapa - 1];
   }

   public void asignarMemoria(Memoria m) {
      this.mem = m;
   }

   public void interpretarCadena(String cadena, Component c) {
      Registro dir = Registro.regDec(32, 0);
      Vector vectLog = new Vector();
      int numlinea = 0;
      String instructs = "";
      int indi = cadena.indexOf("\n");
      String linea;
      if (indi == -1) {
         linea = cadena;
         cadena = "";
      } else {
         linea = cadena.substring(0, indi);
         cadena = cadena.substring(indi + 1);
      }

      while (!linea.equals("")) {
         if (!linea.substring(0, 1).equals("#")) {
            if (linea.length() < 4) {
               vectLog.add("Linea " + numlinea + ". Instrucción no reconocida, demasiado corta.");
            } else if (linea.substring(0, 4).equals("MEM ")) {
               try {
                  Registro nuevaDir = new Registro(32);
                  nuevaDir.rellenarConDecimalString(linea.substring(4));
                  if (Registro.resto(nuevaDir, Registro.regDec(32, 4)).valorEnDecimal() == 0) {
                     dir = nuevaDir;
                  } else {
                     vectLog.add("Linea " + numlinea + ". Mnemónico MEM con argumento no divisible por 4.");
                  }
               } catch (Exception e) {
                  vectLog.add("Linea " + numlinea + ". Mnemónico MEM con argumento no válido.");
               }
            } else {
               try {
                  Instruccion inst = new Instruccion(linea);
                  if (inst.identificador.equals("")) {
                     vectLog.add("Linea " + numlinea + ". No se ha podido interpretar la instrucción.");
                  } else if (!inst.cod_error.equals("")) {
                     vectLog.add("Linea " + numlinea + " [" + linea + "]. " + inst.cod_error);
                  } else {
                     instructs = instructs
                        + "\nInstruccion: "
                        + inst.idprincipal
                        + "\nTamaño: "
                        + inst.tamanyo
                        + "\narg1: "
                        + inst.arg1
                        + "\narg2: "
                        + inst.arg2
                        + "\narg3: "
                        + inst.arg3;
                     this.mem.enviarByte(Registro.suma(dir, Registro.regDec(32, 0)), inst.palabra.segmento(0, 7));
                     this.mem.enviarByte(Registro.suma(dir, Registro.regDec(32, 1)), inst.palabra.segmento(8, 15));
                     this.mem.enviarByte(Registro.suma(dir, Registro.regDec(32, 2)), inst.palabra.segmento(16, 23));
                     this.mem.enviarByte(Registro.suma(dir, Registro.regDec(32, 3)), inst.palabra.segmento(24, 31));
                  }
               } catch (Exception exc) {
                  vectLog.add("Linea " + numlinea + ". Ha habido un error grave en la interpretación.");
               }

               dir = Registro.suma(dir, Registro.regDec(32, 4));
            }
         }

         numlinea++;
         if (cadena.equals("")) {
            linea = "";
         } else {
            indi = cadena.indexOf("\n");
            if (indi == -1) {
               linea = cadena;
               cadena = "";
            } else {
               linea = cadena.substring(0, indi);
               cadena = cadena.substring(indi + 1);
            }
         }
      }

      Iterator it = vectLog.iterator();
      String errores = "";

      while (it.hasNext()) {
         errores = errores + "\n" + it.next().toString();
      }

      if (!errores.equals("")) {
         errores = "Errores de interpretación: " + errores;
         JOptionPane.showMessageDialog(c, errores);
      }
   }

   public static int cuantosMicrosQuedanAntes() {
      return numCiclosAnteriores;
   }

   public static Microprocesador cargarMicroAnterior() {
      Microprocesador micro = null;
      if (numCiclosAnteriores >= 1) {
         File f = new File("_FichTemp" + numeroMicroActual);

         try {
            ObjectInputStream s = new ObjectInputStream(new FileInputStream(f));
            micro = (Microprocesador)s.readObject();
            f.delete();
            numeroMicroActual--;
            numCiclosAnteriores--;
         } catch (Exception e) {
            System.out.println("No he podido abrir el fichero temporal.");
            e.printStackTrace(System.out);
         }
      } else {
         System.out.println("Algún bárbaro ha intentado acceder a un ciclo anterior al primero ejecutado.");
      }

      return micro;
   }

   public static void guardarMicro(Microprocesador micro) {
      numeroMicroActual++;
      if (numCiclosAnteriores >= 50) {
         File fviejo = new File("_FichTemp" + (numeroMicroActual - 50));
         fviejo.delete();
      } else {
         numCiclosAnteriores++;
      }

      File fnuevo = new File("_FichTemp" + numeroMicroActual);

      try {
         fnuevo.createNewFile();
         fnuevo.deleteOnExit();
         ObjectOutputStream s = new ObjectOutputStream(new FileOutputStream(fnuevo));
         s.writeObject(micro);
      } catch (Exception e) {
         System.out.println("Error, no se ha podido crear el fichero temporal para almacenar el fichero.");
         e.printStackTrace(System.out);
      }
   }

   public void ejecutarCiclo() {
      if (this.pc.segmento(30, 31).valorEnDecimal() != 0) {
         JOptionPane.showMessageDialog(null, "El contador de programa no posee un valor múltiplo de 4");
      } else {
         guardarMicro(this);
         this.sucesos = "";
         if (this.tipo == 1) {
            this.desactivarSignals();
            this.desactivarImportantes();
            this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 1));
            if (this.etapa == 0 || this.etapa == 5) {
               this.inst5 = null;
               this.inst1 = this.ejecutarEtapa1();
               System.out.println(this.inst1.obtenerMnemonico());
               this.etapa = 1;
            } else if (this.etapa == 1) {
               this.inst2 = this.inst1;
               this.inst1 = null;
               this.ejecutarEtapa2(this.inst2);
               this.etapa = 2;
            } else if (this.etapa == 2) {
               this.inst3 = this.inst2;
               this.inst2 = null;
               this.ejecutarEtapa3(this.inst3);
               this.etapa = 3;
            } else if (this.etapa == 3) {
               this.inst4 = this.inst3;
               this.inst3 = null;
               this.ejecutarEtapa4(this.inst4);
               this.etapa = 4;
            } else if (this.etapa == 4) {
               this.inst5 = this.inst4;
               this.inst4 = null;
               this.ejecutarEtapa5(this.inst5);
               this.etapa = 5;
            }
         } else if (this.tipo == 0) {
            this.desactivarSignals();
            this.desactivarImportantes();
            this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 1));
            this.inst1 = this.ejecutarEtapa1();
            this.inst2 = this.inst1;
            this.inst3 = this.inst2;
            this.inst4 = this.inst3;
            this.inst5 = this.inst4;
            this.ejecutarEtapa2(this.inst2);
            this.ejecutarEtapa3(this.inst3);
            this.ejecutarEtapa4(this.inst4);
            this.ejecutarEtapa5(this.inst5);
         } else if (this.tipo == 2) {
            this.desactivarSignals();
            this.desactivarImportantes();
            this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 1));
            if (this.inst5 != null) {
               this.coloresActivada.add(this.inst5.micolorActivada);
               this.coloresDesactivada.add(this.inst5.micolorDesactivada);
            }

            this.inst5 = this.inst4;
            this.ejecutarEtapa5(this.inst5);
            this.inst4 = this.inst3;
            this.ejecutarEtapa4(this.inst4);
            this.inst3 = this.inst2;
            this.ejecutarEtapa3(this.inst3);
            this.inst2 = this.inst1;
            this.ejecutarEtapa2(this.inst2);
            this.inst1 = this.ejecutarEtapa1();
            this.inst1.micolorActivada = (Color)this.coloresActivada.firstElement();
            this.coloresActivada.removeElementAt(0);
            this.inst1.micolorDesactivada = (Color)this.coloresDesactivada.firstElement();
            this.coloresDesactivada.removeElementAt(0);
            this.desplazarColores();
         } else if (this.tipo == 3) {
            boolean[] flush = new boolean[4];
            this.desactivarSignals();
            this.desactivarImportantes();

            for (int i = 0; i < 4; i++) {
               this.etapaFrita[i] = false;
               this.etapaParada[i] = false;
            }

            if (this.inst3 != null && this.inst3.saltamos) {
               this.etapaParada[0] = true;
            }

            if (this.inst4 != null && this.inst4.saltamos) {
               this.etapaParada[0] = true;
            }

            if (this.dependencia(this.inst1, this.inst2)) {
               this.etapaParada[1] = true;
               this.etapaParada[0] = true;
               flush[1] = true;
            }

            if (this.dependencia(this.inst1, this.inst3)) {
               this.etapaParada[1] = true;
               this.etapaParada[0] = true;
               flush[1] = true;
               if (this.inst2 != null && !this.coloresActivada.contains(this.inst2.micolorActivada)) {
               }
            }

            if (this.dependencia(this.inst1, this.inst4)) {
               this.etapaParada[1] = true;
               this.etapaParada[0] = true;
               flush[1] = true;
               if (this.inst2 != null && !this.coloresActivada.contains(this.inst2.micolorActivada)) {
               }
            }

            if (this.inst1 != null && this.inst2 != null) {
               if (this.inst1.tocaPila && this.inst2.tocaPila) {
                  this.etapaParada[1] = true;
                  this.etapaParada[0] = true;
                  flush[1] = true;
                  this.sucesos = this.sucesos
                     + "Dependencia detectada: Dos instrucciones ("
                     + this.inst1.identificadorTotal
                     + ", "
                     + this.inst2.identificadorTotal
                     + ") manipulan el registro de pila. Pipeline bloqueado."
                     + "\n";
               }

               if (this.inst1.leeRegEstado && this.inst2.escribeRegEstado) {
                  this.etapaParada[1] = true;
                  this.etapaParada[0] = true;
                  flush[1] = true;
                  this.sucesos = this.sucesos
                     + "Dependencia detectada: Una instrucción ("
                     + this.inst1.identificadorTotal
                     + ") lee el registro de estado, y otra lo escribe ("
                     + this.inst2.identificadorTotal
                     + "). Pipeline bloqueado."
                     + "\n";
               }
            }

            if (this.inst1 != null && this.inst3 != null) {
               if (this.inst1.tocaPila && this.inst3.tocaPila) {
                  this.etapaParada[1] = true;
                  this.etapaParada[0] = true;
                  flush[1] = true;
                  this.sucesos = this.sucesos
                     + "Dependencia detectada: Dos instrucciones ("
                     + this.inst1.identificadorTotal
                     + ", "
                     + this.inst3.identificadorTotal
                     + ") manipulan el registro de pila. Pipeline bloqueado."
                     + "\n";
               }

               if (this.inst1.leeRegEstado && this.inst3.escribeRegEstado) {
                  this.etapaParada[1] = true;
                  this.etapaParada[0] = true;
                  flush[1] = true;
                  this.sucesos = this.sucesos
                     + "Dependencia detectada: Una instrucción ("
                     + this.inst1.identificadorTotal
                     + ") lee el registro de estado, y otra lo escribe ("
                     + this.inst3.identificadorTotal
                     + "). Pipeline bloqueado."
                     + "\n";
               }
            }

            if (this.inst1 != null && this.inst4 != null) {
               if (this.inst1.tocaPila && this.inst4.tocaPila) {
                  this.etapaParada[1] = true;
                  this.etapaParada[0] = true;
                  flush[1] = true;
                  this.sucesos = this.sucesos
                     + "Dependencia detectada: Dos instrucciones ("
                     + this.inst1.identificadorTotal
                     + ", "
                     + this.inst4.identificadorTotal
                     + ") manipulan el registro de pila. Pipeline bloqueado."
                     + "\n";
               }

               if (this.inst1.leeRegEstado && this.inst4.escribeRegEstado) {
                  this.etapaParada[1] = true;
                  this.etapaParada[0] = true;
                  flush[1] = true;
                  this.sucesos = this.sucesos
                     + "Dependencia detectada: Una instrucción ("
                     + this.inst1.identificadorTotal
                     + ") lee el registro de estado, y otra lo escribe ("
                     + this.inst4.identificadorTotal
                     + "). Pipeline bloqueado."
                     + "\n";
               }
            }

            if (this.inst4 != null) {
               if (this.etapaParada[0] && !this.inst4.saltamos) {
                  this.bloqueoPC.rellenarValor(Registro.regDec(1, 1));
               } else {
                  this.bloqueoPC.rellenarValor(Registro.regDec(1, 0));
               }
            } else if (this.etapaParada[0]) {
               this.bloqueoPC.rellenarValor(Registro.regDec(1, 1));
            } else {
               this.bloqueoPC.rellenarValor(Registro.regDec(1, 0));
            }

            this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 1));
            if (this.inst4 != null && this.inst4.escribimosMemoria) {
               if (this.inst3 != null && this.palabraEscritaUControl.obtenerValor().valorEnBinario().equals(this.inst3.miDireccion.valorEnBinario())) {
                  flush[3] = true;
                  flush[2] = true;
                  flush[1] = true;
                  flush[0] = true;
                  this.UControlNPC.rellenarValor(this.inst3.miDireccion);
                  this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 0));
                  this.etapaParada[2] = false;
                  this.etapaParada[1] = false;
                  this.etapaParada[0] = false;
                  this.bloqueoPC.rellenarValor(Registro.regDec(1, 0));
                  this.sucesos = this.sucesos
                     + "Se ha escrito en una posición de la memoria ocupada por una instrucción en curso("
                     + this.inst3.identificadorTotal
                     + "). Pipeline reiniciado."
                     + "\n";
               }

               if (this.inst2 != null && this.palabraEscritaUControl.obtenerValor().valorEnBinario().equals(this.inst2.miDireccion.valorEnBinario())) {
                  flush[2] = true;
                  flush[1] = true;
                  flush[0] = true;
                  this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 0));
                  this.etapaParada[1] = false;
                  this.etapaParada[0] = false;
                  this.bloqueoPC.rellenarValor(Registro.regDec(1, 0));
                  this.sucesos = this.sucesos
                     + "Se ha escrito en una posición de la memoria ocupada por una instrucción en curso("
                     + this.inst2.identificadorTotal
                     + "). Pipeline reiniciado."
                     + "\n";
               }

               if (this.inst1 != null && this.palabraEscritaUControl.obtenerValor().valorEnBinario().equals(this.inst1.miDireccion.valorEnBinario())) {
                  flush[1] = true;
                  flush[0] = true;
                  this.UControlNPC.rellenarValor(this.inst1.miDireccion);
                  this.UControlSelecMUX10.rellenarValor(Registro.regDec(1, 0));
                  this.etapaParada[0] = false;
                  this.bloqueoPC.rellenarValor(Registro.regDec(1, 0));
                  this.sucesos = this.sucesos
                     + "Se ha escrito en una posición de la memoria ocupada por una instrucción en curso("
                     + this.inst1.identificadorTotal
                     + "). Pipeline reiniciado."
                     + "\n";
               }
            }

            this.inst5 = this.inst4;
            this.ejecutarEtapa5(this.inst5);
            if (!this.etapaParada[3]) {
               this.inst4 = this.inst3;
            }

            this.ejecutarEtapa4(this.inst4);
            if (!this.etapaParada[2]) {
               this.inst3 = this.inst2;
            }

            this.ejecutarEtapa3(this.inst3);
            if (!this.etapaParada[1]) {
               this.inst2 = this.inst1;
            }

            this.ejecutarEtapa2(this.inst2);
            if (this.etapaParada[0]) {
               this.ejecutarEtapa1();
            } else {
               this.inst1 = this.ejecutarEtapa1();
               int ind = 0;
               boolean b = true;

               while (ind < 5 && b) {
                  b = false;
                  if (this.inst2 != null && this.inst2.micolorActivada.equals(this.colorActivada[ind])) {
                     b = true;
                  }

                  if (this.inst3 != null && this.inst3.micolorActivada.equals(this.colorActivada[ind])) {
                     b = true;
                  }

                  if (this.inst4 != null && this.inst4.micolorActivada.equals(this.colorActivada[ind])) {
                     b = true;
                  }

                  if (this.inst5 != null && this.inst5.micolorActivada.equals(this.colorActivada[ind])) {
                     b = true;
                  }

                  if (b) {
                     ind++;
                  }
               }

               this.inst1.micolorActivada = this.colorActivada[ind];
               this.inst1.micolorDesactivada = this.colorDesactivada[ind];
            }

            if (flush[0]) {
               this.freirEtapa1();
               this.inst1 = null;
               this.desactivarEtapa(1);
               this.desactivarImportantesEtapa(1);
            }

            if (flush[1]) {
               this.freirEtapa2();
               this.inst2 = null;
               this.desactivarEtapa(2);
               this.desactivarImportantesEtapa(2);
            }

            if (flush[2]) {
               this.freirEtapa3();
               this.inst3 = null;
               this.desactivarEtapa(3);
               this.desactivarImportantesEtapa(3);
            }

            if (flush[3]) {
               this.freirEtapa4();
               this.inst4 = null;
               this.desactivarEtapa(4);
               this.desactivarImportantesEtapa(4);
            }

            if (this.inst3 != null && this.inst3.saltamos) {
               this.freirEtapa1();
               this.freirEtapa2();
               this.inst2 = null;
               this.inst1 = null;
               this.desactivarEtapa(1);
               this.desactivarEtapa(2);
               this.desactivarImportantesEtapa(1);
               this.desactivarImportantesEtapa(2);
               this.sucesos = this.sucesos + "Se va a producir un salto. Pipeline reiniciado.\n";
            }

            this.desplazarColores();
         }
      }
   }

   private boolean dependencia(Instruccion i1, Instruccion i2) {
      if (i1 != null && i2 != null) {
         if (!i2.argEsc.equals("") && (!i1.argLec1.equals("") || !i1.argLec2.equals(""))) {
            if (!i2.argEsc.equals(i1.argLec1) && !i2.argEsc.equals(i1.argLec2)) {
               return false;
            }

            this.sucesos = this.sucesos
               + "Se ha localizado una dependencia de datos: "
               + i2.identificadorTotal
               + "<->"
               + i1.identificadorTotal
               + ". Pipeline bloqueado.\n";
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void desplazarColores() {
      for (Registro r : this.vectorRegistros) {
         if (r.obtenerEtapa() == 1) {
            if (this.inst1 != null) {
               r.rellenarColorImportante(this.inst1.micolorActivada);
               r.rellenarColorActivado(this.inst1.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 2) {
            if (this.inst2 != null) {
               r.rellenarColorImportante(this.inst2.micolorActivada);
               r.rellenarColorActivado(this.inst2.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 3) {
            if (this.inst3 != null) {
               r.rellenarColorImportante(this.inst3.micolorActivada);
               r.rellenarColorActivado(this.inst3.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 4) {
            if (this.inst4 != null) {
               r.rellenarColorImportante(this.inst4.micolorActivada);
               r.rellenarColorActivado(this.inst4.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 5 && this.inst5 != null) {
            r.rellenarColorImportante(this.inst5.micolorActivada);
            r.rellenarColorActivado(this.inst5.micolorDesactivada);
         }
      }

      for (Signal r : this.vectorSignals) {
         if (r.obtenerEtapa() == 1) {
            if (this.inst1 != null) {
               r.rellenarColorImportante(this.inst1.micolorActivada);
               r.rellenarColorActivado(this.inst1.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 2) {
            if (this.inst2 != null) {
               r.rellenarColorImportante(this.inst2.micolorActivada);
               r.rellenarColorActivado(this.inst2.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 3) {
            if (this.inst3 != null) {
               r.rellenarColorImportante(this.inst3.micolorActivada);
               r.rellenarColorActivado(this.inst3.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 4) {
            if (this.inst4 != null) {
               r.rellenarColorImportante(this.inst4.micolorActivada);
               r.rellenarColorActivado(this.inst4.micolorDesactivada);
            }
         } else if (r.obtenerEtapa() == 5 && this.inst5 != null) {
            r.rellenarColorImportante(this.inst5.micolorActivada);
            r.rellenarColorActivado(this.inst5.micolorDesactivada);
         }
      }
   }

   private Instruccion ejecutarEtapa1() {
      if (this.tipo != 2 && this.tipo != 3) {
         this.PCDireccion.rellenarValor(this.pc);
         this.PCSumador.rellenarValor(this.pc);
         this.busDireccion.copiar(this.pc);
         this.busDirecciones.rellenarValor(this.busDireccion);
      } else {
         this.busDireccion.copiar(this.PCDireccion.obtenerValor());
         this.busDirecciones.rellenarValor(this.busDireccion);
      }

      Registro byte0 = new Registro(32);
      new Registro(32);
      new Registro(32);
      new Registro(32);
      byte0.copiar(this.busDireccion);
      Registro aux = new Registro(32);
      aux.rellenarConDecimal(1);
      byte0.copiar(this.busDireccion);
      Registro byte1 = Registro.suma(byte0, aux);
      Registro byte2 = Registro.suma(byte1, aux);
      Registro byte3 = Registro.suma(byte2, aux);
      this.busDatos
         .rellenarValor(
            this.mem.leerByte(byte0).concatenarCon(this.mem.leerByte(byte1).concatenarCon(this.mem.leerByte(byte2).concatenarCon(this.mem.leerByte(byte3))))
         );
      this.busDato.copiar(this.busDatos.obtenerValor());
      this.DatoInstruc.rellenarValor(this.busDato);
      aux.rellenarConDecimal(4);
      this.SumadorST1PC.rellenarValor(Registro.suma(this.PCSumador.obtenerValor(), aux));
      if (!this.etapaParada[0]) {
         this.ST1PC.copiar(this.SumadorST1PC.obtenerValor());
         this.ST1Instruccion.copiar(this.DatoInstruc.obtenerValor());
      }

      Instruccion inst = new Instruccion(this.busDato);
      if (inst != null) {
         for (Signal s : this.vectorSignals) {
            if (s.obtenerEtapa() == 1) {
               s.activar();
            }
         }

         this.activarRegsEtapa(1);
      }

      if (this.tipo != 2 && this.tipo != 3) {
         inst.miDireccion = Registro.regBin(32, this.pc.valorEnBinario());
      } else {
         this.busDireccion.copiar(this.PCDireccion.obtenerValor());
         this.busDirecciones.rellenarValor(this.busDireccion);
         inst.miDireccion = Registro.regBin(32, this.PCDireccion.obtenerValor().valorEnBinario());
      }

      return inst;
   }

   private void ejecutarEtapa2(Instruccion inst) {
      this.ST1InstControl.rellenarValor(this.ST1Instruccion);
      this.ST1PCST2PC.rellenarValor(this.ST1PC);
      this.busOp1.rellenarValor(this.ST1Instruccion.segmento(6, 10));
      this.busOp2.rellenarValor(this.ST1Instruccion.segmento(11, 15));
      Instruccion instR = inst;
      if (inst == null) {
         inst = Instruccion.obtenerNOP();
      }

      String id = inst.identificador;
      String idprincipal = inst.idprincipal;
      boolean saltamos = id.equals("JUMPR") || id.equals("JSUBR") || id.equals("JUMP") || id.equals("JSUB");
      saltamos = saltamos || this.RegEstado.segmento(0, 0).igual(Registro.regBin(1, "1")) && (id.equals("JAC") || id.equals("JSAC"));
      saltamos = saltamos || this.RegEstado.segmento(1, 1).igual(Registro.regBin(1, "1")) && (id.equals("JOV") || id.equals("JSOV"));
      saltamos = saltamos || this.RegEstado.segmento(2, 2).igual(Registro.regBin(1, "1")) && (id.equals("JZ") || id.equals("JSZ"));
      saltamos = saltamos || this.RegEstado.segmento(3, 3).igual(Registro.regBin(1, "1")) && (id.equals("JNEG") || id.equals("JSNEG"));
      saltamos = saltamos || id.equals("RET");
      inst.saltamos = saltamos;
      if (!idprincipal.equals("MOVE")
         && !id.equals("MOVEI")
         && !id.equals("MOVEIST")
         && !id.equals("MOVELO")
         && !id.equals("MOVEHI")
         && !id.equals("RETE")
         && !id.equals("NOP")) {
         if (inst.palabra.segmento(0, 5).valorEnBinario().equals("100000")
            || inst.palabra.segmento(0, 5).valorEnBinario().equals("100001")
            || inst.palabra.segmento(0, 5).valorEnBinario().equals("100010")
            || inst.palabra.segmento(0, 5).valorEnBinario().equals("101001")
            || inst.palabra.segmento(0, 5).valorEnBinario().equals("101010")
            || inst.palabra.segmento(0, 5).valorEnBinario().equals("101011")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0000"));
         } else if (idprincipal.equals("LOAD")
            || idprincipal.equals("LOADR")
            || idprincipal.equals("STORE")
            || idprincipal.equals("STORER")
            || idprincipal.equals("ADD")
            || idprincipal.equals("ADDI")
            || idprincipal.equals("POP")
            || id.equals("RET")
            || idprincipal.equals("JUMPR")
            || idprincipal.equals("JSUBR")
            || idprincipal.equals("LOADST")
            || idprincipal.equals("STOREST")
            || inst.devolverFormato().equals("C")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0001"));
         } else if (idprincipal.equals("SUBI") || idprincipal.equals("SUB") || idprincipal.equals("PUSH")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0010"));
         } else if (idprincipal.equals("MULU")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0011"));
         } else if (idprincipal.equals("MULS")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0100"));
         } else if (idprincipal.equals("DIVU")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0101"));
         } else if (idprincipal.equals("DIVS")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0110"));
         } else if (idprincipal.equals("SHIFTL")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0111"));
         } else if (idprincipal.equals("SHIFTR")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "1000"));
         } else if (idprincipal.equals("ROTL")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "1001"));
         } else if (idprincipal.equals("ROTR")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "1010"));
         } else if (idprincipal.equals("AND") || idprincipal.equals("ANDI")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "1011"));
         } else if (idprincipal.equals("OR") || idprincipal.equals("ORI")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "1100"));
         } else if (idprincipal.equals("NOT")) {
            this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "1101"));
         }
      } else {
         this.controlST2ALUOp.rellenarValor(Registro.regBin(4, "0000"));
      }

      if (inst.palabra.segmento(0, 5).valorEnBinario().equals("100000")
         || inst.palabra.segmento(0, 5).valorEnBinario().equals("100001")
         || inst.palabra.segmento(0, 5).valorEnBinario().equals("100010")
         || inst.palabra.segmento(0, 5).valorEnBinario().equals("101001")
         || inst.palabra.segmento(0, 5).valorEnBinario().equals("101010")
         || inst.palabra.segmento(0, 5).valorEnBinario().equals("101011")) {
         this.controlST2OpInmediato.rellenarValor(Registro.regBin(32, this.ST1InstControl.obtenerValor().segmento(16, 31).valorEnBinario()));
      } else if (inst.devolverFormato().equals("B")) {
         this.controlST2OpInmediato.rellenarValor(this.ST1InstControl.obtenerValor().segmento(16, 31).extSigno(32));
      } else if (inst.devolverFormato().equals("C")) {
         this.controlST2OpInmediato.rellenarValor(this.ST1InstControl.obtenerValor().segmento(6, 31).extSigno(32));
      } else {
         this.controlST2OpInmediato.rellenarValor(Registro.regDec(27, 0).concatenarCon(this.ST1InstControl.obtenerValor().segmento(21, 25)));
      }

      if (!idprincipal.equals("MULU") && !idprincipal.equals("MULS")) {
         if (inst.tamanyo.equals("b") || id.equals("LOADST") || id.equals("STOREST")) {
            this.controlST2Tamanyo.rellenarValor(Registro.regBin(2, "00"));
         } else if (inst.tamanyo.equals("hw") || id.equals("ANDI") || id.equals("ORI") || id.equals("MOVEI")) {
            this.controlST2Tamanyo.rellenarValor(Registro.regBin(2, "01"));
         } else if (inst.tamanyo.equals("w") || inst.tamanyo.equals("")) {
            this.controlST2Tamanyo.rellenarValor(Registro.regBin(2, "10"));
         }
      } else if (inst.tamanyo.equals("b")) {
         this.controlST2Tamanyo.rellenarValor(Registro.regBin(2, "01"));
      } else {
         this.controlST2Tamanyo.rellenarValor(Registro.regBin(2, "10"));
      }

      if (idprincipal.equals("LOAD")
         || idprincipal.equals("STORE")
         || idprincipal.equals("LOADST")
         || idprincipal.equals("STOREST")
         || idprincipal.equals("PUSH")
         || idprincipal.equals("POP")
         || inst.devolverFormato().equals("C")) {
         this.controlST2TamanyoALU.rellenarValor(Registro.regDec(2, 2));
      } else if (!idprincipal.equals("MULU") && !idprincipal.equals("MULS")) {
         this.controlST2TamanyoALU.rellenarValor(this.controlST2Tamanyo.obtenerValor());
      } else if (inst.tamanyo.equals("b")) {
         this.controlST2TamanyoALU.rellenarValor(Registro.regBin(2, "00"));
      } else if (inst.tamanyo.equals("hw")) {
         this.controlST2TamanyoALU.rellenarValor(Registro.regBin(2, "01"));
      } else {
         this.controlST2TamanyoALU.rellenarValor(Registro.regBin(2, "10"));
      }

      if (inst.devolverFormato().equals("A")) {
         this.controlST2RegResul.rellenarValor(this.ST1InstControl.obtenerValor().segmento(16, 20));
      } else if (inst.devolverFormato().equals("B")) {
         this.controlST2RegResul.rellenarValor(this.ST1InstControl.obtenerValor().segmento(11, 15));
      } else {
         this.controlST2RegResul.rellenarValor(Registro.regDec(5, 0));
      }

      this.regST2Op1.rellenarValor(this.regs[this.busOp1.obtenerValor().valorEnDecimal()]);
      this.regST2Op2.rellenarValor(this.regs[this.busOp2.obtenerValor().valorEnDecimal()]);
      this.RegPilaST2RegPila.rellenarValor(this.RegPila);
      this.RegEstadoST2RegEstado.rellenarValor(this.RegEstado);
      this.RegEstadoUControl.rellenarValor(this.RegEstadoST2RegEstado.obtenerValor());
      Registro cmux1 = new Registro(2);
      Registro cmux2 = new Registro(2);
      if (!idprincipal.equals("PUSH") && !idprincipal.equals("POP") && !idprincipal.equals("RET")) {
         if (!inst.devolverFormato().equals("C") && !idprincipal.equals("NOP")) {
            cmux1.rellenarConBinario("01");
         } else {
            cmux1.rellenarConBinario("00");
         }
      } else {
         cmux1.rellenarConBinario("10");
      }

      if (!idprincipal.equals("PUSH") && !idprincipal.equals("POP") && !idprincipal.equals("RET")) {
         if (idprincipal.equals("JUMPR") || idprincipal.equals("JSUBR") || inst.devolverFormato().equals("C")) {
            cmux2.rellenarConBinario("01");
         } else if (!inst.devolverFormato().equals("B")
            && !inst.idprincipal.equals("SHIFTL")
            && !inst.idprincipal.equals("SHIFTR")
            && !inst.idprincipal.equals("ROTL")
            && !inst.idprincipal.equals("ROTR")
            && !idprincipal.equals("NOP")) {
            cmux2.rellenarConBinario("10");
         } else {
            cmux2.rellenarConBinario("00");
         }
      } else {
         cmux2.rellenarConBinario("11");
      }

      Registro RegEstadoAnterior = new Registro(1);
      if (idprincipal.equals("STOREST")) {
         RegEstadoAnterior.rellenarConBinario("1");
      } else {
         RegEstadoAnterior.rellenarConBinario("0");
      }

      this.UControlST2ControlST3.rellenarValor(cmux1.concatenarCon(cmux2.concatenarCon(RegEstadoAnterior)));
      Registro lohi = new Registro(1);
      if (!idprincipal.equals("MULU") && !idprincipal.equals("MULS") && !idprincipal.equals("DIVU") && !idprincipal.equals("DIVS")) {
         lohi.rellenarConBinario("0");
      } else {
         lohi.rellenarConBinario("1");
      }

      Registro cmux3 = new Registro(2);
      if (idprincipal.equals("STOREST") || idprincipal.equals("LOADST")) {
         cmux3.rellenarConBinario("01");
      } else if (!idprincipal.equals("STORE") && !idprincipal.equals("STORER") && !idprincipal.equals("PUSH")) {
         cmux3.rellenarConBinario("00");
      } else {
         cmux3.rellenarConBinario("10");
      }

      Registro cmux4 = new Registro(2);
      if (!idprincipal.equals("PUSH")
         && !idprincipal.equals("JSUBR")
         && !idprincipal.equals("JSUB")
         && !idprincipal.equals("JSAC")
         && !idprincipal.equals("JSOV")
         && !idprincipal.equals("JSZ")
         && !idprincipal.equals("JSNEG")) {
         if (this.ST1InstControl.obtenerValor().segmento(0, 5).valorEnBinario().equals("100000")
            || this.ST1InstControl.obtenerValor().segmento(0, 5).valorEnBinario().equals("100001")
            || this.ST1InstControl.obtenerValor().segmento(0, 5).valorEnBinario().equals("100010")
            || this.ST1InstControl.obtenerValor().segmento(0, 5).valorEnBinario().equals("101001")
            || this.ST1InstControl.obtenerValor().segmento(0, 5).valorEnBinario().equals("101010")
            || this.ST1InstControl.obtenerValor().segmento(0, 5).valorEnBinario().equals("101011")) {
            cmux4.rellenarConBinario("00");
         } else if (idprincipal.equals("NOP")) {
            cmux4.rellenarConBinario("00");
         } else {
            cmux4.rellenarConBinario("01");
         }
      } else {
         cmux4.rellenarConBinario("10");
      }

      Registro escrib = new Registro(1);
      if (!idprincipal.equals("STORE")
         && !idprincipal.equals("STORER")
         && !idprincipal.equals("STOREST")
         && !idprincipal.equals("PUSH")
         && (!saltamos || !id.equals("JSUB") && !id.equals("JSAC") && !id.equals("JSOV") && !id.equals("JSZ") && !id.equals("JSNEG") && !id.equals("JSUBR"))) {
         escrib.rellenarConBinario("0");
      } else {
         escrib.rellenarConBinario("1");
         inst.escribimosMemoria = true;
      }

      this.UControlST2ControlST4.rellenarValor(lohi.concatenarCon(cmux4.concatenarCon(cmux3.concatenarCon(escrib))));
      Registro cmux5 = new Registro(2);
      if (idprincipal.equals("MOVEIST") || idprincipal.equals("NOP")) {
         cmux5.rellenarConBinario("00");
      } else if (idprincipal.equals("LOADST")) {
         cmux5.rellenarConBinario("01");
      } else if (!idprincipal.equals("LOAD")
         && !idprincipal.equals("STORE")
         && !idprincipal.equals("PUSH")
         && !idprincipal.equals("POP")
         && !idprincipal.equals("MOVE")
         && !idprincipal.equals("MOVEI")
         && !idprincipal.equals("MOVEHI")
         && !idprincipal.equals("MOVELO")) {
         cmux5.rellenarConBinario("11");
      } else {
         cmux5.rellenarConBinario("10");
      }

      Registro cmux6 = new Registro(3);
      if (idprincipal.equals("MOVELO") || idprincipal.equals("NOP")) {
         cmux6.rellenarConBinario("000");
      } else if (idprincipal.equals("MOVEHI")) {
         cmux6.rellenarConBinario("001");
      } else if (idprincipal.equals("MOVEI")) {
         cmux6.rellenarConBinario("010");
      } else if (idprincipal.equals("LOAD") || idprincipal.equals("LOADR") || idprincipal.equals("POP")) {
         cmux6.rellenarConBinario("101");
      } else if (!idprincipal.equals("MOVE") && !idprincipal.equals("PUSH") && !idprincipal.equals("STORE")) {
         cmux6.rellenarConBinario("100");
      } else {
         cmux6.rellenarConBinario("011");
      }

      Registro cmux7 = new Registro(2);
      if (idprincipal.equals("RET")) {
         cmux7.rellenarConBinario("10");
      } else if (!idprincipal.equals("JUMPR") && !idprincipal.equals("JSUBR") && (!inst.devolverFormato().equals("C") || !inst.saltamos)) {
         cmux7.rellenarConBinario("00");
      } else {
         cmux7.rellenarConBinario("01");
      }

      Registro escrib2 = new Registro(1);
      if (idprincipal.equals("NOP")) {
         escrib2.rellenarConBinario("0");
      } else if (idprincipal.equals("PUSH") || inst.devolverFormato().equals("C")) {
         escrib2.rellenarConBinario("0");
      } else if (inst.devolverFormato().equals("A")) {
         escrib2.rellenarConBinario("1");
      } else if (!idprincipal.equals("LOAD")
         && !idprincipal.equals("LOADR")
         && !idprincipal.equals("MOVEI")
         && !idprincipal.equals("ADDI")
         && !idprincipal.equals("SUBI")
         && !idprincipal.equals("ANDI")
         && !idprincipal.equals("ORI")) {
         if (inst.devolverFormato().equals("B")) {
            escrib2.rellenarConBinario("0");
         }
      } else {
         escrib2.rellenarConBinario("1");
      }

      Registro escribRegEstado = new Registro(1);
      if (!inst.devolverFormato().equals("C")
         && !inst.idprincipal.equals("JUMPR")
         && !inst.idprincipal.equals("JSUBR")
         && !idprincipal.equals("NOP")
         && !idprincipal.equals("STOREST")) {
         escribRegEstado.rellenarConBinario("1");
      } else {
         escribRegEstado.rellenarConBinario("0");
      }

      Registro escribRegPila = new Registro(1);
      if (!idprincipal.equals("PUSH")
         && !idprincipal.equals("POP")
         && !idprincipal.equals("RET")
         && !idprincipal.equals("JSUB")
         && (!idprincipal.equals("JSAC") || !inst.saltamos)
         && (!idprincipal.equals("JSOV") || !inst.saltamos)
         && (!idprincipal.equals("JSZ") || !inst.saltamos)
         && (!idprincipal.equals("JSNEG") || !inst.saltamos)
         && !idprincipal.equals("JSUBR")) {
         escribRegPila.rellenarConBinario("0");
      } else {
         escribRegPila.rellenarConBinario("1");
      }

      Registro nuevovalorRegPila = new Registro(1);
      if (!idprincipal.equals("JSUB")
         && !idprincipal.equals("JSAC")
         && !idprincipal.equals("JSOV")
         && !idprincipal.equals("JSZ")
         && !idprincipal.equals("JSNEG")
         && !idprincipal.equals("JSUBR")) {
         nuevovalorRegPila.rellenarConBinario("0");
      } else {
         nuevovalorRegPila.rellenarConBinario("1");
      }

      this.UControlST2ControlST5
         .rellenarValor(
            cmux6.concatenarCon(
               cmux5.concatenarCon(cmux7.concatenarCon(escrib2.concatenarCon(escribRegEstado.concatenarCon(escribRegPila.concatenarCon(nuevovalorRegPila)))))
            )
         );
      if (!this.etapaParada[1]) {
         this.ST2PC.copiar(this.ST1PCST2PC.obtenerValor());
         this.ST2ControlST5.copiar(this.UControlST2ControlST5.obtenerValor());
         this.ST2ControlST4.copiar(this.UControlST2ControlST4.obtenerValor());
         this.ST2ControlST3.copiar(this.UControlST2ControlST3.obtenerValor());
         this.ST2ALUOp.copiar(this.controlST2ALUOp.obtenerValor());
         this.ST2OpInmediato.copiar(this.controlST2OpInmediato.obtenerValor());
         this.ST2Op1.copiar(this.regST2Op1.obtenerValor());
         this.ST2Op2.copiar(this.regST2Op2.obtenerValor());
         this.ST2Tamanyo.copiar(this.controlST2Tamanyo.obtenerValor());
         this.ST2TamanyoALU.copiar(this.controlST2TamanyoALU.obtenerValor());
         this.ST2RegPila.copiar(this.RegPilaST2RegPila.obtenerValor());
         this.ST2RegEstado.copiar(this.RegEstadoST2RegEstado.obtenerValor());
         this.ST2RegResul.copiar(this.controlST2RegResul.obtenerValor());
      }

      if (instR != null) {
         for (Signal s : this.vectorSignals) {
            if (s.obtenerEtapa() == 2) {
               s.activar();
            }
         }

         this.activarRegsEtapa(2);
      }
   }

   public void ejecutarEtapa3(Instruccion inst) {
      Instruccion instR = inst;
      if (inst == null) {
         inst = Instruccion.obtenerNOP();
      }

      this.ST2PCST3PC.rellenarValor(this.ST2PC);
      this.ST2ALUOpALU.rellenarValor(this.ST2ALUOp);
      this.ST2OpInmediatoST3OpInmediato.rellenarValor(this.ST2OpInmediato);
      this.ST2Op2ST3Op2.rellenarValor(this.ST2Op2);
      this.ST2RegPilaST3RegPila.rellenarValor(this.ST2RegPila);
      this.ST2RegResulST3RegResul.rellenarValor(this.ST2RegResul);
      this.ST2OpInmediatoSHIFT.rellenarValor(this.ST2OpInmediato);
      this.ST2Op1MUX1.rellenarValor(this.ST2Op1);
      this.ST2PCMUX1.rellenarValor(this.ST2PC);
      this.ST2RegPilaMUX1.rellenarValor(this.ST2RegPila);
      this.SHIFTMUX2.rellenarValor(Registro.shiftizda(Registro.shiftizda(this.ST2OpInmediato)));
      this.ST2OpInmediatoMUX2.rellenarValor(this.ST2OpInmediato);
      this.ST2Op2MUX2.rellenarValor(this.ST2Op2);
      this._4MUX2.rellenarValor(Registro.regDec(32, 4));
      this.ST2TamanyoST3Tamanyo.rellenarValor(this.ST2Tamanyo);
      this.ST2ControlST4ST3ControlST4.rellenarValor(this.ST2ControlST4);
      this.ST2ControlST5ST3ControlST5.rellenarValor(this.ST2ControlST5);
      this.ST2RegEstadoSelectEstado.rellenarValor(this.ST2RegEstado);
      this.ControlMUX1.rellenarValor(this.ST2ControlST3.segmento(0, 1));
      this.ControlMUX2.rellenarValor(this.ST2ControlST3.segmento(2, 3));
      this.ControlSelectEstado.rellenarValor(this.ST2ControlST3.segmento(4, 4));
      this.ST2TamanyoALUALU.rellenarValor(this.ST2TamanyoALU);
      if (this.ControlMUX1.obtenerValor().valorEnBinario().equals("00")) {
         this.MUX1ALU.rellenarValor(this.ST2PCMUX1.obtenerValor());
      } else if (this.ControlMUX1.obtenerValor().valorEnBinario().equals("01")) {
         this.MUX1ALU.rellenarValor(this.ST2Op1MUX1.obtenerValor());
      } else if (this.ControlMUX1.obtenerValor().valorEnBinario().equals("10")) {
         this.MUX1ALU.rellenarValor(this.ST2RegPilaMUX1.obtenerValor());
      }

      if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("00")) {
         this.MUX2ALU.rellenarValor(this.ST2OpInmediatoMUX2.obtenerValor());
      } else if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("01")) {
         this.MUX2ALU.rellenarValor(this.SHIFTMUX2.obtenerValor());
      } else if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("10")) {
         this.MUX2ALU.rellenarValor(this.ST2Op2MUX2.obtenerValor());
      } else if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("11")) {
         this.MUX2ALU.rellenarValor(this._4MUX2.obtenerValor());
      }

      Registro acarreo = null;
      Registro overflow = null;
      Registro resultado = new Registro(32);
      Registro resultado2 = null;
      Registro op1 = new Registro(8);
      Registro op2 = new Registro(8);
      if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 0) {
         resultado = new Registro(8);
         op1 = this.MUX1ALU.obtenerValor().segmento(24, 31);
         op2 = this.MUX2ALU.obtenerValor().segmento(24, 31);
         int nbits = 8;
      } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 1) {
         resultado = new Registro(16);
         op1 = this.MUX1ALU.obtenerValor().segmento(16, 31);
         op2 = this.MUX2ALU.obtenerValor().segmento(16, 31);
         int var18 = 16;
      } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 2) {
         resultado = new Registro(32);
         op1 = this.MUX1ALU.obtenerValor().segmento(0, 31);
         op2 = this.MUX2ALU.obtenerValor().segmento(0, 31);
         int var19 = 32;
      }

      if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0000")) {
         resultado.copiar(op1);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0001")) {
         resultado = Registro.suma(op1, op2);
         acarreo = Registro.acarreoSuma(op1, op2);
         overflow = Registro.overflowSuma(op1, op2);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0010")) {
         resultado = Registro.resta(op1, op2);
         acarreo = Registro.acarreoResta(op1, op2);
         overflow = Registro.overflowResta(op1, op2);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0011")) {
         resultado = Registro.producto(Registro.regDec(op1.numBits(), 0).concatenarCon(op1), Registro.regDec(op2.numBits(), 0).concatenarCon(op2));
         resultado = resultado.segmento(resultado.numBits() / 2, resultado.numBits() - 1);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0100")) {
         resultado = Registro.muls(op1.extSigno(op1.numBits() * 2), op2.extSigno(op2.numBits() * 2));
         resultado = resultado.segmento(resultado.numBits() / 2, resultado.numBits() - 1);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0101")) {
         resultado = Registro.resto(op1, op2);
         resultado2 = Registro.cociente(op1, op2);
         if (op2.valorEnDecimalString().equals("0")) {
            acarreo = Registro.regDec(1, 1);
            overflow = Registro.regDec(1, 1);
         } else {
            acarreo = Registro.regDec(1, 0);
            overflow = Registro.regDec(1, 0);
         }
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0110")) {
         resultado = Registro.rests(op1, op2);
         resultado2 = Registro.divs(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
         if (op2.valorEnDecimalString().equals("0")) {
            acarreo = Registro.regDec(1, 1);
            overflow = Registro.regDec(1, 1);
         } else {
            acarreo = Registro.regDec(1, 0);
            overflow = Registro.regDec(1, 0);
         }
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0111")) {
         resultado = Registro.shiftizda(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1000")) {
         resultado = Registro.shiftdcha(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1001")) {
         resultado = Registro.rotizda(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1010")) {
         resultado = Registro.rotdcha(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1011")) {
         resultado = Registro.and(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1100")) {
         resultado = Registro.or(op1, op2);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      } else if (this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("1101")) {
         resultado = Registro.not(op1);
         acarreo = Registro.regDec(1, 0);
         overflow = Registro.regDec(1, 0);
      }

      Registro zero;
      Registro neg;
      if (!this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0011") && !this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0100")) {
         if (!this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0101") && !this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0110")) {
            if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 0) {
               this.ALUST3ALUResul.rellenarValor(Registro.regDec(32, 0).concatenarCon(Registro.regDec(24, 0).concatenarCon(resultado)));
            } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 1) {
               this.ALUST3ALUResul.rellenarValor(Registro.regDec(32, 0).concatenarCon(Registro.regDec(16, 0).concatenarCon(resultado)));
            } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 2) {
               this.ALUST3ALUResul.rellenarValor(Registro.regDec(32, 0).concatenarCon(resultado));
            }

            if (resultado.valorEnDecimal() == 0) {
               zero = Registro.regDec(1, 1);
            } else {
               zero = Registro.regDec(1, 0);
            }

            if (resultado.esNegativo()) {
               neg = Registro.regDec(1, 1);
            } else {
               neg = Registro.regDec(1, 0);
            }
         } else {
            if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 0) {
               this.ALUST3ALUResul
                  .rellenarValor(Registro.regDec(24, 0).concatenarCon(resultado.concatenarCon(Registro.regDec(24, 0).concatenarCon(resultado2))));
            } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 1) {
               this.ALUST3ALUResul
                  .rellenarValor(Registro.regDec(16, 0).concatenarCon(resultado.concatenarCon(Registro.regDec(16, 0).concatenarCon(resultado2))));
            } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 2) {
               this.ALUST3ALUResul.rellenarValor(resultado.concatenarCon(resultado2));
            }

            if (resultado2.valorEnDecimal() == 0) {
               zero = Registro.regDec(1, 1);
            } else {
               zero = Registro.regDec(1, 0);
            }

            if (resultado2.esNegativo()) {
               neg = Registro.regDec(1, 1);
            } else {
               neg = Registro.regDec(1, 0);
            }
         }
      } else {
         if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 0) {
            this.ALUST3ALUResul.rellenarValor(Registro.regDec(32, 0).concatenarCon(Registro.regDec(16, 0).concatenarCon(resultado)));
         } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 1) {
            this.ALUST3ALUResul.rellenarValor(Registro.regDec(32, 0).concatenarCon(resultado));
         } else if (this.ST2TamanyoALUALU.obtenerValor().valorEnDecimal() == 2) {
            this.ALUST3ALUResul.rellenarValor(resultado);
         }

         if (resultado.valorEnDecimal() == 0) {
            zero = Registro.regDec(1, 1);
         } else {
            zero = Registro.regDec(1, 0);
         }

         if (resultado.esNegativo()) {
            neg = Registro.regDec(1, 1);
         } else {
            neg = Registro.regDec(1, 0);
         }
      }

      this.ALUSelectEstado.rellenarValor(acarreo.concatenarCon(overflow.concatenarCon(zero.concatenarCon(neg))));
      if (inst != null && !this.ST2ALUOpALU.obtenerValor().valorEnBinario().equals("0000")) {
         this.ALUST3ALUResul.esImportante();
         this.ST3ALUResul.esImportante();
         this.MUX1ALU.esImportante();
         this.MUX2ALU.esImportante();
         if (this.ControlMUX1.obtenerValor().valorEnBinario().equals("00")) {
            this.ST2PCMUX1.esImportante();
            this.ST2PC.esImportante();
         } else if (this.ControlMUX1.obtenerValor().valorEnBinario().equals("01")) {
            this.ST2Op1MUX1.esImportante();
            this.ST2Op1.esImportante();
         } else if (this.ControlMUX1.obtenerValor().valorEnBinario().equals("10")) {
            this.ST2RegPilaMUX1.esImportante();
            this.ST2RegPila.esImportante();
         }

         if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("00")) {
            this.ST2OpInmediatoMUX2.esImportante();
            this.ST2OpInmediato.esImportante();
         } else if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("01")) {
            this.ST2OpInmediatoSHIFT.esImportante();
            this.SHIFTMUX2.esImportante();
            this.ST2OpInmediato.esImportante();
         } else if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("10")) {
            this.ST2Op2MUX2.esImportante();
            this.ST2Op2.esImportante();
         } else if (this.ControlMUX2.obtenerValor().valorEnBinario().equals("11")) {
            this._4MUX2.esImportante();
         }
      }

      if (inst.idprincipal.equals("MOVEI")) {
         this.ST2OpInmediatoST3OpInmediato.esImportante();
      }

      if (inst.idprincipal.equals("MOVE")) {
         this.ST2Op2ST3Op2.esImportante();
      }

      if (this.ControlSelectEstado.obtenerValor().valorEnBinario().equals("1")) {
         this.SelectEstadoST3RegEstado.rellenarValor(this.ST2RegEstadoSelectEstado.obtenerValor());
         if (inst != null) {
            this.ST2RegEstadoSelectEstado.esImportante();
            this.ST2RegEstado.esImportante();
         }
      } else {
         this.SelectEstadoST3RegEstado.rellenarValor(this.ALUSelectEstado.obtenerValor());
         if (inst != null && !inst.idprincipal.equals("NOP")) {
            this.ALUSelectEstado.esImportante();
         }
      }

      if (!this.etapaParada[2]) {
         this.ST3PC.copiar(this.ST2PCST3PC.obtenerValor());
         this.ST3OpInmediato.copiar(this.ST2OpInmediatoST3OpInmediato.obtenerValor());
         this.ST3ALUResul.copiar(this.ALUST3ALUResul.obtenerValor());
         this.ST3Op2.copiar(this.ST2Op2ST3Op2.obtenerValor());
         this.ST3RegPila.copiar(this.ST2RegPilaST3RegPila.obtenerValor());
         this.ST3RegResul.copiar(this.ST2RegResulST3RegResul.obtenerValor());
         this.ST3RegEstado.copiar(this.SelectEstadoST3RegEstado.obtenerValor());
         this.ST3Tamanyo.copiar(this.ST2TamanyoST3Tamanyo.obtenerValor());
         this.ST3ControlST4.copiar(this.ST2ControlST4ST3ControlST4.obtenerValor());
         this.ST3ControlST5.copiar(this.ST2ControlST5ST3ControlST5.obtenerValor());
      }

      if (instR != null) {
         for (Signal s : this.vectorSignals) {
            if (s.obtenerEtapa() == 3) {
               s.activar();
            }
         }

         this.activarRegsEtapa(3);
      }
   }

   public void ejecutarEtapa4(Instruccion inst) {
      Instruccion instR = inst;
      if (inst == null) {
         inst = Instruccion.obtenerNOP();
      }

      this.ST3ControlST5ST4ControlST5.rellenarValor(this.ST3ControlST5);
      this.ST3PCMUX3.rellenarValor(this.ST3PC);
      this.ST3OpInmediatoST4OpInmediato.rellenarValor(this.ST3OpInmediato);
      this.ST3Op2ST4Op2.rellenarValor(this.ST3Op2);
      this.ST3TamanyoST4Tamanyo.rellenarValor(this.ST3Tamanyo);
      this.ST3RegPilaST4RegPila.rellenarValor(this.ST3RegPila);
      this.ST3RegEstadoST4RegEstado.rellenarValor(this.ST3RegEstado);
      this.ST3RegResulST4RegResul.rellenarValor(this.ST3RegResul);
      this.ST3ALUResulRHI.rellenarValor(this.ST3ALUResul.segmento(0, 31));
      this.ST3ALUResulRLO.rellenarValor(this.ST3ALUResul.segmento(32, 63));
      this.ST3ALUResulST4ALUResul.rellenarValor(this.ST3ALUResulRLO.obtenerValor());
      this.ST3RegEstadoMUX3.rellenarValor(this.ST3RegEstado);
      this.ST3Op2MUX3.rellenarValor(this.ST3Op2);
      this.ST3OpInmediatoMUX4.rellenarValor(this.ST3OpInmediato);
      this.ST3ALUResulMUX4.rellenarValor(this.ST3ALUResulST4ALUResul.obtenerValor());
      this.ST3RegPilaMUX4.rellenarValor(this.ST3RegPilaST4RegPila.obtenerValor());
      this.ControlEscribirRLO.rellenarValor(this.ST3ControlST4.segmento(0, 0));
      this.ControlEscribirRHI.rellenarValor(this.ControlEscribirRLO.obtenerValor());
      this.ControlMUX3.rellenarValor(this.ST3ControlST4.segmento(3, 4));
      this.ControlMUX4.rellenarValor(this.ST3ControlST4.segmento(1, 2));
      this.ControlEscribirMemoria.rellenarValor(this.ST3ControlST4.segmento(5, 5));
      if (this.ControlEscribirRLO.obtenerValor().igual(Registro.regDec(1, 1))) {
         this.RLO.copiar(this.ST3ALUResulRLO.obtenerValor());
         if (inst != null) {
            this.ST3ALUResulRLO.esImportante();
            this.ST3ALUResul.esImportante();
         }
      }

      if (this.ControlEscribirRHI.obtenerValor().igual(Registro.regDec(1, 1))) {
         this.RHI.copiar(this.ST3ALUResulRHI.obtenerValor());
         if (inst != null) {
            this.ST3ALUResulRHI.esImportante();
            this.ST3ALUResul.esImportante();
         }
      }

      this.RHIST4RHI.rellenarValor(this.RHI);
      this.RLOST4RL0.rellenarValor(this.RLO);
      this.ST3TamanyoDecod.rellenarValor(this.ST3TamanyoST4Tamanyo.obtenerValor());
      if (this.ControlMUX4.obtenerValor().valorEnBinario().equals("00")) {
         this.MUX4busDireccion2.rellenarValor(this.ST3OpInmediatoMUX4.obtenerValor());
      } else if (this.ControlMUX4.obtenerValor().valorEnBinario().equals("01")) {
         this.MUX4busDireccion2.rellenarValor(this.ST3ALUResulMUX4.obtenerValor());
      } else if (this.ControlMUX4.obtenerValor().valorEnBinario().equals("10")) {
         this.MUX4busDireccion2.rellenarValor(this.ST3RegPilaMUX4.obtenerValor());
      }

      if (this.ControlMUX3.obtenerValor().valorEnBinario().equals("00")) {
         this.MUX3busDato2.rellenarValor(this.ST3PCMUX3.obtenerValor());
      } else if (this.ControlMUX3.obtenerValor().valorEnBinario().equals("01")) {
         this.MUX3busDato2.rellenarValor(Registro.regDec(28, 0).concatenarCon(this.ST3RegEstadoMUX3.obtenerValor()));
      } else if (this.ControlMUX3.obtenerValor().valorEnBinario().equals("10")) {
         this.MUX3busDato2.rellenarValor(this.ST3Op2MUX3.obtenerValor());
      }

      if (this.esInstAccesoMemoria(inst)) {
         this.ST3TamanyoDecod.esImportante();
         this.ST3Tamanyo.esImportante();
         if (this.ControlEscribirMemoria.obtenerValor().valorEnBinario().equals("1")) {
            this.MUX3busDato2.esImportante();
         } else {
            this.busDato2ST4DatoLeido.esImportante();
         }

         this.MUX4busDireccion2.esImportante();
         this.busDatos2.esImportante();
         this.busDirecciones2.esImportante();
         this.busDato2.esImportante();
         this.busDireccion2.esImportante();
         this.busDato2Mem.esImportante();
         this.busDireccion2Mem.esImportante();
         this.DecodBytes.esImportante();
         this.bytesAct.esImportante();
         if (this.ControlMUX3.obtenerValor().valorEnBinario().equals("00")) {
            this.ST3PCMUX3.esImportante();
            this.ST3PC.esImportante();
         } else if (this.ControlMUX3.obtenerValor().valorEnBinario().equals("01")) {
            this.ST3RegEstadoMUX3.esImportante();
            this.ST3RegEstado.esImportante();
         } else if (this.ControlMUX3.obtenerValor().valorEnBinario().equals("10")) {
            this.ST3Op2MUX3.esImportante();
            this.ST3Op2.esImportante();
         }

         if (this.ControlMUX4.obtenerValor().valorEnBinario().equals("00")) {
            this.ST3OpInmediatoMUX4.esImportante();
            this.ST3OpInmediato.esImportante();
         } else if (this.ControlMUX4.obtenerValor().valorEnBinario().equals("01")) {
            this.ST3ALUResulMUX4.esImportante();
            this.ST3ALUResul.esImportante();
         } else if (this.ControlMUX4.obtenerValor().valorEnBinario().equals("10")) {
            this.ST3RegPilaMUX4.esImportante();
            this.ST3RegPila.esImportante();
         }
      }

      if (inst.idprincipal.equals("MOVE")) {
         this.ST3Op2ST4Op2.esImportante();
      }

      if (inst.idprincipal.equals("MOVEI")) {
         this.ST3OpInmediatoST4OpInmediato.esImportante();
      }

      if (this.ST3TamanyoDecod.obtenerValor().valorEnDecimal() == 2) {
         this.DecodBytes.rellenarValor(Registro.regBin(4, "1111"));
      } else if (this.ST3TamanyoDecod.obtenerValor().valorEnDecimal() == 1) {
         if (this.MUX4busDireccion2.obtenerValor().segmento(30, 30).valorEnBinario().equals("0")) {
            this.DecodBytes.rellenarValor(Registro.regBin(4, "1100"));
         } else {
            this.DecodBytes.rellenarValor(Registro.regBin(4, "0011"));
         }
      } else if (this.MUX4busDireccion2.obtenerValor().segmento(30, 31).valorEnDecimal() == 0) {
         this.DecodBytes.rellenarValor(Registro.regBin(4, "1000"));
      } else if (this.MUX4busDireccion2.obtenerValor().segmento(30, 31).valorEnDecimal() == 1) {
         this.DecodBytes.rellenarValor(Registro.regBin(4, "0100"));
      } else if (this.MUX4busDireccion2.obtenerValor().segmento(30, 31).valorEnDecimal() == 2) {
         this.DecodBytes.rellenarValor(Registro.regBin(4, "0010"));
      } else if (this.MUX4busDireccion2.obtenerValor().segmento(30, 31).valorEnDecimal() == 3) {
         this.DecodBytes.rellenarValor(Registro.regBin(4, "0001"));
      }

      this.bytesAct.copiar(this.DecodBytes.obtenerValor());
      this.busDireccion2.copiar(this.MUX4busDireccion2.obtenerValor());
      this.busDireccion2Mem.copiar(this.MUX4busDireccion2.obtenerValor().segmento(0, 29).concatenarCon(Registro.regDec(2, 0)));
      this.busDirecciones2.rellenarValor(this.busDireccion2Mem);
      this.palabraEscritaUControl.rellenarValor(this.busDireccion2Mem);
      Registro b0 = new Registro(8);
      Registro b1 = new Registro(8);
      Registro b2 = new Registro(8);
      Registro b3 = new Registro(8);
      if (this.ControlEscribirMemoria.obtenerValor().valorEnDecimal() == 1) {
         this.busDato2.copiar(this.MUX3busDato2.obtenerValor());
         if (this.DecodBytes.obtenerValor().valorEnBinario().equals("1111")) {
            this.busDato2Mem.copiar(this.busDato2);
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 0)), this.busDato2Mem.segmento(0, 7));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 1)), this.busDato2Mem.segmento(8, 15));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 2)), this.busDato2Mem.segmento(16, 23));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 3)), this.busDato2Mem.segmento(24, 31));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0011")) {
            this.busDato2Mem.copiar(Registro.regDec(16, 0).concatenarCon(this.busDato2.segmento(16, 31)));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 2)), this.busDato2Mem.segmento(16, 23));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 3)), this.busDato2Mem.segmento(24, 31));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("1100")) {
            this.busDato2Mem.copiar(this.busDato2.segmento(16, 31).concatenarCon(Registro.regDec(16, 0)));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 0)), this.busDato2Mem.segmento(0, 7));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 1)), this.busDato2Mem.segmento(8, 15));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("1000")) {
            this.busDato2Mem.copiar(this.busDato2.segmento(24, 31).concatenarCon(Registro.regDec(24, 0)));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 0)), this.busDato2Mem.segmento(0, 7));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0001")) {
            this.busDato2Mem.copiar(Registro.regDec(24, 0).concatenarCon(this.busDato2.segmento(24, 31)));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 3)), this.busDato2Mem.segmento(24, 31));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0100")) {
            this.busDato2Mem.copiar(Registro.regDec(8, 0).concatenarCon(this.busDato2.segmento(24, 31).concatenarCon(Registro.regDec(16, 0))));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 1)), this.busDato2Mem.segmento(8, 15));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0010")) {
            this.busDato2Mem.copiar(Registro.regDec(16, 0).concatenarCon(this.busDato2.segmento(24, 31).concatenarCon(Registro.regDec(8, 0))));
            this.mem.enviarByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 2)), this.busDato2Mem.segmento(16, 23));
         }

         this.busDatos2.rellenarValor(this.busDato2Mem);
      } else {
         b0.copiar(this.mem.leerByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 0))));
         b1.copiar(this.mem.leerByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 1))));
         b2.copiar(this.mem.leerByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 2))));
         b3.copiar(this.mem.leerByte(Registro.suma(this.busDireccion2Mem, Registro.regDec(32, 3))));
         if (this.DecodBytes.obtenerValor().valorEnBinario().equals("1111")) {
            this.busDato2Mem.copiar(b0.concatenarCon(b1.concatenarCon(b2.concatenarCon(b3))));
            this.busDato2.copiar(this.busDato2Mem);
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0011")) {
            this.busDato2Mem.copiar(Registro.regDec(16, 0).concatenarCon(b2.concatenarCon(b3)));
            this.busDato2.copiar(this.busDato2Mem);
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("1100")) {
            this.busDato2Mem.copiar(b0.concatenarCon(b1.concatenarCon(Registro.regDec(16, 0))));
            this.busDato2.copiar(Registro.regDec(16, 0).concatenarCon(b0.concatenarCon(b1)));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("1000")) {
            this.busDato2Mem.copiar(b0.concatenarCon(Registro.regDec(24, 0)));
            this.busDato2.copiar(Registro.regDec(24, 0).concatenarCon(b0));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0001")) {
            this.busDato2Mem.copiar(Registro.regDec(24, 0).concatenarCon(b3));
            this.busDato2.copiar(Registro.regDec(24, 0).concatenarCon(b3));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0100")) {
            this.busDato2Mem.copiar(Registro.regDec(8, 0).concatenarCon(b1.concatenarCon(Registro.regDec(16, 0))));
            this.busDato2.copiar(Registro.regDec(24, 0).concatenarCon(b1));
         } else if (this.DecodBytes.obtenerValor().valorEnBinario().equals("0010")) {
            this.busDato2Mem.copiar(Registro.regDec(16, 0).concatenarCon(b2.concatenarCon(Registro.regDec(8, 0))));
            this.busDato2.copiar(Registro.regDec(24, 0).concatenarCon(b2));
         }

         this.busDatos2.rellenarValor(this.busDato2Mem);
      }

      this.busDato2ST4DatoLeido.rellenarValor(this.busDato2);
      if (!this.etapaParada[3]) {
         this.ST4OpInmediato.copiar(this.ST3OpInmediatoST4OpInmediato.obtenerValor());
         this.ST4Op2.copiar(this.ST3Op2ST4Op2.obtenerValor());
         this.ST4RegEstado.copiar(this.ST3RegEstadoST4RegEstado.obtenerValor());
         this.ST4ALUResul.copiar(this.ST3ALUResulST4ALUResul.obtenerValor());
         this.ST4DatoLeido.copiar(this.busDato2ST4DatoLeido.obtenerValor());
         this.ST4Tamanyo.copiar(this.ST3TamanyoST4Tamanyo.obtenerValor());
         this.ST4RegPila.copiar(this.ST3RegPilaST4RegPila.obtenerValor());
         this.ST4RegResul.copiar(this.ST3RegResulST4RegResul.obtenerValor());
         this.ST4RHI.copiar(this.RHIST4RHI.obtenerValor());
         this.ST4RLO.copiar(this.RLOST4RL0.obtenerValor());
         this.ST4ControlST5.copiar(this.ST3ControlST5ST4ControlST5.obtenerValor());
      }

      if (instR != null) {
         for (Signal s : this.vectorSignals) {
            if (s.obtenerEtapa() == 4) {
               s.activar();
            }
         }

         this.activarRegsEtapa(4);
      }
   }

   private boolean esInstAccesoMemoria(Instruccion inst) {
      return inst != null
         && (
            inst.idprincipal.equals("LOAD")
               || inst.idprincipal.equals("LOADR")
               || inst.idprincipal.equals("STORE")
               || inst.idprincipal.equals("STORER")
               || inst.idprincipal.equals("PUSH")
               || inst.idprincipal.equals("POP")
               || (inst.idprincipal.equals("JSAC") || inst.idprincipal.equals("JSOV") || inst.idprincipal.equals("JSZ") || inst.idprincipal.equals("JSNEG"))
                  && inst.saltamos
               || inst.idprincipal.equals("RET")
               || inst.idprincipal.equals("JSUBR")
               || inst.idprincipal.equals("JSUB")
         );
   }

   public void ejecutarEtapa5(Instruccion inst) {
      if (this.tipo == 2 || this.tipo == 3) {
         this.PCSumador.rellenarValor(this.pc);
         this.SumadorST1PC.rellenarValor(Registro.suma(this.PCSumador.obtenerValor(), Registro.regDec(32, 4)));
         this.PCDireccion.rellenarValor(this.pc);
      }

      this.ControlMUX6.rellenarValor(this.ST4ControlST5.segmento(0, 2));
      this.ControlMUX5.rellenarValor(this.ST4ControlST5.segmento(3, 4));
      this.ControlMUX7.rellenarValor(this.ST4ControlST5.segmento(5, 6));
      this.ControlEscribirRegistro.rellenarValor(this.ST4ControlST5.segmento(7, 7));
      this.ControlEscribirRegEstado.rellenarValor(this.ST4ControlST5.segmento(8, 8));
      this.ControlEscribirRegPila.rellenarValor(this.ST4ControlST5.segmento(9, 9));
      this.ControlMUX8.rellenarValor(this.ST4ControlST5.segmento(10, 10));
      this.ST4OpInmediatoMUX5.rellenarValor(this.ST4OpInmediato.segmento(28, 31));
      this.ST4RegEstadoMUX5.rellenarValor(this.ST4RegEstado);
      this.ST4DatoLeidoMUX5.rellenarValor(this.ST4DatoLeido.segmento(28, 31));
      this.ST4RLOMUX6.rellenarValor(this.ST4RLO);
      this.ST4RHIMUX6.rellenarValor(this.ST4RHI);
      this.ST4OpInmediatoMUX6.rellenarValor(this.ST4OpInmediato);
      this.ST4Op2MUX6.rellenarValor(this.ST4Op2);
      this.ST4ALUResulMUX6.rellenarValor(this.ST4ALUResul);
      this.ST4DatoLeidoMUX6.rellenarValor(this.ST4DatoLeido);
      this.ST4RegResulOpResul.rellenarValor(this.ST4RegResul);
      this.ST4TamanyoRegistros.rellenarValor(this.ST4Tamanyo);
      this.ST4ALUResulMUX7.rellenarValor(this.ST4ALUResul);
      this.ST4DatoLeidoMUX7.rellenarValor(this.ST4DatoLeido);
      this.PC4MUX7.rellenarValor(this.SumadorST1PC.obtenerValor());
      this.ST4RegPilaREST.rellenarValor(this.ST4RegPila);
      this.RESTMUX8.rellenarValor(Registro.resta(this.ST4RegPilaREST.obtenerValor(), Registro.regDec(32, 4)));
      this.ST4ALUResulMUX8.rellenarValor(this.ST4ALUResul);
      if (this.ControlMUX7.obtenerValor().valorEnBinario().equals("00")) {
         this.MUX7MUX10.rellenarValor(this.PC4MUX7.obtenerValor());
         if (inst != null) {
            this.PC4MUX7.esImportante();
         }
      } else if (this.ControlMUX7.obtenerValor().valorEnBinario().equals("01")) {
         this.MUX7MUX10.rellenarValor(this.ST4ALUResulMUX7.obtenerValor());
         if (inst != null) {
            this.ST4ALUResulMUX7.esImportante();
         }
      } else if (this.ControlMUX7.obtenerValor().valorEnBinario().equals("10")) {
         this.MUX7MUX10.rellenarValor(this.ST4DatoLeidoMUX7.obtenerValor());
         if (inst != null) {
            this.ST4DatoLeidoMUX7.esImportante();
         }
      }

      if (inst != null) {
         this.MUX7MUX10.esImportante();
         this.MUX10PC.esImportante();
         this.pc.esImportante();
      }

      if (this.UControlSelecMUX10.valorSignal.valorEnDecimal() == 1) {
         this.MUX10PC.rellenarValor(this.MUX7MUX10.obtenerValor());
      } else {
         this.MUX10PC.rellenarValor(this.UControlNPC.obtenerValor());
      }

      if (this.bloqueoPC.valorSignal.valorEnDecimal() == 0) {
         this.pc.copiar(this.MUX10PC.obtenerValor());
      }

      if (this.bloqueoPC.valorSignal.valorEnDecimal() == 0) {
         this.MUX10PC.esImportante();
         if (this.UControlSelecMUX10.valorSignal.valorEnDecimal() == 1) {
            this.MUX7MUX10.esImportante();
         } else {
            this.UControlNPC.esImportante();
         }
      }

      if (this.ControlMUX8.obtenerValor().valorEnBinario().equals("0")) {
         this.MUX8RegPila.rellenarValor(this.ST4ALUResulMUX8.obtenerValor());
      } else {
         this.MUX8RegPila.rellenarValor(this.RESTMUX8.obtenerValor());
      }

      if (this.ControlEscribirRegPila.obtenerValor().valorEnDecimal() == 1) {
         this.RegPila.copiar(this.MUX8RegPila.obtenerValor());
         if (inst != null) {
            this.MUX8RegPila.esImportante();
            this.RegPila.esImportante();
            if (this.ControlMUX8.obtenerValor().valorEnBinario().equals("0")) {
               this.ST4ALUResulMUX8.esImportante();
            } else {
               this.RESTMUX8.esImportante();
               this.ST4RegPilaREST.esImportante();
            }
         }
      }

      if (this.ControlMUX6.obtenerValor().valorEnBinario().equals("000")) {
         this.MUX6Registros.rellenarValor(this.ST4RLOMUX6.obtenerValor());
         if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1 && inst != null) {
            this.ST4RLOMUX6.esImportante();
            this.ST4RLO.esImportante();
         }
      } else if (this.ControlMUX6.obtenerValor().valorEnBinario().equals("001")) {
         this.MUX6Registros.rellenarValor(this.ST4RHIMUX6.obtenerValor());
         if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1 && inst != null) {
            this.ST4RHIMUX6.esImportante();
            this.ST4RHI.esImportante();
         }
      } else if (this.ControlMUX6.obtenerValor().valorEnBinario().equals("010")) {
         this.MUX6Registros.rellenarValor(this.ST4OpInmediatoMUX6.obtenerValor());
         if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1 && inst != null) {
            this.ST4OpInmediatoMUX6.esImportante();
            this.ST4OpInmediato.esImportante();
         }
      } else if (this.ControlMUX6.obtenerValor().valorEnBinario().equals("011")) {
         this.MUX6Registros.rellenarValor(this.ST4Op2MUX6.obtenerValor());
         if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1 && inst != null) {
            this.ST4Op2MUX6.esImportante();
            this.ST4Op2.esImportante();
         }
      } else if (this.ControlMUX6.obtenerValor().valorEnBinario().equals("100")) {
         this.MUX6Registros.rellenarValor(this.ST4ALUResulMUX6.obtenerValor());
         if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1 && inst != null) {
            this.ST4ALUResulMUX6.esImportante();
            this.ST4ALUResul.esImportante();
         }
      } else if (this.ControlMUX6.obtenerValor().valorEnBinario().equals("101")) {
         this.MUX6Registros.rellenarValor(this.ST4DatoLeidoMUX6.obtenerValor());
         if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1 && inst != null) {
            this.ST4DatoLeidoMUX6.esImportante();
            this.ST4DatoLeido.esImportante();
         }
      }

      if (this.ControlEscribirRegistro.obtenerValor().valorEnDecimal() == 1) {
         Registro valorAsignado = null;
         Registro valorAntiguo = this.regs[this.ST4RegResulOpResul.obtenerValor().valorEnDecimal()].segmento(0, 31);
         if (this.ST4TamanyoRegistros.obtenerValor().valorEnDecimal() == 0) {
            valorAsignado = valorAntiguo.segmento(0, 23).concatenarCon(this.MUX6Registros.obtenerValor().segmento(24, 31));
         } else if (this.ST4TamanyoRegistros.obtenerValor().valorEnDecimal() == 1) {
            valorAsignado = valorAntiguo.segmento(0, 15).concatenarCon(this.MUX6Registros.obtenerValor().segmento(16, 31));
         } else if (this.ST4TamanyoRegistros.obtenerValor().valorEnDecimal() == 2) {
            valorAsignado = this.MUX6Registros.obtenerValor().segmento(0, 31);
         }

         this.regs[this.ST4RegResulOpResul.obtenerValor().valorEnDecimal()].copiar(valorAsignado);
         if (inst != null) {
            this.MUX6Registros.esImportante();
            this.ST4TamanyoRegistros.esImportante();
         }
      }

      this.ST4TamanyoGenRegEst.rellenarValor(this.ST4Tamanyo);
      this.MUX6GenRegEst.rellenarValor(this.MUX6Registros.obtenerValor());
      Registro aux;
      if (this.ST4TamanyoGenRegEst.obtenerValor().valorEnDecimal() == 0) {
         aux = this.MUX6GenRegEst.obtenerValor().segmento(24, 31);
      } else if (this.ST4TamanyoGenRegEst.obtenerValor().valorEnDecimal() == 1) {
         aux = this.MUX6GenRegEst.obtenerValor().segmento(16, 31);
      } else {
         aux = this.MUX6GenRegEst.obtenerValor().segmento(0, 31);
      }

      Registro zero = new Registro(1);
      if (aux.igual(Registro.regDec(32, 0))) {
         zero.rellenarConDecimal(1);
      } else {
         zero.rellenarConDecimal(0);
      }

      Registro neg = new Registro(1);
      if (aux.esNegativo()) {
         neg.rellenarConDecimal(1);
      } else {
         neg.rellenarConDecimal(0);
      }

      this.GenRegEstMUX5.rellenarValor(Registro.regDec(2, 0).concatenarCon(zero.concatenarCon(neg)));
      if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("00")) {
         this.MUX5RegEstado.rellenarValor(this.ST4OpInmediatoMUX5.obtenerValor());
      } else if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("01")) {
         this.MUX5RegEstado.rellenarValor(this.ST4DatoLeidoMUX5.obtenerValor());
      } else if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("10")) {
         this.MUX5RegEstado.rellenarValor(this.GenRegEstMUX5.obtenerValor());
      } else if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("11")) {
         this.MUX5RegEstado.rellenarValor(this.ST4RegEstadoMUX5.obtenerValor());
      }

      if (this.ControlEscribirRegEstado.obtenerValor().valorEnDecimal() == 1) {
         this.RegEstado.copiar(this.MUX5RegEstado.obtenerValor());
         this.MUX5RegEstado.esImportante();
         this.RegEstado.esImportante();
         if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("00")) {
            this.ST4OpInmediatoMUX5.esImportante();
         } else if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("01")) {
            this.ST4DatoLeidoMUX5.esImportante();
         } else if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("10")) {
            this.MUX6GenRegEst.esImportante();
            this.GenRegEstMUX5.esImportante();
         } else if (this.ControlMUX5.obtenerValor().valorEnBinario().equals("11")) {
            this.ST4RegEstadoMUX5.esImportante();
         }
      }

      if (inst != null) {
         for (Signal s : this.vectorSignals) {
            if (s.obtenerEtapa() == 5) {
               s.activar();
            }
         }

         this.activarRegsEtapa(5);
      }
   }

   public void activarRegsEtapa(int etapa) {
      for (Registro r : this.vectorRegistros) {
         if (r.obtenerEtapa() == etapa) {
            r.activar();
         }
      }
   }

   public void desactivarSignals() {
      for (Signal s : this.vectorSignals) {
         s.desactivar();
      }

      for (Registro r : this.vectorRegistros) {
         r.desactivar();
      }
   }

   public void desactivarEtapa(int etapa) {
      for (Signal s : this.vectorSignals) {
         if (s.obtenerEtapa() == etapa) {
            s.desactivar();
         }
      }

      for (Registro r : this.vectorRegistros) {
         if (r.obtenerEtapa() == etapa) {
            r.desactivar();
         }
      }
   }

   public void desactivarImportantes() {
      for (Signal s : this.vectorSignals) {
         s.yaNoEsImportante();
      }

      for (Registro r : this.vectorRegistros) {
         r.yaNoEsImportante();
      }
   }

   public void desactivarImportantesEtapa(int etapa) {
      for (Signal s : this.vectorSignals) {
         if (s.obtenerEtapa() == etapa) {
            s.yaNoEsImportante();
         }
      }

      for (Registro r : this.vectorRegistros) {
         if (r.obtenerEtapa() == etapa) {
            r.yaNoEsImportante();
         }
      }
   }

   private void freirEtapa1() {
      this.etapaFrita[0] = true;
      this.ST1PC.rellenarConDecimal(0);
      this.ST1Instruccion.rellenarConDecimal(0);
   }

   private void freirEtapa2() {
      this.etapaFrita[1] = true;
      this.ST2PC.rellenarConDecimal(0);
      this.ST2ALUOp.rellenarConDecimal(0);
      this.ST2OpInmediato.rellenarConDecimal(0);
      this.ST2Op1.rellenarConDecimal(0);
      this.ST2Op2.rellenarConDecimal(0);
      this.ST2Tamanyo.rellenarConDecimal(0);
      this.ST2TamanyoALU.rellenarConDecimal(0);
      this.ST2RegPila.rellenarConDecimal(0);
      this.ST2RegEstado.rellenarConDecimal(0);
      this.ST2RegResul.rellenarConDecimal(0);
      this.ST2ControlST3.rellenarConDecimal(0);
      this.ST2ControlST4.rellenarConDecimal(0);
      this.ST2ControlST5.rellenarConDecimal(0);
   }

   private void freirEtapa3() {
      this.etapaFrita[2] = true;
      this.ST3PC.rellenarConDecimal(0);
      this.ST3OpInmediato.rellenarConDecimal(0);
      this.ST3ALUResul.rellenarConDecimal(0);
      this.ST3Op2.rellenarConDecimal(0);
      this.ST3RegPila.rellenarConDecimal(0);
      this.ST3RegEstado.rellenarConDecimal(0);
      this.ST3RegResul.rellenarConDecimal(0);
      this.ST3Tamanyo.rellenarConDecimal(0);
      this.ST3ControlST4.rellenarConDecimal(0);
      this.ST3ControlST5.rellenarConDecimal(0);
   }

   private void freirEtapa4() {
      this.etapaFrita[3] = true;
      this.ST4OpInmediato.rellenarConDecimal(0);
      this.ST4RegEstado.rellenarConDecimal(0);
      this.ST4ALUResul.rellenarConDecimal(0);
      this.ST4DatoLeido.rellenarConDecimal(0);
      this.ST4Tamanyo.rellenarConDecimal(0);
      this.ST4RegPila.rellenarConDecimal(0);
      this.ST4RegResul.rellenarConDecimal(0);
      this.ST4RHI.rellenarConDecimal(0);
      this.ST4RLO.rellenarConDecimal(0);
      this.ST4ControlST5.rellenarConDecimal(0);
   }
}
