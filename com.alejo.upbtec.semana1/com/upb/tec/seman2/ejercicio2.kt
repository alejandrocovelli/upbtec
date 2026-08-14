package com.alejo.upbtec.semana1.com.upb.tec.seman2

data class Estudiante(
        val nombre: String,
        val edad: Int,
        val notas: List<Double>,
) {
    val promedio = "%.2f".format(calcularPromedio())
    fun calcularPromedio(): Double{
        return notas.average()
    }
}

fun List<Estudiante>.imprimirResultado(verbo: String){
    this.forEach {
        println("${it.nombre} $verbo con ${it.promedio}")
    }
}

private fun estudiantesAprobados(estudiantes: List<Estudiante>): List<Estudiante> {
    return estudiantes.filter {
        it.calcularPromedio() >= 3.0
    }
}

private fun analizarEstudiantes(
    estudiantes: List<Estudiante>,
    criterio: (Estudiante) -> Boolean
): List<Estudiante> {
    return estudiantes.filter {criterio(it)}
}
fun main(){
    val estudiantes = listOf(
        Estudiante("Juan", 40, listOf(5.0,3.3,3.4,5.0)),
        Estudiante("Carlos", 22, listOf(3.0,4.3,5.0,5.0)),
        Estudiante("Pierre", 30, listOf(4.0,2.3,3.4,5.0)),
        Estudiante("Laura", 31, listOf(4.8,4.0,4.5,5.0))
    )
    estudiantes.forEach { estudiante->
        println("El promedio de ${estudiante.nombre} es de ${estudiante.calcularPromedio()}")
    }
    println("------------------------------------")
    println("Estudiantes aprobados:")
    estudiantesAprobados (estudiantes).imprimirResultado("aprobo")
    println("------------------------------------")

    println("Estudiantes reprobados:")
    analizarEstudiantes (estudiantes){estudiante ->
        estudiante.calcularPromedio() < 3.0
    }.imprimirResultado("reprobó")
    println("------------------------------------")

    println("Estudiantes destacados:")
    analizarEstudiantes (estudiantes){estudiante ->
        estudiante.calcularPromedio() > 4.5
    }.imprimirResultado("destacó")
}