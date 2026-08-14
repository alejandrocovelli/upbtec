package com.alejo.upbtec.semana1.com.upb.tec.seman2

fun main(){
    val resultadoSuma = operar(5, 10) { a,b ->
        a+b
    }
    val lambdaMultiplicacion = {a: Int,b: Int -> a*b}
    val resultadoMultiplicacion = operar(5, 10,
    lambdaMultiplicacion,)
    }

fun operar(
    a: Int,
    b: Int,
    operacion: (Int, Int) -> Int): Int {
    return operacion(a,b)
}

fun retornarOperacion(
    a: Int,
    b: Int,
    ): (Int, Int) -> Int{
        return {a: Int, b: Int -> a*b}
}
