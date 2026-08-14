package com.alejo.upbtec.semana1

enum class EstadoVehiculo {
    APAGADO,
    ENCENDIDO,
    EN_MOVIMIENTO,
}

interface Conducible {
    fun conducir()
}

class Vehiculo(
    val marca: String,
    val velocidadMaxima: Int,
    private var estado: EstadoVehiculo = EstadoVehiculo.APAGADO,
    private var velocidadActual: Int = 0,

    ) : Conducible {

    fun encender() {
        println("el vehiculo de marca $marca está encendido!")
        estado = EstadoVehiculo.ENCENDIDO
    }

    fun apagar() {
        if (estado == EstadoVehiculo.EN_MOVIMIENTO) {
            println("El vehiculo de marca $marca no se puede apagar porque está en movimiento!")
        } else {
            println("el vehiculo de marca $marca está apagado!")
            estado = EstadoVehiculo.APAGADO
        }
    }

    fun cambiarVelocidad(nuevaVelocidad: Int) {
        if (estado != EstadoVehiculo.EN_MOVIMIENTO) {
            println("El vehiculo de marca $marca no puede cambiar de velocidad porque no está en movimiento!")
            return
        }
        if (nuevaVelocidad > velocidadMaxima) {
            println("El vehiculo de marca $marca no puede alcanzar $nuevaVelocidad km/h porque su velocidad máxima es $velocidadMaxima km/h")
            return
        }
        velocidadActual = nuevaVelocidad
        println("El vehiculo de marca $marca ahora va a $velocidadActual km/h")
    }

    fun mostrarInfo() {
        println("El vehiculo de marca $marca tiene una velocidad maxima $velocidadMaxima km/h, velocidad actual $velocidadActual km/h y esta en estado $estado")
    }

    override fun conducir() {
        if (estado == EstadoVehiculo.ENCENDIDO) {
            println("El vehiculo de marca $marca está en movimiento!")
            estado = EstadoVehiculo.EN_MOVIMIENTO
        } else {
            println("El vehiculo de marca $marca no se puede conducir porque su estado es $estado")
        }
    }
}

fun main() {
    val bmw = Vehiculo(marca = "BMW", velocidadMaxima = 280)
    val chevrolet = Vehiculo(marca = "Chevrolet", velocidadMaxima = 180)
    val mazda = Vehiculo(marca = "Mazda", velocidadMaxima = 220)
    val vehiculos = listOf(bmw, chevrolet, mazda)

    mostrarInfovehiculos(vehiculos)

    // encendemos vehiculos
    bmw.encender()
    chevrolet.encender()

    mostrarInfovehiculos(vehiculos)

    // conducción
    bmw.conducir()
    chevrolet.conducir()
    mazda.conducir()

    mostrarInfovehiculos(vehiculos)

    // intento de apagar en movimiento y debe fallar
    bmw.apagar()

    // cambio de velocidad
    bmw.cambiarVelocidad(nuevaVelocidad = 160)
    chevrolet.cambiarVelocidad(nuevaVelocidad = 300) // supera la velocidad máxima, debe fallar
    mazda.cambiarVelocidad(nuevaVelocidad = 110)     // mazda no está en movimiento, debe fallar

    mostrarInfovehiculos(vehiculos)

}

private fun mostrarInfovehiculos(vehiculos: List<Vehiculo>) {
    println("-------------------------------")
    vehiculos.forEach { vehiculo ->
        vehiculo.mostrarInfo()
    }
    println("------------------------------- \n")
}