package ufps.edu.co.registroapp.data.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import ufps.edu.co.registroapp.data.dto.RegistroRequest
import ufps.edu.co.registroapp.data.dto.RegistroResponse

interface AuthApiService {
    @POST("api/auth/register")
    suspend fun registrarUsuario(@Body request: RegistroRequest): Response<RegistroResponse>
}
