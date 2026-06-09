package br.com.rodroid.viajacents.presentation.di

import br.com.rodroid.viajacents.presentation.features.login.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::LoginViewModel)
}