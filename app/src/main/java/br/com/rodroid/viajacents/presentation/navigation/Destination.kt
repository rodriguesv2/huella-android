package br.com.rodroid.viajacents.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination: NavKey {
    @Serializable
    data object Login: Destination
}