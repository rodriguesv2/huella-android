package br.com.rodroid.huella.presentation.features.signup

import br.com.rodroid.huella.core.BaseEffect

sealed interface SignUpEffect: BaseEffect {
    data object Back: SignUpEffect
}