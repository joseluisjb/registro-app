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
            val errorBody = response.errorBody()?.string()
            val mensaje = when (response.code()) {
                400 -> try {
                    val json = org.json.JSONObject(errorBody)
                    json.keys().asSequence().map { json.getString(it) }.joinToString("\n")
                } catch (e: Exception) {
                    "Datos inválidos. Verifica los campos."
                }
                409 -> try {
                    org.json.JSONObject(errorBody).getString("mensaje")
                } catch (e: Exception) {
                    "El correo ya está registrado."
                }
                500 -> "Error interno del servidor. Intenta más tarde."
                else -> "Error inesperado. Intenta más tarde."
            }
            throw Exception(mensaje)
        }
    }
}
