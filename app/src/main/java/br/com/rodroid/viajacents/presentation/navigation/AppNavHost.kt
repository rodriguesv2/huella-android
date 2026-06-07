package br.com.rodroid.viajacents.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(Destination.Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                Destination.Login -> NavEntry(key) {
                    Text("Login")
                }
                else -> NavEntry(key) {
                    Text("Unknown destination")
                }
            }
        }
    )
}