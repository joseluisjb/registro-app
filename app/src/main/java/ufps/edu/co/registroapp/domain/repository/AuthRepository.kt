package ufps.edu.co.registroapp.domain.repository

import ufps.edu.co.registroapp.domain.model.Usuario

interface AuthRepository {
    suspend fun registrar(nombre: String, email: String, password: String): Usuario
}
