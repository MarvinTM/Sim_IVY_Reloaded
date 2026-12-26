#
# Programa multiplicador
# de uno en uno
# y sin operaci—n producto
# solo con sumas y restas
# unitarias
#
MOVEI #5,R1
MOVEI #3,R2
# Los dos nœmeros que vamos a multiplicar
# se almacenan en los registros R1 y R2
MOVE.w R1,R5
SUBI.w R5,#1,R5
JNEG #8
# Primer bucle. Este bucle resta sobre el R1
MOVE.w R2,R4
SUBI.w R4,#1,R4
JNEG #3
# Segundo bucle. Este bucle resta a una copia
# de R4, y suma al resultado R3
ADDI.w R3,#1,R3
SUBI.w R4,#1,R4
# Fin del segundo bucle.
JUMPR R0,#7
SUBI.w R5,#1,R5
# Fin del primer bucle.
JUMPR R0,#4
JUMP #-1
#Bucle infinito. Aqu’ el c‡lculo ha terminado.