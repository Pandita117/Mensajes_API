package com.example.mensajes_api.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mensajes_api.data.MessageDto


//donde esta la cartida de los mensajes del waza waza
@Composable
fun MessageCard(
    message: MessageDto,
    //variable para er si es tu propio mensaje
    isOwnMessage: Boolean,
    modifier: Modifier = Modifier
)

{
    val containerColor = if (isOwnMessage) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    val contentColor = if (isOwnMessage) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Card(
        modifier = modifier.widthIn(max = 290.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor
        )


    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (!isOwnMessage) {
                Text(
                    text = message.senderName ?: "Usuario #${message.userId}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
            Text(
                text = message.body,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}