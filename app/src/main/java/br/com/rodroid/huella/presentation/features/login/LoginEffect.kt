package br.com.rodroid.huella.presentation.features.login

import br.com.rodroid.huella.core.BaseEffect

sealed interface LoginEffect: BaseEffect {
    data object Home: LoginEffect
    data object SignUp: LoginEffect
}