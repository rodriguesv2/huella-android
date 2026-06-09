package br.com.rodroid.viajacents.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import br.com.rodroid.viajacents.presentation.features.login.LoginScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(Destination.Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                Destination.Login -> NavEntry(key) {
                    LoginScreen(koinViewModel())
                }
                else -> NavEntry(key) {
                    Text("Unknown destination")
                }
            }
        }
    )
}