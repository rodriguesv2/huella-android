package br.com.rodroid.huella.presentation.features.login

import br.com.rodroid.huella.core.BaseUiState

data class LoginUiState(
    val isLoading: Boolean = false,
    val email: String = "",
    val password: String = "",
): BaseUiState
