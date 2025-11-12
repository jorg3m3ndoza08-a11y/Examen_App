package com.example.examen_app.ui.validation

fun isValidEmail(email: String): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

fun isValidPassword(password: String): Boolean {
    return password.length >= 8
}

fun doPasswordsMatch(password: String, confirmPassword: String): Boolean {
    return password == confirmPassword
}