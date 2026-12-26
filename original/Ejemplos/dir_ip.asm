#
# Este programa calcula la red
# dadas una direcci—n IP y una m‡scara de red
#
MOVEI #24,R1
# Posicion de la direccion IP. La m‡scara de red
# debe estar en la siguiente palabra
LOAD.w R1,#0,R2
LOAD.w R1,#4,R3
AND.w R2,R3,R4
STORE.w R4,R1,#8
JUMP #-1