package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route: NavKey {
    @Serializable
    data object Menu : Route()
    @Serializable
    data object PlantsLevel : Route()
    @Serializable
    data class ZombieLevel(val userId: String) : Route()
    @Serializable
    data object FusionLevel : Route()
}