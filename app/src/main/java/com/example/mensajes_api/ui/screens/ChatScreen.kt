package com.example.mensajes_api.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mensajes_api.components.AppTopBar
import com.example.mensajes_api.data.MessageDto

@Composable
fun ChatScreen(
    currentUserId: Int,
    currentUserName: String,
    messages: List<MessageDto>,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onRefresh: () -> Unit,
    onSendMessage: (String, () -> Unit) -> Unit
) {
    //el borrador o lo que andan escribiendo en español de españa #castellano
    var draftText by remember { mutableStateOf("") }
    //donde se ven los chavales
    val listState = rememberLazyListState()


    //ese mejor no es para que cuando hay mensaje te redirecciones ahi
//    LaunchedEffect(messages.size) {
//        if (messages.isNotEmpty()) {
//            listState.animateScrollToItem(messages.lastIndex)
//        }
//    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Chat ($currentUserName)",
                onRefreshClick = onRefresh,
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                HorizontalDivider()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = draftText,
                        onValueChange = { draftText = it },
                        placeholder = { Text("Escribe un deste  porfa") },
                        modifier = Modifier.weight(1f),
                        maxLines = 3
                    )

                    //se habilita el deste si es que el mensaje no ta wait osea blanco para los que no le muevan
                    IconButton(
                        onClick = {
                            onSendMessage(draftText) {
                                draftText = ""
                            }
                        },
                        enabled = draftText.isNotBlank()
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Enviar mensaje"
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        )
        //si el mensaje es el mismo deresha si no marxista
        {
            items(messages, key = { it.id }) { msg ->
                val isOwn = msg.userId == currentUserId
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (isOwn) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    MessageCard(
                        message = msg,
                        isOwnMessage = isOwn
                    )
                }
            }
        }
    }
}