package com.david.emotiondetection.ui.camera

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.david.emotiondetection.models.FaceEmotion
import com.david.emotiondetection.network.EmotionApiService
import com.david.emotiondetection.repository.EmotionRepository
import com.google.mlkit.vision.face.Face
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel for Camera Screen
 * Manages face emotion detection state
 */
@HiltViewModel
class CameraViewModel @Inject constructor(
    private val emotionApiService: EmotionApiService
) : ViewModel() {

    private val repository = EmotionRepository(emotionApiService)

    // LiveData for face emotion results
    private val _faceEmotion = MutableLiveData<FaceEmotion?>()
    val faceEmotion: LiveData<FaceEmotion?> = _faceEmotion

    /**
     * Process detected face and update emotion
     * Called from UI when ML Kit detects a face
     */
    fun onFaceDetected(face: Face) {
        val emotion = repository.analyzeFaceEmotion(face)
        _faceEmotion.value = emotion
    }

    /**
     * Clear emotion when no face detected
     */
    fun onNoFaceDetected() {
        _faceEmotion.value = null
    }
}