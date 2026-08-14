package com.alejo.upbtec.semana1

data class Usuario(
    val nombre: String,
    val edad: Int,
    val email: String,
)

private fun mostrarUsuario(usuario: Usuario? = null) {
    usuario?.let {
        val safeEmail = it.email ?: "Email no registra"
        println("Nombre: ${it.nombre}")
        println("Edad: ${it.edad} años")
        println("Email: $safeEmail")
    }

}

private fun validarEdad(edad: Int): Boolean {
    if (edad < 18) {
        throw Exception("El usuario debe ser mayor de edad")
    }
    return true
}

fun main() {
    val alejandro = Usuario(nombre = "Alejandro", edad = 19, email = "alejandrocovellib@gmailcom")
    val manuel = Usuario(nombre = "Manuel", edad = 18, email = "manuel.suarez@gmailcom")
    val usuarios = listOf(alejandro, manuel)

    println("Ingrese el email a buscar")
    val email = readln()

    val usuario = usuarios.filter { it.email == email }.firstOrNull()

    usuario?.let {
        println("El usuario: ${it.nombre} fue encontrado")
    } ?: println("El usuario con correo: $email NO fue encontrado")


    usuarios.forEach {
        try {
            validarEdad(it.edad)
        } catch (ex: Exception) {
            println("Error: ${ex.message}")}
    }
}