package com.nallely.cafeapp.back

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.nallely.cafeapp.back.FakeAuthRepository

// Clase para representar el estado del login
data class LoginState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

class LoginViewModel(
    private val repository: FakeAuthRepository = FakeAuthRepository()
) : ViewModel() {

    // Estado observable por la UI
    val state = mutableStateOf(LoginState())

    // Función para actualizar el email
    fun onEmailChange(newEmail: String) {
        state.value = state.value.copy(email = newEmail)
    }

    // Función para actualizar la contraseña
    fun onPasswordChange(newPassword: String) {
        state.value = state.value.copy(password = newPassword)
    }

    // Función para simular login
    fun login() {
        // Evitamos que se haga login si ya está cargando
        if (state.value.isLoading) return

        // Actualizamos estado a loading
        state.value = state.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            // Llamamos al repositorio simulado
            val result = repository.login(state.value.email, state.value.password)

            // Simulamos un pequeño delay para efecto visual
            delay(1000)

            // Actualizamos el estado según resultado
            state.value = if (result) {
                state.value.copy(isLoading = false, success = true)
            } else {
                state.value.copy(isLoading = false, error = "Email o contraseña incorrectos")
            }
        }
    }

}