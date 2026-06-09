package br.com.rodroid.viajacents.presentation.features.login

import br.com.rodroid.viajacents.core.BaseUiState

data class LoginUiState(
    val isLoading: Boolean = false,
    val email: String = "",
    val password: String = "",
): BaseUiState
