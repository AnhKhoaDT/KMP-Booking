package com.example.sportbookingkmp.features.auth.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AuthViewModel {
    var uiState by mutableStateOf(AuthUiState())
        private set

    // ViewModel logic will be implemented here
}
