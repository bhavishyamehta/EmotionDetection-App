package com.david.emotiondetection.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.david.emotiondetection.models.ChatMessage
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    navController: NavController,
    viewModel: ChatViewModel = hiltViewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val error by viewModel.error.collectAsState()

    var inputText by remember { mutableStateOf("") }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // 🔥 Auto scroll to top (which is bottom in reversed layout)
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            coroutineScope.launch {
                listState.scrollToItem(0) // 0 index = bottom in reversed layout
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Backend requirement note
        Text(
            text = "Note: Backend server must be running for emotion detection to work.",
            color = Color(0xFF1976D2),
            fontSize = 12.sp,
            modifier = Modifier.padding(vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            reverseLayout = true
        ) {
            items(messages.reversed()) { message ->
                MessageItem(message)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        // Error display
        error?.let {
            Text(
                text = it,
                color = Color.Red,
                fontSize = 14.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Input Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Enter message...") },
                singleLine = true
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (inputText.isNotBlank()) {
                        viewModel.sendMessage(inputText.trim())
                        inputText = ""


                        coroutineScope.launch {
                            listState.scrollToItem(0)
                        }
                    }
                },
                enabled = inputText.isNotBlank()
            ) {
                Text("Send")
            }
        }
    }
}

@Composable
fun MessageItem(message: ChatMessage) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        // Message Text
        Text(
            text = message.text,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Emotion Result
        if (message.isLoading) {
            Text(
                text = "Analyzing...",
                fontSize = 14.sp,
                color = Color.Gray
            )
        } else if (message.emotion != null && message.score != null) {
            Text(
                text = "Emotion: ${message.emotion} (${(message.score * 100).toInt()}%)",
                fontSize = 14.sp,
                color = when (message.emotion) {
                    "Positive" -> Color(0xFF4CAF50)
                    "Negative" -> Color(0xFFF44336)
                    else -> Color.Gray
                }
            )
        }
    }
}