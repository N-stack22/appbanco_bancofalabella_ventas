package com.example.bancofalabellaventas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    object Success : AuthUiState()
    data class Error(val mensaje: String) : AuthUiState()
}

class AuthViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val codigoCorrecto = "OF001"
    private val passwordCorrecto = "1234"

    fun login(codigo: String, password: String) {
        if (codigo.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState.Error("Completa código de empleado y contraseña")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            delay(600)

            if (codigo.trim().uppercase() == codigoCorrecto && password == passwordCorrecto) {
                _uiState.value = AuthUiState.Success
            } else {
                _uiState.value = AuthUiState.Error("Credenciales incorrectas. Usa OF001 / 1234")
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}