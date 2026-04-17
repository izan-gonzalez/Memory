package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(Route.Menu::class, Route.Menu.serializer())
            subclass(Route.PlantsLevel::class, Route.PlantsLevel.serializer())
            subclass(Route.ZombieLevel::class, Route.ZombieLevel.serializer())
            subclass(Route.FusionLevel::class, Route.FusionLevel.serializer())
        }
    }
}
