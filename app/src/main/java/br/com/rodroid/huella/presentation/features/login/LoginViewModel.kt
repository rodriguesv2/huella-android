package br.com.rodroid.huella.presentation.features.login

import br.com.rodroid.huella.core.BaseViewModel

class LoginViewModel: BaseViewModel<LoginUiState, LoginEffect>(LoginUiState()) {

     fun onEmailChange(email: String) {
         setUiState { copy(email = email) }
     }

     fun onPasswordChange(password: String) {
         setUiState { copy(password = password) }
     }

     fun onButtonClicked() {
         emitEffect(LoginEffect.Home)
     }

     fun onCreatedAccountClicked() {
         emitEffect(LoginEffect.SignUp)
     }
}