package com.example.uoms.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.UserRole
import com.example.uoms.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    
    private val _userRole = MutableStateFlow<UserRole>(UserRole.TRAINEE)
    val userRole: StateFlow<UserRole> = _userRole.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.login(email, password)
            if (result.isSuccess) {
                checkRole(email)
                _authState.value = AuthState.Success("Login successful")
            } else {
                _authState.value = AuthState.Error(result.exceptionOrNull()?.message ?: "Login failed")
            }
        }
    }

    fun register(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.register(email, password)
            if (result.isSuccess) {
                checkRole(email)
                _authState.value = AuthState.Success("Registration successful")
            } else {
                _authState.value = AuthState.Error(result.exceptionOrNull()?.message ?: "Registration failed")
            }
        }
    }

    fun logout() {
        authRepository.logout()
        _authState.value = AuthState.Idle
        _userRole.value = UserRole.TRAINEE // Reset to default
    }
    
    private fun checkRole(email: String) {
        if (email.equals("lkvmimamganj@gmail.com", ignoreCase = true)) {
            _userRole.value = UserRole.ADMIN
        } else {
            // In a real app, we would check Firestore for the user's role.
            // For now, we default to TRAINEE, but we can add logic to check if email exists in Trainers collection
            _userRole.value = UserRole.TRAINEE
        }
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val message: String) : AuthState()
    data class Error(val message: String) : AuthState()
}
