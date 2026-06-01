package com.example.sportbookingkmp.features.home.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class HomeViewModel {
    var uiState by mutableStateOf(HomeUiState())
        private set

    // ViewModel logic will be implemented here
}
