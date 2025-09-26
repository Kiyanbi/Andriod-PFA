package com.foodventors.personalfinancemktapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.foodventors.personalfinancemktapp.data.service.AuthService
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for handling authentication operations
 */
class AuthViewModel : ViewModel() {
    private val authService = AuthService()
    
    // Authentication state
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState
    
    // Current user
    private val _currentUser = MutableStateFlow<FirebaseUser?>(null)
    val currentUser: StateFlow<FirebaseUser?> = _currentUser
    
    init {
        // Check if user is already logged in
        _currentUser.value = authService.getCurrentUser()
    }
    
    /**
     * Register a new user
     */
    fun register(email: String, password: String) {
        _authState.value = AuthState.Loading
        
        viewModelScope.launch {
            val result = authService.registerUser(email, password)
            result.fold(
                onSuccess = { user ->
                    _currentUser.value = user
                    _authState.value = AuthState.Success
                },
                onFailure = { exception ->
                    _authState.value = AuthState.Error(exception.message ?: "Registration failed")
                }
            )
        }
    }
    
    /**
     * Login an existing user
     */
    fun login(email: String, password: String) {
        _authState.value = AuthState.Loading
        
        viewModelScope.launch {
            val result = authService.loginUser(email, password)
            result.fold(
                onSuccess = { user ->
                    _currentUser.value = user
                    _authState.value = AuthState.Success
                },
                onFailure = { exception ->
                    _authState.value = AuthState.Error(exception.message ?: "Login failed")
                }
            )
        }
    }
    
    /**
     * Send password reset email
     */
    fun sendPasswordResetEmail(email: String) {
        _authState.value = AuthState.Loading
        
        viewModelScope.launch {
            val result = authService.sendPasswordResetEmail(email)
            result.fold(
                onSuccess = {
                    _authState.value = AuthState.PasswordResetEmailSent
                },
                onFailure = { exception ->
                    _authState.value = AuthState.Error(exception.message ?: "Failed to send password reset email")
                }
            )
        }
    }
    
    /**
     * Sign out the current user
     */
    fun signOut() {
        authService.signOut()
        _currentUser.value = null
        _authState.value = AuthState.Idle
    }
    
    /**
     * Reset the auth state to idle
     */
    fun resetAuthState() {
        _authState.value = AuthState.Idle
    }
}

/**
 * Authentication state sealed class
 */
sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    object PasswordResetEmailSent : AuthState()
    data class Error(val message: String) : AuthState()
}