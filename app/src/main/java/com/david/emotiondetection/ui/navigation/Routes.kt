package com.david.emotiondetection.ui.navigation

import kotlinx.serialization.Serializable


interface NavRoute

sealed class Routes {

    @Serializable
    object Camera : NavRoute

    @Serializable
    object Chat : NavRoute
}

