package ufps.edu.co.registroapp.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ufps.edu.co.registroapp.data.network.RetrofitInstance
import ufps.edu.co.registroapp.data.repository.AuthRepositoryImpl
import ufps.edu.co.registroapp.domain.usecase.RegistrarUsuarioUseCase

class RegistroViewModel : ViewModel() {

    private val repository = AuthRepositoryImpl(RetrofitInstance.api)
    private val registrarUsuarioUseCase = RegistrarUsuarioUseCase(repository)

    var state by mutableStateOf(RegistroState())
        private set

    fun registrarUsuario(nombre: String, email: String, password: String) {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            try {
                registrarUsuarioUseCase(nombre, email, password)
                state = state.copy(isLoading = false, registroExitoso = true)
            } catch (e: java.io.IOException) {
                state = state.copy(
                    isLoading = false,
                    error = "Sin conexión. Verifica tu red e intenta de nuevo."
                )
            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    error = e.message ?: "Error inesperado. Intenta de nuevo."
                )
            }
        }
    }
}
