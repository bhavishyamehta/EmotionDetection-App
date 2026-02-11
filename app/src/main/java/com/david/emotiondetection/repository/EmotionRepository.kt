package com.david.emotiondetection.repository

import com.david.emotiondetection.network.AppModule
import com.david.emotiondetection.models.EmotionResponse
import com.david.emotiondetection.models.FaceEmotion
import com.david.emotiondetection.models.TextAnalysisRequest
import com.david.emotiondetection.network.EmotionApiService
import com.google.mlkit.vision.face.Face

/**
 * Repository layer for handling data operations
 * Follows MVVM architecture pattern
 */
class EmotionRepository(
    private val emotionApiService: EmotionApiService
) {

    //private val apiService = AppModule.apiService
    /**
     * Analyze face emotion using rule-based logic
     *
     * Logic:
     * - If smiling probability > 0.7 -> Happy
     * - If both eyes open < 0.3 -> Sad (closed eyes often indicate sadness)
     * - Otherwise -> Neutral
     *
     * ASSUMPTION: This is simplified logic for demo.
     * Real apps would use trained ML models.
     */
    fun analyzeFaceEmotion(face: Face): FaceEmotion {
        val smilingProbability = face.smilingProbability ?: 0f
        val leftEyeOpenProbability = face.leftEyeOpenProbability ?: 1f
        val rightEyeOpenProbability = face.rightEyeOpenProbability ?: 1f

        // Determine emotion based on facial features
        val (emotion, confidence) = when {
            smilingProbability > 0.7f -> {
                "Happy" to smilingProbability
            }

            leftEyeOpenProbability < 0.3f && rightEyeOpenProbability < 0.3f -> {
                "Sad" to (1f - ((leftEyeOpenProbability + rightEyeOpenProbability) / 2f))
            }

            else -> {
                "Neutral" to 0.6f
            }
        }

        return FaceEmotion(
            emotion = emotion,
            confidence = confidence
        )
    }

    /**
     * Analyze text emotion via backend API
     *
     * @param text The text message to analyze
     * @return EmotionResponse from backend
     * @throws Exception if network call fails
     */
    suspend fun analyzeTextEmotion(text: String): EmotionResponse {
        val request = TextAnalysisRequest(text)
        return emotionApiService.analyzeText(request)
    }
}