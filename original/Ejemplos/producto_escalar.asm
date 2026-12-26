#
# Producto escalar de dos vectores
#
# -Cada elemento de los vectores debe ser
# de tama–o .hw (16 bits)
# -Los vectores estar‡n colocados en la memoria
# principal
# -Las dos posiciones iniciales de cada palabra
# corresponder‡n al elemento del primer vector,
# y las dos finales, al elemento del segundo vector.
# -El resultado final se colocar‡ en la memoria,
# en la palabra siguiente a la œltima le’da.
#
MOVEI #64,R1
# Esta es la direcci—n de la palabra en la que
# est‡n colocados los primeros dos elementos.
MOVEI #4,R2
# Este valor indica cu‡ntos elementos tiene cada
# vector
MOVEI #0,R3
# El registro R3 almacenar‡ el valor resultado
MOVE.w R1,R5
# El registro R5 almacenar‡ la direcci—n antes
# de cada lectura
MOVE.hw R2,R4
JZ #7
LOAD.hw R1,#0,R6
LOAD.hw R1,#2,R7
# Cargamos los dos elementos
ADDI.w R1,#4,R1
# Recalculamos la direcci—n
MULS.hw R6,R7,R8
ADD.hw R3,R8,R3
SUBI.hw R4,#1,R4
JUMP #-8
STORE.hw R3,R1,#0
JUMP #-1
# Bucle infinito, aqu’ ya ha terminado el c‡lculo