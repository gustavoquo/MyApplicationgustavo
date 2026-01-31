package com.gustavo.myapplicationgustavo.presentation.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count

    // Aquí puedes agregar funciones para manejar el login
    fun login(username: String, password: String) {
        // Lógica de login
        _count.value += 1
    }
}