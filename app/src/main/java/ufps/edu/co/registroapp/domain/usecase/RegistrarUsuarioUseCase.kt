package ufps.edu.co.registroapp.domain.usecase

import ufps.edu.co.registroapp.domain.model.Usuario
import ufps.edu.co.registroapp.domain.repository.AuthRepository

class RegistrarUsuarioUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(nombre: String, email: String, password: String): Usuario {
        return repository.registrar(nombre, email, password)
    }
}
