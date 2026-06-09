package br.com.rodroid.viajacents.presentation.features.login

import br.com.rodroid.viajacents.core.BaseEffect

sealed interface LoginEffect: BaseEffect {
    data object Home: LoginEffect
    data object SignUp: LoginEffect
}