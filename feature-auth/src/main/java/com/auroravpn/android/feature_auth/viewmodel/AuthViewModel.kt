package com.auroravpn.android.feature_auth.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {
    private val _isLoginScreen = MutableStateFlow(true)
    val isLoginScreen: StateFlow<Boolean> = _isLoginScreen

    fun toggleScreen() {
        _isLoginScreen.value = !isLoginScreen.value
    }
}