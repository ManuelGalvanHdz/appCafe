package com.nallely.cafeapp.back

class FakeAuthRepository {

    // Lista de usuarios simulados
    private val users = listOf(
        User("usuario@escuela.edu", "123456"),
        User("prueba@correo.com", "password")
    )

    // Función que simula login
    fun login(email: String, password: String): Boolean {
        // Verifica si existe un usuario con ese email y contraseña
        return users.any { it.email == email && it.password == password }
    }
}

data class User(val email: String, val password: String)