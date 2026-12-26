#
# C‡lculo del m‡ximo comœn divisor
# para nœmeros mayores de cero
#
MOVEI #10,R1
MOVEI #15,R2
# En R1 y R2 se colocan los dos nœmeros
# El resultado ir‡ en R4
SUB.hw R1,R2,R3
JZ #6
JNEG #2
# Si a es menor que b, entonces salto
SUB.hw R1,R2,R1
JUMP #1
# Si a es mayor que b, entonces hago a=a-b, y sigo
SUB.hw R2,R1,R2
# Si a es menor que b, entonces hago b=b-a, y sigo
SUB.hw R1,R2,R3
JUMP #-7
MOVE.hw R2,R4
JUMP #-1