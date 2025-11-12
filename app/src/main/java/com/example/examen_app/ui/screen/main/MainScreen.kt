package com.example.examen_app.ui.screen.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.examen_app.ui.screen.pages.RegisterPage
import com.example.examen_app.ui.screen.pages.LoginPage

@Composable
fun MainScreen() {
    val isLoginMode = remember { mutableStateOf(true) }

    if (isLoginMode.value) {
        LoginPage(
            onSwitchToRegister = { isLoginMode.value = false }
        )
    } else {
        RegisterPage(
            onSwitchToLogin = { isLoginMode.value = true }
        )
    }
}
