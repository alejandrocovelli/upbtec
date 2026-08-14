package com.alejo.upbtec.semana1.com.upb.tec.seman2

class Moto(
    val marca: String?,
    val placa: String?
)


fun Moto.obtenerInfo(){
    println("Moto de placa ${this.placa} y marca ${this.marca}")
}
fun String.saludar(edad: Int){
    println("Hola $this de $edad años, tu nombre contien ${this.length} caracteres")
}
fun String?.saludoSeguro(){
    this?.let {
        println("Hola $this, tu nombre contiene ${this.length} caracteres")
    }?: println("No te puedo saludar si no tienes nombre")
}

fun main(){
    val moto = Moto(null, null)
    moto.obtenerInfo()

    val nombre = "Juan"
    nombre.saludar(40)

    val nombre2: String? = null
    nombre2.saludoSeguro()
    nombre2?.saludar(40)
}