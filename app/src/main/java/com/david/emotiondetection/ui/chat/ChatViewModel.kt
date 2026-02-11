package com.david.emotiondetection.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.david.emotiondetection.models.ChatMessage
import com.david.emotiondetection.network.EmotionApiService
import com.david.emotiondetection.repository.EmotionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Chat Screen
 * Manages chat messages and text emotion analysis
 */
@HiltViewModel
class ChatViewModel @Inject constructor(
    private val emotionApiService: EmotionApiService
) : ViewModel() {

    private val repository = EmotionRepository(emotionApiService)

    // StateFlow for chat messages list
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    // StateFlow for error messages
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    /**
     * Send a message and analyze its emotion
     *
     * Flow:
     * 1. Add message with loading state
     * 2. Call backend API
     * 3. Update message with emotion result
     * 4. Handle errors if API fails
     */
    fun sendMessage(text: String) {
        if (text.isBlank()) return

        // Add message with loading state
        val newMessage = ChatMessage(
            text = text,
            isLoading = true
        )
        _messages.value = _messages.value + newMessage

        // Analyze emotion via API
        viewModelScope.launch {
            try {
                val response = repository.analyzeTextEmotion(text)

                // Update message with emotion result
                val updatedMessages = _messages.value.map { msg ->
                    if (msg.text == text && msg.isLoading) {
                        msg.copy(
                            emotion = response.emotion,
                            score = response.score,
                            isLoading = false
                        )
                    } else {
                        msg
                    }
                }
                _messages.value = updatedMessages
                _error.value = null

            } catch (e: Exception) {
                // Handle API error
                val updatedMessages = _messages.value.map { msg ->
                    if (msg.text == text && msg.isLoading) {
                        msg.copy(
                            emotion = "Error",
                            score = 0.0,
                            isLoading = false
                        )
                    } else {
                        msg
                    }
                }
                _messages.value = updatedMessages
                _error.value = "Failed to analyze: ${e.message}"
            }
        }
    }

    /**
     * Clear all messages
     */
    fun clearMessages() {
        _messages.value = emptyList()
    }
}