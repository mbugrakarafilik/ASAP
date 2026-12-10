package com.asap.app.features.auth

data class LoginUiState(
    val username: String = "mbk",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val rememberMe: Boolean = false,
    val selectedLanguage: String = "TR",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false
)
