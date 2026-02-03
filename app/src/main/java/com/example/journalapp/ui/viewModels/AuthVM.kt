package com.example.journalapp.ui.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.journalapp.backend.AuthResult
import com.example.journalapp.backend.data.repository.AuthMan
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AuthVM @Inject constructor(
    private val authMan: AuthMan
): ViewModel() {
    private val _loginState = MutableStateFlow<AuthResult?>(null)
    val loginState = _loginState.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = authMan.login(username, password)
        }


    }
    fun signUp(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = authMan.signUp(username, password)
        }
    }
    fun consumeState() {
        _loginState.value = null
    }
}