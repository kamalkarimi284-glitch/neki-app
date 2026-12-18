package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppThemeMode
import com.example.data.LibraryPreferencesRepository
import com.example.ui.LibraryApp
import com.example.ui.LibraryViewModel
import com.example.ui.theme.FreeShiaLibraryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        val preferencesRepository = LibraryPreferencesRepository(applicationContext)

        setContent {
            val viewModel: LibraryViewModel = viewModel(
                factory = LibraryViewModel.Factory(preferencesRepository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val darkTheme = when (uiState.themeMode) {
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
            }

            FreeShiaLibraryTheme(darkTheme = darkTheme) {
                LibraryApp(viewModel = viewModel)
            }
        }
    }
}
