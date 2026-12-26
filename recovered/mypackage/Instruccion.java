package mypackage;

import java.awt.Color;
import java.io.Serializable;

public class Instruccion implements Serializable {
   public Registro palabra;
   public String identificador;
   public String arg1;
   public String arg2;
   public String arg3;
   public int numargs;
   public String tamanyo;
   public String idprincipal;
   public String identificadorTotal;
   public String argEsc;
   public String argLec1;
   public String argLec2;
   public boolean tocaPila;
   public boolean escribeRegEstado;
   public boolean leeRegEstado;
   public Color micolorActivada;
   public Color micolorDesactivada;
   public String cod_error;
   public boolean saltamos;
   public boolean escribimosMemoria;
   public Registro miDireccion;

   void $init$() {
      this.cod_error = "";
      this.saltamos = false;
   }

   public Instruccion(Registro palabra) {
      this.$init$();
      this.palabra = new Registro(palabra.numBits());
      this.palabra.copiar(palabra);
      Registro opcode = new Registro(6);
      opcode.copiar(palabra.segmento(0, 5));
      Registro extopcode = new Registro(6);
      extopcode.copiar(palabra.segmento(26, 31));
      this.identificador = "";
      this.arg1 = "";
      this.arg2 = "";
      this.arg3 = "";
      if (opcode.igual(Registro.regDec(6, 0))) {
         this.identificador = "NOP";
      } else if (opcode.igual(Registro.regBin(6, "100000"))) {
         this.identificador = "LOAD.b";
      } else if (opcode.igual(Registro.regBin(6, "100001"))) {
         this.identificador = "LOAD.hw";
      } else if (opcode.igual(Registro.regBin(6, "100010"))) {
         this.identificador = "LOAD.w";
      } else if (opcode.igual(Registro.regBin(6, "100011"))) {
         this.identificador = "LOAD.b";
      } else if (opcode.igual(Registro.regBin(6, "100100"))) {
         this.identificador = "LOAD.hw";
      } else if (opcode.igual(Registro.regBin(6, "100101"))) {
         this.identificador = "LOAD.w";
      } else if (opcode.igual(Registro.regBin(6, "100110"))) {
         this.identificador = "LOADR.b";
      } else if (opcode.igual(Registro.regBin(6, "100111"))) {
         this.identificador = "LOADR.hw";
      } else if (opcode.igual(Registro.regBin(6, "101000"))) {
         this.identificador = "LOADR.w";
      } else if (opcode.igual(Registro.regBin(6, "101001"))) {
         this.identificador = "STORE.b";
      } else if (opcode.igual(Registro.regBin(6, "101010"))) {
         this.identificador = "STORE.hw";
      } else if (opcode.igual(Registro.regBin(6, "101011"))) {
         this.identificador = "STORE.w";
      } else if (opcode.igual(Registro.regBin(6, "101100"))) {
         this.identificador = "STORE.b";
      } else if (opcode.igual(Registro.regBin(6, "101101"))) {
         this.identificador = "STORE.hw";
      } else if (opcode.igual(Registro.regBin(6, "101110"))) {
         this.identificador = "STORE.w";
      } else if (opcode.igual(Registro.regBin(6, "101111"))) {
         this.identificador = "STORER.b";
      } else if (opcode.igual(Registro.regBin(6, "110000"))) {
         this.identificador = "STORER.hw";
      } else if (opcode.igual(Registro.regBin(6, "110001"))) {
         this.identificador = "STORER.w";
      } else if (opcode.igual(Registro.regBin(6, "110010"))) {
         this.identificador = "LOADST";
      } else if (opcode.igual(Registro.regBin(6, "110011"))) {
         this.identificador = "STOREST";
      } else if (opcode.igual(Registro.regBin(6, "110100"))) {
         this.identificador = "MOVEI";
      } else if (opcode.igual(Registro.regBin(6, "110101"))) {
         this.identificador = "MOVEIST";
      } else if (opcode.igual(Registro.regBin(6, "110110"))) {
         this.identificador = "ADDI.b";
      } else if (opcode.igual(Registro.regBin(6, "110111"))) {
         this.identificador = "ADDI.hw";
      } else if (opcode.igual(Registro.regBin(6, "111000"))) {
         this.identificador = "ADDI.w";
      } else if (opcode.igual(Registro.regBin(6, "111001"))) {
         this.identificador = "SUBI.b";
      } else if (opcode.igual(Registro.regBin(6, "111010"))) {
         this.identificador = "SUBI.hw";
      } else if (opcode.igual(Registro.regBin(6, "111011"))) {
         this.identificador = "SUBI.w";
      } else if (opcode.igual(Registro.regBin(6, "111100"))) {
         this.identificador = "ANDI";
      } else if (opcode.igual(Registro.regBin(6, "111101"))) {
         this.identificador = "ORI";
      } else if (opcode.igual(Registro.regBin(6, "111110"))) {
         this.identificador = "JUMPR";
      } else if (opcode.igual(Registro.regBin(6, "111111"))) {
         this.identificador = "JSUBR";
      } else if (opcode.igual(Registro.regBin(6, "010000"))) {
         this.identificador = "JUMP";
      } else if (opcode.igual(Registro.regBin(6, "010001"))) {
         this.identificador = "JSUB";
      } else if (opcode.igual(Registro.regBin(6, "010010"))) {
         this.identificador = "JAC";
      } else if (opcode.igual(Registro.regBin(6, "010011"))) {
         this.identificador = "JOV";
      } else if (opcode.igual(Registro.regBin(6, "010100"))) {
         this.identificador = "JZ";
      } else if (opcode.igual(Registro.regBin(6, "010101"))) {
         this.identificador = "JNEG";
      } else if (opcode.igual(Registro.regBin(6, "010110"))) {
         this.identificador = "JSAC";
      } else if (opcode.igual(Registro.regBin(6, "010111"))) {
         this.identificador = "JSOV";
      } else if (opcode.igual(Registro.regBin(6, "011000"))) {
         this.identificador = "JSZ";
      } else if (opcode.igual(Registro.regBin(6, "011001"))) {
         this.identificador = "JSNEG";
      } else if (opcode.igual(Registro.regBin(6, "011010"))) {
         this.identificador = "RET";
      } else if (opcode.igual(Registro.regBin(6, "011011"))) {
         this.identificador = "RETE";
      } else if (opcode.igual(Registro.regBin(6, "001000"))) {
         if (extopcode.igual(Registro.regBin(6, "000000"))) {
            this.identificador = "MOVE.b";
         } else if (extopcode.igual(Registro.regBin(6, "000001"))) {
            this.identificador = "MOVE.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000010"))) {
            this.identificador = "MOVE.w";
         } else if (extopcode.igual(Registro.regBin(6, "000011"))) {
            this.identificador = "MOVEHI";
         } else if (extopcode.igual(Registro.regBin(6, "000100"))) {
            this.identificador = "MOVELO";
         }
      } else if (opcode.igual(Registro.regBin(6, "001001"))) {
         if (extopcode.igual(Registro.regBin(6, "000000"))) {
            this.identificador = "ADD.b";
         } else if (extopcode.igual(Registro.regBin(6, "000001"))) {
            this.identificador = "ADD.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000010"))) {
            this.identificador = "ADD.w";
         } else if (extopcode.igual(Registro.regBin(6, "000011"))) {
            this.identificador = "SUB.b";
         } else if (extopcode.igual(Registro.regBin(6, "000100"))) {
            this.identificador = "SUB.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000101"))) {
            this.identificador = "SUB.w";
         } else if (extopcode.igual(Registro.regBin(6, "000110"))) {
            this.identificador = "MULU.b";
         } else if (extopcode.igual(Registro.regBin(6, "000111"))) {
            this.identificador = "MULU.hw";
         } else if (extopcode.igual(Registro.regBin(6, "001000"))) {
            this.identificador = "MULU.w";
         } else if (extopcode.igual(Registro.regBin(6, "001001"))) {
            this.identificador = "MULS.b";
         } else if (extopcode.igual(Registro.regBin(6, "001010"))) {
            this.identificador = "MULS.hw";
         } else if (extopcode.igual(Registro.regBin(6, "001011"))) {
            this.identificador = "MULS.w";
         } else if (extopcode.igual(Registro.regBin(6, "001100"))) {
            this.identificador = "DIVU.b";
         } else if (extopcode.igual(Registro.regBin(6, "001101"))) {
            this.identificador = "DIVU.hw";
         } else if (extopcode.igual(Registro.regBin(6, "001110"))) {
            this.identificador = "DIVU.w";
         } else if (extopcode.igual(Registro.regBin(6, "001111"))) {
            this.identificador = "DIVS.b";
         } else if (extopcode.igual(Registro.regBin(6, "010000"))) {
            this.identificador = "DIVS.hw";
         } else if (extopcode.igual(Registro.regBin(6, "010001"))) {
            this.identificador = "DIVS.w";
         }
      } else if (opcode.igual(Registro.regBin(6, "001010"))) {
         if (extopcode.igual(Registro.regBin(6, "000000"))) {
            this.identificador = "AND.b";
         } else if (extopcode.igual(Registro.regBin(6, "000001"))) {
            this.identificador = "AND.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000010"))) {
            this.identificador = "AND.w";
         } else if (extopcode.igual(Registro.regBin(6, "000011"))) {
            this.identificador = "OR.b";
         } else if (extopcode.igual(Registro.regBin(6, "000100"))) {
            this.identificador = "OR.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000101"))) {
            this.identificador = "OR.w";
         } else if (extopcode.igual(Registro.regBin(6, "000110"))) {
            this.identificador = "NOT.b";
         } else if (extopcode.igual(Registro.regBin(6, "000111"))) {
            this.identificador = "NOT.hw";
         } else if (extopcode.igual(Registro.regBin(6, "001000"))) {
            this.identificador = "NOT.w";
         }
      } else if (opcode.igual(Registro.regBin(6, "001011"))) {
         if (extopcode.igual(Registro.regBin(6, "000000"))) {
            this.identificador = "SHIFTL.b";
         } else if (extopcode.igual(Registro.regBin(6, "000001"))) {
            this.identificador = "SHIFTL.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000010"))) {
            this.identificador = "SHIFTL.w";
         } else if (extopcode.igual(Registro.regBin(6, "000011"))) {
            this.identificador = "SHIFTR.b";
         } else if (extopcode.igual(Registro.regBin(6, "000100"))) {
            this.identificador = "SHIFTR.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000101"))) {
            this.identificador = "SHIFTR.w";
         } else if (extopcode.igual(Registro.regBin(6, "000110"))) {
            this.identificador = "ROTL.b";
         } else if (extopcode.igual(Registro.regBin(6, "000111"))) {
            this.identificador = "ROTL.hw";
         } else if (extopcode.igual(Registro.regBin(6, "001000"))) {
            this.identificador = "ROTL.w";
         } else if (extopcode.igual(Registro.regBin(6, "001001"))) {
            this.identificador = "ROTR.b";
         } else if (extopcode.igual(Registro.regBin(6, "001010"))) {
            this.identificador = "ROTR.hw";
         } else if (extopcode.igual(Registro.regBin(6, "001011"))) {
            this.identificador = "ROTR.w";
         }
      } else if (opcode.igual(Registro.regBin(6, "001100"))) {
         if (extopcode.igual(Registro.regBin(6, "000000"))) {
            this.identificador = "PUSH.b";
         } else if (extopcode.igual(Registro.regBin(6, "000001"))) {
            this.identificador = "PUSH.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000010"))) {
            this.identificador = "PUSH.w";
         } else if (extopcode.igual(Registro.regBin(6, "000011"))) {
            this.identificador = "POP.b";
         } else if (extopcode.igual(Registro.regBin(6, "000100"))) {
            this.identificador = "POP.hw";
         } else if (extopcode.igual(Registro.regBin(6, "000101"))) {
            this.identificador = "POP.w";
         }
      } else {
         this.identificador = "-";
      }

      this.construcTamanyo();
      String id = new String(this.identificador);
      if (!this.identificador.equals("-")) {
         if (opcode.igual(Registro.regBin(6, "100000")) || opcode.igual(Registro.regBin(6, "100001")) || opcode.igual(Registro.regBin(6, "100010"))) {
            this.arg1 = palabra.segmento(16, 31).valorEnDecimalString();
            this.arg2 = "R" + palabra.segmento(11, 15).valorEnDecimal();
         } else if (opcode.igual(Registro.regBin(6, "101001")) || opcode.igual(Registro.regBin(6, "101010")) || opcode.igual(Registro.regBin(6, "101011"))) {
            this.arg1 = "R" + palabra.segmento(11, 15).valorEnDecimal();
            this.arg2 = palabra.segmento(16, 31).valorEnDecimalString();
         } else if (id.equals("MOVEIST")) {
            if (!palabra.segmento(16, 31).esNegativo()) {
               this.arg1 = "#" + palabra.segmento(16, 31).valorEnDecimal();
            } else {
               this.arg1 = "#-" + palabra.segmento(16, 31).complementoA2().valorEnDecimal();
            }
         } else if (id.equals("MOVEI")) {
            if (!palabra.segmento(16, 31).esNegativo()) {
               this.arg1 = "#" + palabra.segmento(16, 31).valorEnDecimal();
            } else {
               this.arg1 = "#-" + palabra.segmento(16, 31).complementoA2().valorEnDecimal();
            }

            this.arg2 = "R" + palabra.segmento(11, 15).valorEnDecimal();
         } else if (id.equals("LOADST") || id.equals("STOREST") || id.equals("JUMPR") || id.equals("JSUBR")) {
            this.arg1 = "R" + palabra.segmento(6, 10).valorEnDecimal();
            if (!palabra.segmento(16, 31).esNegativo()) {
               this.arg2 = "#" + palabra.segmento(16, 31).valorEnDecimal();
            } else {
               this.arg2 = "#-" + palabra.segmento(16, 31).complementoA2().valorEnDecimal();
            }
         } else if (this.idprincipal.equals("STORE")) {
            this.arg2 = "R" + palabra.segmento(6, 10).valorEnDecimal();
            if (!palabra.segmento(16, 31).esNegativo()) {
               this.arg3 = "#" + palabra.segmento(16, 31).valorEnDecimal();
            } else {
               this.arg3 = "#-" + palabra.segmento(16, 31).complementoA2().valorEnDecimal();
            }

            this.arg1 = "R" + palabra.segmento(11, 15).valorEnDecimal();
         } else if (this.idprincipal.equals("LOAD") || this.idprincipal.equals("ADDI") || this.idprincipal.equals("SUBI")) {
            this.arg1 = "R" + palabra.segmento(6, 10).valorEnDecimal();
            if (!palabra.segmento(16, 31).esNegativo()) {
               this.arg2 = "#" + palabra.segmento(16, 31).valorEnDecimal();
            } else {
               this.arg2 = "#-" + palabra.segmento(16, 31).complementoA2().valorEnDecimal();
            }

            this.arg3 = "R" + palabra.segmento(11, 15).valorEnDecimal();
         } else if (id.equals("ANDI") || id.equals("ORI")) {
            this.arg1 = "R" + palabra.segmento(6, 10).valorEnDecimal();
            this.arg2 = "#" + palabra.segmento(16, 31).valorEnDecimal();
            this.arg3 = "R" + palabra.segmento(11, 15).valorEnDecimal();
         } else if (id.equals("MOVEHI") || id.equals("MOVELO") || this.idprincipal.equals("POP")) {
            this.arg1 = "R" + palabra.segmento(16, 20).valorEnDecimal();
         } else if (this.idprincipal.equals("PUSH")) {
            this.arg1 = "R" + palabra.segmento(11, 15).valorEnDecimal();
         } else if (this.idprincipal.equals("NOT")) {
            this.arg1 = "R" + palabra.segmento(6, 10).valorEnDecimal();
            this.arg2 = "R" + palabra.segmento(16, 20).valorEnDecimal();
         } else if (this.idprincipal.equals("MOVE")) {
            this.arg1 = "R" + palabra.segmento(11, 15).valorEnDecimal();
            this.arg2 = "R" + palabra.segmento(16, 20).valorEnDecimal();
         } else if (!this.idprincipal.equals("SHIFTL")
            && !this.idprincipal.equals("SHIFTR")
            && !this.idprincipal.equals("ROTL")
            && !this.idprincipal.equals("ROTR")) {
            if (this.devolverFormato().equals("A")) {
               this.arg1 = "R" + palabra.segmento(6, 10).valorEnDecimal();
               this.arg2 = "R" + palabra.segmento(11, 15).valorEnDecimal();
               this.arg3 = "R" + palabra.segmento(16, 20).valorEnDecimal();
            } else if (!id.equals("RET") && !id.equals("RETE") && !id.equals("NOP") && this.devolverFormato().equals("C")) {
               if (!palabra.segmento(6, 31).esNegativo()) {
                  this.arg1 = "#" + palabra.segmento(6, 31).valorEnDecimal();
               } else {
                  this.arg1 = "#-" + palabra.segmento(6, 31).complementoA2().valorEnDecimal();
               }
            }
         } else {
            this.arg1 = "R" + palabra.segmento(6, 10).valorEnDecimal();
            if (!palabra.segmento(21, 25).esNegativo()) {
               this.arg2 = "#" + palabra.segmento(21, 25).valorEnDecimal();
            } else {
               this.arg2 = "#-" + palabra.segmento(21, 25).complementoA2().valorEnDecimal();
            }

            this.arg3 = "R" + palabra.segmento(16, 20).valorEnDecimal();
         }
      }

      this.construirLecEsc();
      this.identificadorTotal = this.identificador;
      if (this.arg1 != "") {
         this.identificadorTotal = this.identificadorTotal + " " + this.arg1;
         if (this.arg2 != "") {
            this.identificadorTotal = this.identificadorTotal + ", " + this.arg2;
            if (this.arg3 != "") {
               this.identificadorTotal = this.identificadorTotal + ", " + this.arg3;
            }
         }
      }
   }

   public Instruccion(String inst) {
      this.$init$();
      int indi = inst.indexOf(" ");
      if (indi == -1) {
         this.identificador = inst;
         this.idprincipal = inst;
         this.arg1 = "";
         this.arg2 = "";
         this.arg3 = "";
         this.tamanyo = "";
      } else {
         this.identificador = inst.substring(0, indi);
         this.construcTamanyo();
         String args = inst.substring(indi + 1);
         this.identificadorTotal = args;
         this.constructArgs(args);
      }

      Registro opcode = new Registro(6);
      Registro extopcode = new Registro(6);
      int a1 = 0;
      int a2 = 0;
      int a3 = 0;
      if (!this.arg1.equals("") && this.arg1.length() > 1) {
         a1 = Integer.parseInt(this.arg1.substring(1));
      }

      if (!this.arg2.equals("") && this.arg2.length() > 1) {
         a2 = Integer.parseInt(this.arg2.substring(1));
      }

      if (!this.arg3.equals("") && this.arg3.length() > 1) {
         a3 = Integer.parseInt(this.arg3.substring(1));
      }

      if (!this.tamanyo.equals("b") && !this.tamanyo.equals("hw") && !this.tamanyo.equals("w") && !this.tamanyo.equals("")) {
         this.cod_error = "Tamaño incorrecto.";
      } else if (this.idprincipal.equals("LOAD")) {
         if (!this.tamanyo.equals("")) {
            if (this.arg2.equals("")) {
               this.cod_error = "Número incorrecto de parámetros. Consultar sintaxis de la instrucción";
            } else if (this.arg3.equals("")) {
               a1 = Integer.parseInt(this.arg1);
               if (this.arg2.substring(0, 1).equals("R")) {
                  if (this.tamanyo.equals("b")) {
                     opcode = Registro.regBin(6, "100000");
                  } else if (this.tamanyo.equals("hw")) {
                     opcode = Registro.regBin(6, "100001");
                  } else if (this.tamanyo.equals("w")) {
                     opcode = Registro.regBin(6, "100010");
                  }

                  if (a1 > 65535) {
                     this.cod_error = "Valor de dirección excesivo. Sólo se disponen de 16 bits para direccionamiento absoluto.";
                     this.palabra = null;
                  } else {
                     this.palabra = opcode.concatenarCon(Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a2).concatenarCon(Registro.regDec(16, a1))));
                  }
               } else {
                  this.cod_error = "Parámetros Incorrectos";
               }
            } else if (this.arg1.substring(0, 1).equals("R") && this.arg2.substring(0, 1).equals("#") && this.arg3.substring(0, 1).equals("R")) {
               if (this.tamanyo.equals("b")) {
                  opcode = Registro.regBin(6, "100011");
               } else if (this.tamanyo.equals("hw")) {
                  opcode = Registro.regBin(6, "100100");
               } else if (this.tamanyo.equals("w")) {
                  opcode = Registro.regBin(6, "100101");
               }

               if (a2 > 32767 || a2 < -32768) {
                  this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
               } else if (a2 >= 0) {
                  this.palabra = opcode.concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(16, a2))));
               } else {
                  this.palabra = opcode.concatenarCon(
                     Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(16, -a2).complementoA2()))
                  );
               }
            } else {
               this.cod_error = "Parámetros Incorrectos.";
            }
         } else {
            this.cod_error = "Tamaño ausente.";
         }
      } else if (this.idprincipal.equals("STORE")) {
         if (!this.tamanyo.equals("")) {
            if (this.arg3.equals("")) {
               a2 = Integer.parseInt(this.arg2);
               if (this.tamanyo.equals("b")) {
                  opcode = Registro.regBin(6, "101001");
               } else if (this.tamanyo.equals("hw")) {
                  opcode = Registro.regBin(6, "101010");
               } else if (this.tamanyo.equals("w")) {
                  opcode = Registro.regBin(6, "101011");
               }

               if (a2 > 65535) {
                  this.cod_error = "Valor de dirección excesivo. Sólo se disponen de 16 bits para direccionamiento absoluto.";
                  this.palabra = null;
               } else {
                  this.palabra = opcode.concatenarCon(Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(16, a2))));
               }
            } else if (this.arg1.substring(0, 1).equals("R") && this.arg2.substring(0, 1).equals("R") && this.arg3.substring(0, 1).equals("#")) {
               if (this.tamanyo.equals("b")) {
                  opcode = Registro.regBin(6, "101100");
               } else if (this.tamanyo.equals("hw")) {
                  opcode = Registro.regBin(6, "101101");
               } else if (this.tamanyo.equals("w")) {
                  opcode = Registro.regBin(6, "101110");
               }

               if (a3 <= 32767 && a3 >= -32768) {
                  this.palabra = opcode.concatenarCon(Registro.regDec(5, a2).concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(16, a3))));
               } else {
                  this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
               }
            } else {
               this.cod_error = "Parámetros Incorrectos";
            }
         } else {
            this.cod_error = "Tamaño ausente.";
         }
      } else {
         if (this.identificador.equals("NOP")) {
            opcode = Registro.regDec(6, 0);
         } else if (this.identificador.equals("LOADST")) {
            opcode = Registro.regBin(6, "110010");
         } else if (this.identificador.equals("STOREST")) {
            opcode = Registro.regBin(6, "110011");
         } else if (this.identificador.equals("MOVEI")) {
            opcode = Registro.regBin(6, "110100");
         } else if (this.identificador.equals("MOVEIST")) {
            opcode = Registro.regBin(6, "110101");
         } else if (this.identificador.equals("ADDI.b")) {
            opcode = Registro.regBin(6, "110110");
         } else if (this.identificador.equals("ADDI.hw")) {
            opcode = Registro.regBin(6, "110111");
         } else if (this.identificador.equals("ADDI.w")) {
            opcode = Registro.regBin(6, "111000");
         } else if (this.identificador.equals("SUBI.b")) {
            opcode = Registro.regBin(6, "111001");
         } else if (this.identificador.equals("SUBI.hw")) {
            opcode = Registro.regBin(6, "111010");
         } else if (this.identificador.equals("SUBI.w")) {
            opcode = Registro.regBin(6, "111011");
         } else if (this.identificador.equals("ANDI")) {
            opcode = Registro.regBin(6, "111100");
         } else if (this.identificador.equals("ORI")) {
            opcode = Registro.regBin(6, "111101");
         } else if (this.identificador.equals("JUMPR")) {
            opcode = Registro.regBin(6, "111110");
         } else if (this.identificador.equals("JSUBR")) {
            opcode = Registro.regBin(6, "111111");
         } else if (this.identificador.equals("JUMP")) {
            opcode = Registro.regBin(6, "010000");
         } else if (this.identificador.equals("JSUB")) {
            opcode = Registro.regBin(6, "010001");
         } else if (this.identificador.equals("JAC")) {
            opcode = Registro.regBin(6, "010010");
         } else if (this.identificador.equals("JOV")) {
            opcode = Registro.regBin(6, "010011");
         } else if (this.identificador.equals("JOV")) {
            opcode = Registro.regBin(6, "010011");
         } else if (this.identificador.equals("JZ")) {
            opcode = Registro.regBin(6, "010100");
         } else if (this.identificador.equals("JNEG")) {
            opcode = Registro.regBin(6, "010101");
         } else if (this.identificador.equals("JSAC")) {
            opcode = Registro.regBin(6, "010110");
         } else if (this.identificador.equals("JSOV")) {
            opcode = Registro.regBin(6, "010111");
         } else if (this.identificador.equals("JSZ")) {
            opcode = Registro.regBin(6, "011000");
         } else if (this.identificador.equals("JSNEG")) {
            opcode = Registro.regBin(6, "011001");
         } else if (this.identificador.equals("RET")) {
            opcode = Registro.regBin(6, "011010");
         } else if (this.identificador.equals("RETE")) {
            opcode = Registro.regBin(6, "011011");
         } else if (this.identificador.equals("MOVE.b")) {
            opcode = Registro.regBin(6, "001000");
            extopcode = Registro.regBin(6, "000000");
         } else if (this.identificador.equals("MOVE.hw")) {
            opcode = Registro.regBin(6, "001000");
            extopcode = Registro.regBin(6, "000001");
         } else if (this.identificador.equals("MOVE.w")) {
            opcode = Registro.regBin(6, "001000");
            extopcode = Registro.regBin(6, "000010");
         } else if (this.identificador.equals("MOVEHI")) {
            opcode = Registro.regBin(6, "001000");
            extopcode = Registro.regBin(6, "000011");
         } else if (this.identificador.equals("MOVELO")) {
            opcode = Registro.regBin(6, "001000");
            extopcode = Registro.regBin(6, "000100");
         } else if (this.identificador.equals("ADD.b")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000000");
         } else if (this.identificador.equals("ADD.hw")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000001");
         } else if (this.identificador.equals("ADD.w")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000010");
         } else if (this.identificador.equals("SUB.b")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000011");
         } else if (this.identificador.equals("SUB.hw")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000100");
         } else if (this.identificador.equals("SUB.w")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000101");
         } else if (this.identificador.equals("MULU.b")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000110");
         } else if (this.identificador.equals("MULU.hw")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "000111");
         } else if (this.identificador.equals("MULU.w")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001000");
         } else if (this.identificador.equals("MULS.b")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001001");
         } else if (this.identificador.equals("MULS.hw")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001010");
         } else if (this.identificador.equals("MULS.w")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001011");
         } else if (this.identificador.equals("DIVU.b")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001100");
         } else if (this.identificador.equals("DIVU.hw")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001101");
         } else if (this.identificador.equals("DIVU.w")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001110");
         } else if (this.identificador.equals("DIVS.b")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "001111");
         } else if (this.identificador.equals("DIVS.hw")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "010000");
         } else if (this.identificador.equals("DIVS.w")) {
            opcode = Registro.regBin(6, "001001");
            extopcode = Registro.regBin(6, "010001");
         } else if (this.identificador.equals("AND.b")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000000");
         } else if (this.identificador.equals("AND.hw")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000001");
         } else if (this.identificador.equals("AND.w")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000010");
         } else if (this.identificador.equals("OR.b")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000011");
         } else if (this.identificador.equals("OR.hw")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000100");
         } else if (this.identificador.equals("OR.w")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000101");
         } else if (this.identificador.equals("OR.w")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000101");
         } else if (this.identificador.equals("NOT.b")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000110");
         } else if (this.identificador.equals("NOT.hw")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "000111");
         } else if (this.identificador.equals("NOT.w")) {
            opcode = Registro.regBin(6, "001010");
            extopcode = Registro.regBin(6, "001000");
         } else if (this.identificador.equals("SHIFTL.b")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000000");
         } else if (this.identificador.equals("SHIFTL.hw")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000001");
         } else if (this.identificador.equals("SHIFTL.w")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000010");
         } else if (this.identificador.equals("SHIFTR.b")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000011");
         } else if (this.identificador.equals("SHIFTR.hw")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000100");
         } else if (this.identificador.equals("SHIFTR.w")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000101");
         } else if (this.identificador.equals("ROTL.b")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000110");
         } else if (this.identificador.equals("ROTL.hw")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "000111");
         } else if (this.identificador.equals("ROTL.w")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "001000");
         } else if (this.identificador.equals("ROTR.b")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "001001");
         } else if (this.identificador.equals("ROTR.hw")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "001010");
         } else if (this.identificador.equals("ROTR.w")) {
            opcode = Registro.regBin(6, "001011");
            extopcode = Registro.regBin(6, "001011");
         } else if (this.identificador.equals("PUSH.b")) {
            opcode = Registro.regBin(6, "001100");
            extopcode = Registro.regBin(6, "000000");
         } else if (this.identificador.equals("PUSH.hw")) {
            opcode = Registro.regBin(6, "001100");
            extopcode = Registro.regBin(6, "000001");
         } else if (this.identificador.equals("PUSH.w")) {
            opcode = Registro.regBin(6, "001100");
            extopcode = Registro.regBin(6, "000010");
         } else if (this.identificador.equals("POP.b")) {
            opcode = Registro.regBin(6, "001100");
            extopcode = Registro.regBin(6, "000011");
         } else if (this.identificador.equals("POP.hw")) {
            opcode = Registro.regBin(6, "001100");
            extopcode = Registro.regBin(6, "000100");
         } else if (this.identificador.equals("POP.w")) {
            opcode = Registro.regBin(6, "001100");
            extopcode = Registro.regBin(6, "000101");
         }

         String id = this.identificador;
         if (!id.equals("LOADST") && !id.equals("STOREST") && !id.equals("JUMPR") && !id.equals("JSUBR")) {
            if (id.equals("MOVEI")) {
               if (a1 > 32767 || a1 < -32768) {
                  this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
               } else if (a1 >= 0) {
                  this.palabra = opcode.concatenarCon(Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a2).concatenarCon(Registro.regDec(16, a1))));
               } else {
                  this.palabra = opcode.concatenarCon(
                     Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a2).concatenarCon(Registro.regDec(16, -a1).complementoA2()))
                  );
               }
            } else if (id.equals("MOVEIST")) {
               if (a1 > 32767 || a1 < -32768) {
                  this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
               } else if (a1 >= 0) {
                  this.palabra = opcode.concatenarCon(Registro.regDec(10, 0).concatenarCon(Registro.regDec(16, a1)));
               } else {
                  this.palabra = opcode.concatenarCon(Registro.regDec(10, 0).concatenarCon(Registro.regDec(16, -a1).complementoA2()));
               }
            } else if (!this.idprincipal.equals("ADDI") && !this.idprincipal.equals("SUBI")) {
               if (!id.equals("ANDI") && !id.equals("ORI")) {
                  if (id.equals("MOVEHI") || id.equals("MOVELO") || id.equals("POP.b") || id.equals("POP.hw") || id.equals("POP.w")) {
                     this.palabra = opcode.concatenarCon(
                        Registro.regDec(10, 0).concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, 0).concatenarCon(extopcode)))
                     );
                  } else if (id.equals("PUSH.b") || id.equals("PUSH.hw") || id.equals("PUSH.w")) {
                     this.palabra = opcode.concatenarCon(
                        Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(10, 0).concatenarCon(extopcode)))
                     );
                  } else if (id.equals("NOT.b") || id.equals("NOT.hw") || id.equals("NOT.w")) {
                     this.palabra = opcode.concatenarCon(
                        Registro.regDec(5, a1)
                           .concatenarCon(
                              Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a2).concatenarCon(Registro.regDec(5, 0).concatenarCon(extopcode)))
                           )
                     );
                  } else if (id.equals("MOVE.b") || id.equals("MOVE.hw") || id.equals("MOVE.w")) {
                     this.palabra = opcode.concatenarCon(
                        Registro.regDec(5, 0)
                           .concatenarCon(
                              Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a2).concatenarCon(Registro.regDec(5, 0).concatenarCon(extopcode)))
                           )
                     );
                  } else if (!this.idprincipal.equals("SHIFTL")
                     && !this.idprincipal.equals("SHIFTR")
                     && !this.idprincipal.equals("ROTL")
                     && !this.idprincipal.equals("ROTR")) {
                     if (opcode.segmento(0, 2).valorEnBinario().equals("001")) {
                        this.palabra = opcode.concatenarCon(
                           Registro.regDec(5, a1)
                              .concatenarCon(
                                 Registro.regDec(5, a2).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(5, 0).concatenarCon(extopcode)))
                              )
                        );
                     } else if (!id.equals("RET") && !id.equals("RETE") && !id.equals("NOP")) {
                        if (opcode.segmento(0, 1).valorEnBinario().equals("01")) {
                           if (a1 > 33554431 || a1 < -33554432) {
                              this.cod_error = "Salto fuera de rango. El número de palabras a saltar es un número de 26 bits representado en complemento a dos.";
                           } else if (a1 >= 0) {
                              this.palabra = opcode.concatenarCon(Registro.regDec(26, a1));
                           } else {
                              this.palabra = opcode.concatenarCon(Registro.regDec(26, -a1).complementoA2());
                           }
                        }
                     } else {
                        this.palabra = opcode.concatenarCon(Registro.regDec(26, 0));
                     }
                  } else {
                     this.palabra = opcode.concatenarCon(
                        Registro.regDec(5, a1)
                           .concatenarCon(
                              Registro.regDec(5, 0).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(5, a2).concatenarCon(extopcode)))
                           )
                     );
                  }
               } else if (a2 > 65535 || a2 < 0) {
                  this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
               } else if (a2 >= 0) {
                  this.palabra = opcode.concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(16, a2))));
               } else {
                  this.palabra = opcode.concatenarCon(
                     Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(16, -a2).complementoA2()))
                  );
               }
            } else if (a2 > 32767 || a2 < -32768) {
               this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
            } else if (a2 >= 0) {
               this.palabra = opcode.concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(16, a2))));
            } else {
               this.palabra = opcode.concatenarCon(
                  Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, a3).concatenarCon(Registro.regDec(16, -a2).complementoA2()))
               );
            }
         } else if (a2 > 32767 || a2 < -32768) {
            this.cod_error = "Valor inmediato fuera de rango. Sólo se disponen de 16 bits para almacenarlo en la palabra de instrucción.";
         } else if (a2 >= 0) {
            this.palabra = opcode.concatenarCon(Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, 0).concatenarCon(Registro.regDec(16, a2))));
         } else {
            this.palabra = opcode.concatenarCon(
               Registro.regDec(5, a1).concatenarCon(Registro.regDec(5, 0).concatenarCon(Registro.regDec(16, -a2).complementoA2()))
            );
         }

         String idp = this.idprincipal;
         if ((
               idp.equals("ADDI")
                  || idp.equals("SUBI")
                  || idp.equals("MOVE")
                  || idp.equals("ADD")
                  || idp.equals("SUB")
                  || idp.equals("MULU")
                  || idp.equals("MULS")
                  || idp.equals("DIVU")
                  || idp.equals("DIVS")
                  || idp.equals("AND")
                  || idp.equals("OR")
                  || idp.equals("PUSH")
                  || idp.equals("POP")
            )
            && !this.tamanyo.equals("b")
            && !this.tamanyo.equals("hw")
            && !this.tamanyo.equals("w")) {
            this.cod_error = "Tamaño de datos incorrecto";
         }
      }

      if (this.palabra == null) {
         if (this.cod_error.equals("")) {
            this.cod_error = "Instrucción mal construida o inexistente.";
         }
      } else {
         this.construirLecEsc();
      }
   }

   private void constructArgs(String args) {
      this.arg1 = "";
      this.arg2 = "";
      this.arg3 = "";
      this.numargs = 0;
      if (args.length() != 0) {
         this.numargs++;
         int indi = args.indexOf(",");
         if (indi == -1) {
            this.arg1 = args;
         } else {
            this.numargs++;
            this.arg1 = args.substring(0, indi);
            String restoargs = args.substring(indi + 1);
            indi = restoargs.indexOf(",");
            if (indi == -1) {
               this.arg2 = restoargs;
            } else {
               this.numargs++;
               this.arg2 = restoargs.substring(0, indi);
               this.arg3 = restoargs.substring(indi + 1);
            }
         }
      }
   }

   private void construcTamanyo() {
      int indi = this.identificador.indexOf(".");
      if (indi == -1) {
         this.idprincipal = this.identificador;
         this.tamanyo = "";
      } else {
         this.idprincipal = this.identificador.substring(0, indi);
         this.tamanyo = this.identificador.substring(indi + 1);
      }
   }

   public String devolverFormato() {
      Registro aux = new Registro(1);
      aux.rellenarConBinario("1");
      Registro aux2 = new Registro(2);
      aux2.rellenarConBinario("01");
      Registro aux3 = new Registro(3);
      aux3.rellenarConBinario("001");
      if (this.palabra.segmento(0, 0).igual(aux)) {
         return "B";
      } else if (this.palabra.segmento(0, 1).igual(aux2)) {
         return "C";
      } else {
         return this.palabra.segmento(0, 2).igual(aux3) ? "A" : "Formato Desconocido";
      }
   }

   public String obtenerMnemonico() {
      String a = this.identificador;
      if (this.arg1 != "") {
         a = a + " " + this.arg1;
         if (this.arg2 != "") {
            a = a + "," + this.arg2;
            if (this.arg3 != "") {
               a = a + "," + this.arg3;
            }
         }
      }

      return a;
   }

   private void construirLecEsc() {
      if (!this.devolverFormato().equals("C")
         && !this.idprincipal.equals("PUSH")
         && !this.idprincipal.equals("STORE")
         && !this.idprincipal.equals("STORER")
         && !this.idprincipal.equals("LOADST")
         && !this.idprincipal.equals("STOREST")
         && !this.idprincipal.equals("JUMPR")
         && !this.idprincipal.equals("JSUBR")
         && !this.idprincipal.equals("NOP")) {
         if (this.devolverFormato().equals("A")) {
            this.argEsc = "R" + this.palabra.segmento(16, 20).valorEnDecimal();
         } else if (this.devolverFormato().equals("B")) {
            this.argEsc = "R" + this.palabra.segmento(11, 15).valorEnDecimal();
         } else {
            this.argEsc = "";
         }
      } else {
         this.argEsc = "";
      }

      if (this.devolverFormato().equals("C")
         || this.idprincipal.equals("POP")
         || this.idprincipal.equals("MOVEHI")
         || this.idprincipal.equals("MOVELO")
         || this.idprincipal.equals("MOVEIST")
         || this.idprincipal.equals("NOP")
         || this.palabra.segmento(0, 5).valorEnBinario().equals("100000")
         || this.palabra.segmento(0, 5).valorEnBinario().equals("100001")
         || this.palabra.segmento(0, 5).valorEnBinario().equals("100010")
         || this.palabra.segmento(0, 5).valorEnBinario().equals("101011")) {
         this.argLec1 = "";
         this.argLec2 = "";
      } else if (this.idprincipal.equals("NOT")) {
         this.argLec1 = "R" + this.palabra.segmento(6, 10).valorEnDecimal();
         this.argLec2 = "";
      } else if (!this.idprincipal.equals("MOVE") && !this.idprincipal.equals("PUSH")) {
         if (this.devolverFormato().equals("A")) {
            this.argLec1 = "R" + this.palabra.segmento(6, 10).valorEnDecimal();
            this.argLec2 = "R" + this.palabra.segmento(11, 15).valorEnDecimal();
         } else if (this.palabra.segmento(0, 5).valorEnBinario().equals("101001") || this.palabra.segmento(0, 5).valorEnBinario().equals("101010")) {
            this.argLec1 = "R" + this.palabra.segmento(11, 15).valorEnDecimal();
            this.argLec2 = "";
         } else if (this.idprincipal.equals("STORE")) {
            this.argLec1 = "R" + this.palabra.segmento(6, 10).valorEnDecimal();
            this.argLec2 = "R" + this.palabra.segmento(11, 15).valorEnDecimal();
         } else if (this.devolverFormato().equals("B")) {
            this.argLec1 = "R" + this.palabra.segmento(6, 10).valorEnDecimal();
            this.argLec2 = "";
         } else {
            this.argLec1 = "";
            this.argLec2 = "";
         }
      } else {
         this.argLec1 = "R" + this.palabra.segmento(11, 15).valorEnDecimal();
         this.argLec2 = "";
      }

      if (!this.idprincipal.equals("PUSH")
         && !this.idprincipal.equals("POP")
         && !this.idprincipal.equals("JSUBR")
         && !this.idprincipal.equals("JSUB")
         && !this.idprincipal.equals("JSAC")
         && !this.idprincipal.equals("JSOV")
         && !this.idprincipal.equals("JSZ")
         && !this.idprincipal.equals("JSNEG")
         && !this.idprincipal.equals("RET")) {
         this.tocaPila = false;
      } else {
         this.tocaPila = true;
      }

      if (!this.idprincipal.equals("STOREST")
         && !this.idprincipal.equals("JAC")
         && !this.idprincipal.equals("JOV")
         && !this.idprincipal.equals("JZ")
         && !this.idprincipal.equals("JNEG")
         && !this.idprincipal.equals("JSAC")
         && !this.idprincipal.equals("JSOV")
         && !this.idprincipal.equals("JSZ")
         && !this.idprincipal.equals("JSNEG")) {
         this.leeRegEstado = false;
      } else {
         this.leeRegEstado = true;
      }

      if (!this.devolverFormato().equals("C")
         && !this.idprincipal.equals("JUMPR")
         && !this.idprincipal.equals("JSUBR")
         && !this.idprincipal.equals("NOP")
         && !this.idprincipal.equals("STOREST")) {
         this.escribeRegEstado = true;
      } else {
         this.escribeRegEstado = false;
      }
   }

   public static Instruccion obtenerNOP() {
      return new Instruccion(Registro.regDec(32, 0));
   }
}
