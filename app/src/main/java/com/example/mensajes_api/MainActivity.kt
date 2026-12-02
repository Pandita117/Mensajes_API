package com.example.mensajes_api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mensajes_api.ui.screens.ChatScreen
import com.example.mensajes_api.ui.screens.LoginScreen
import com.example.mensajes_api.ui.theme.Mensajes_apiTheme
import com.example.mensajes_api.viewmodel.ChatViewModel

class MainActivity : ComponentActivity() {

    private val chatViewModel: ChatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isDarkTheme by remember { mutableStateOf(false) }
            var isLoggedIn by remember { mutableStateOf(false) }

            Mensajes_apiTheme(darkTheme = isDarkTheme) {
                val user = chatViewModel.currentUser
                if (!isLoggedIn || user == null) {
                    LoginScreen(
                        isLoading = chatViewModel.isLoading,
                        errorMessage = chatViewModel.errorMessage,
                        isDarkTheme = isDarkTheme,
                        onToggleTheme = { isDarkTheme = !isDarkTheme },
                        onEnterClick = { name ->
                            chatViewModel.enterUser(name) {
                                isLoggedIn = true
                            }
                        }
                    )
                } else {
                    ChatScreen(
                        currentUserId = user.id,
                        currentUserName = user.name,
                        messages = chatViewModel.messages,
                        isDarkTheme = isDarkTheme,
                        //cambia color
                        onToggleTheme = { isDarkTheme = !isDarkTheme },
                        //actualiza chavos
                        onRefresh = { chatViewModel.loadMessages() },
                        onSendMessage = { text, onSent ->
                            chatViewModel.sendMessages(text, onSent)
                        }
                    )
                }
            }
        }
    }
}