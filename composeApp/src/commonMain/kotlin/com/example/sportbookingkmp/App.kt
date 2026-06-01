package com.example.sportbookingkmp

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.navigator.Navigator
import com.example.sportbookingkmp.common.theme.BackgroundColor
import com.example.sportbookingkmp.common.theme.DarkColorScheme
import com.example.sportbookingkmp.common.theme.LightColorScheme
import com.example.sportbookingkmp.common.theme.PrimaryColor
import com.example.sportbookingkmp.common.theme.SecondaryColor
import com.example.sportbookingkmp.presentation.auth.AuthScreen

@Composable
fun App() {
    val colorScheme = if (isSystemInDarkTheme()) {
        DarkColorScheme
    } else {
        LightColorScheme
    }
    
    MaterialTheme(colorScheme = colorScheme) {
        Navigator(AuthScreen())
    }
}
