package com.turkcell.lyraapp.ui.auth.register


data class RegisterUiState(
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isTermsAccepted: Boolean = false,
    val isLoading: Boolean = false,
    val passwordStrength: Int = 0,
    val isRegisterEnabled: Boolean = false,
) {
    companion object {
        const val PASSWORD_STRENGTH_MAX = 3
    }
}


sealed interface RegisterIntent {
    data class FirstNameChanged(val value: String) : RegisterIntent
    data class LastNameChanged(val value: String) : RegisterIntent
    data class PhoneNumberChanged(val value: String) : RegisterIntent
    data class PasswordChanged(val value: String) : RegisterIntent
    data class TermsAcceptedChanged(val value: Boolean) : RegisterIntent
    data object TogglePasswordVisibility : RegisterIntent
    data object Submit : RegisterIntent
    data object BackClicked : RegisterIntent
    data object LoginClicked : RegisterIntent
}

sealed interface RegisterEffect {
    data object NavigateToHome : RegisterEffect

    data object NavigateToLogin : RegisterEffect

    data object NavigateBack : RegisterEffect

    data class ShowError(val message: String) : RegisterEffect
}
