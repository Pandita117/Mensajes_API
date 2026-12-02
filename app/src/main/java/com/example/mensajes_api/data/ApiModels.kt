package com.example.mensajes_api.data

import android.crypto.hpke.Sender
import com.google.gson.annotations.SerializedName


data class EnterRequest(
    val name: String
)

data class UserDto(
    val id: Int,
    val name: String,
    val email: String?= null
)

    //aqui serealizamos por que en laravel estan en snake_case y aqui las pasamos a
//camelCase para que macheen los neims con controladores de lara
data class MessageDto(
    val id: Int,
    @SerializedName("user_id") val userId: Int,
    @SerializedName("sender_name") val senderName: String? = null,
    val body: String,
    @SerializedName("created_at") val createdAt: String? = null
)

data class SendMessageRequest(
   @SerializedName("user_id") val userId: Int,
    val body: String
)




