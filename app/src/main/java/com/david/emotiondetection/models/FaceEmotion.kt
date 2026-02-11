package com.david.emotiondetection.models

import kotlinx.serialization.Serializable


/**
 * Data model for face emotion detection result
 */
@Serializable
data class FaceEmotion(
    val emotion: String,        // Happy, Sad, or Neutral
    val confidence: Float       // Confidence score 0.0 - 1.0
)

/**
 * Request model for text analysis API call
 */
@Serializable
data class TextAnalysisRequest(
    val text: String
)

/**
 * Response model from backend API
 */
@Serializable
data class EmotionResponse(
    val emotion: String,        // Positive, Neutral, or Negative
    val score: Double,          // Confidence score 0.0 - 1.0
    val text: String            // Original text
)

/**
 * UI model for displaying chat messages with emotion
 */
@Serializable
data class ChatMessage(
    val text: String,
    val emotion: String? = null,
    val score: Double? = null,
    val isLoading: Boolean = false
)