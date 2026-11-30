package ufps.edu.co.registroapp.data.repository

import ufps.edu.co.registroapp.data.dto.RegistroRequest
import ufps.edu.co.registroapp.data.network.AuthApiService
import ufps.edu.co.registroapp.domain.model.Usuario
import ufps.edu.co.registroapp.domain.repository.AuthRepository

class AuthRepositoryImpl(private val api: AuthApiService) : AuthRepository {
    override suspend fun registrar(nombre: String, email: String, password: String): Usuario {
        val response = api.registrarUsuario(RegistroRequest(nombre, email, password))
        if (response.isSuccessful) {
            val body = response.body()!!
            return Usuario(body.id, body.nombre, body.email, body.mensaje)
        } else {
            throw Exception("Error HTTP: ${response.code()}")
        }
    }
}
