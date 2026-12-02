package com.example.mensajes_api.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mensajes_api.data.EnterRequest
import com.example.mensajes_api.data.MessageDto
import com.example.mensajes_api.data.SendMessageRequest
import com.example.mensajes_api.data.UserDto
import com.example.mensajes_api.network.RetrofitClient
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    // todos pueden leer, pero solo ChatViewModel puede modificar
    var currentUser by mutableStateOf<UserDto?>(null)
        private set

    val messages = mutableStateListOf<MessageDto>()

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun enterUser(name: String, onSuccess: () -> Unit) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) {
            errorMessage = "Escribe un nombre de usuario"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val user = RetrofitClient.api.enterUser(EnterRequest(name = cleanName))
                currentUser = user
                loadMessages()
                onSuccess()
            } catch (e: Exception) {
                errorMessage = "Error al entrar: ${e.message}"
            } finally {
                // finally siempre se ejecuta
                isLoading = false
            }
        }
    }

    //carga destos
    fun loadMessages() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val list = RetrofitClient.api.getMessages()
                messages.clear()
                messages.addAll(list)
            } catch (e: Exception) {
                errorMessage = "Error al cargar mensajes: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }

    //envia destos
    fun sendMessages(text: String, onSent: () -> Unit) {
        val user = currentUser ?: return
        val cleanText = text.trim()
        if (cleanText.isEmpty()) return

        viewModelScope.launch {
            errorMessage = null
            try {
                RetrofitClient.api.sendMessages(
                    SendMessageRequest(
                        userId = user.id,
                        body = cleanText
                    )
                )
                onSent()
                loadMessages()
            } catch (e: Exception) {
                errorMessage = "Error al enviar: ${e.message}"
            }
        }
    } // <-- Aquí cierra sendMessages
}