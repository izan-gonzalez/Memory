package org.example.project.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import org.example.project.screens.FusionLevel
import org.example.project.screens.Menu
import org.example.project.screens.PlantsLevel
import org.example.project.screens.ZombieLevel

@Composable
fun NavigationWrapper(){
    val backStack = rememberNavBackStack(navConfig, Route.Menu)
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<Route.Menu> {
                Menu(
                    navigateTo2 = { backStack.add(Route.PlantsLevel) },
                    navigateTo3 = { backStack.add(Route.ZombieLevel(userId = "user_42")) },
                    navigateTo4 = { backStack.add(Route.FusionLevel) }
                )
            }
            entry<Route.PlantsLevel> {
                PlantsLevel(navigateBack = { backStack.removeLastOrNull() })
            }
            entry<Route.ZombieLevel> { key ->
                ZombieLevel(userId = key.userId, navigateBack = { backStack.removeLastOrNull() })
            }
            entry<Route.FusionLevel> {
                FusionLevel(navigateBack = { backStack.removeLastOrNull() })
            }
        }
    )
}
