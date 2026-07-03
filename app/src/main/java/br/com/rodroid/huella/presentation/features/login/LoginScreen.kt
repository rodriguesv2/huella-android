package br.com.rodroid.huella.presentation.features.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.rodroid.huella.presentation.components.atomic.templates.LoginTemplate

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onNavigateToSignUp: () -> Unit,
    onNavigateToHome: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                LoginEffect.SignUp -> onNavigateToSignUp()
                LoginEffect.Home -> onNavigateToHome()
            }
        }
    }

    LoginTemplate(
        email = uiState.email,
        password = uiState.password,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        isLoading = uiState.isLoading,
        onButtonClicked = viewModel::onButtonClicked,
        onCreateAccountClicked = viewModel::onCreatedAccountClicked
    )
}
