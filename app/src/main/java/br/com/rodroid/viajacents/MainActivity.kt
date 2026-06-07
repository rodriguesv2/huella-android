package br.com.rodroid.viajacents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.rodroid.viajacents.presentation.navigation.AppNavHost
import br.com.rodroid.viajacents.presentation.ui.theme.ViajaCentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ViajaCentsTheme {
                AppNavHost()
            }
        }
    }
}