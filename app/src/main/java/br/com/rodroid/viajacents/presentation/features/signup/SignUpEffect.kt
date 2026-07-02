package br.com.rodroid.viajacents.presentation.features.signup

import br.com.rodroid.viajacents.core.BaseEffect

sealed interface SignUpEffect: BaseEffect {
    data object Back: SignUpEffect
}