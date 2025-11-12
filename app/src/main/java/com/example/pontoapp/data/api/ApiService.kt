package com.example.pontoapp.data.api

import retrofit2.http.GET

data class ApiUser(
    val username: String,
    val password: String
)

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<ApiUser>
}
