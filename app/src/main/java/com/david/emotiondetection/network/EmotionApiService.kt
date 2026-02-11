package com.david.emotiondetection.network

import com.david.emotiondetection.models.EmotionResponse
import com.david.emotiondetection.models.TextAnalysisRequest
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * Retrofit API interface for backend communication
 */
interface EmotionApiService {

    /**
     * Analyze text emotion
     * POST /analyze-text
     */
    @POST("analyze-text")
    suspend fun analyzeText(@Body request: TextAnalysisRequest): EmotionResponse
}