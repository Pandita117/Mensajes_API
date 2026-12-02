package com.example.mensajes_api.network

import com.example.mensajes_api.data.EnterRequest
import com.example.mensajes_api.data.MessageDto
import com.example.mensajes_api.data.SendMessageRequest
import com.example.mensajes_api.data.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("v1/users/enter")
    suspend fun enterUser(@Body request: EnterRequest): UserDto

    @GET("v1/messages")
    suspend fun getMessages(): List<MessageDto>

    @POST("v1/messages")
    suspend fun sendMessages(@Body request: SendMessageRequest): MessageDto
}
