package com.example.iclaw.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object Launcher : Route

    @Serializable
    data object AssetManager : Route

    @Serializable
    data object Settings : Route

    @Serializable
    data object Game : Route
}
