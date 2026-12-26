#
#Programa para el c‡lculo de factoriales
#
MOVEI #5,R1
#Al registro R1 se mueve la cantidad de la cual
#se pretende calcular el factorial
MOVEI #1,R2
#En el registro R2 se colocar‡ el resultado final
MOVE.hw R1,R3
JZ #3
#Si R3 es cero, entonces hemos terminado
MULU.hw R2,R3,R2
SUBI.hw R3,#1,R3
JUMP #-4
#Vuelvo al JZ, para comprobar si R3 es cero
JUMP #-1
#Bucle infinito, aqu’ ya he terminado el c‡lculo
