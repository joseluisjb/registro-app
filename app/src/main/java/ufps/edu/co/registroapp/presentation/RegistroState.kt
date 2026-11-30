package ufps.edu.co.registroapp.presentation

data class RegistroState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val registroExitoso: Boolean = false
)
