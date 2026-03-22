package com.auroravpn.android.feature_auth.viewmodel

import android.util.Patterns
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auroravpn.android.feature_auth.data.remote.RegisterRequest
import com.auroravpn.android.feature_auth.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _username = MutableStateFlow("")
    private val _password = MutableStateFlow("")
    private val _confirmPassword = MutableStateFlow("")

    val username: StateFlow<String> = _username
    val password: StateFlow<String> = _password
    val confirmPassword: StateFlow<String> = _confirmPassword

    private val _usernameError: MutableStateFlow<String?> = MutableStateFlow(null)
    private val _passwordError: MutableStateFlow<String?> = MutableStateFlow(null)
    private val _confirmPasswordError: MutableStateFlow<String?> = MutableStateFlow(null)

    val usernameError: StateFlow<String?> = _usernameError
    val passwordError: StateFlow<String?> = _passwordError
    val confirmPasswordError: StateFlow<String?> = _confirmPasswordError

    fun onUsernameChange(value: String) {
        _usernameError.value = (if (value.isEmpty()) {
            "用户名或邮箱不能为空"
        } else if (!authRepository.USERNAME_REGEX.matches(value)) {
            "用户名只能包含字母、数字、下划线，长度 4-20"
        } else {
            null
        })
        _username.value = value
    }

    fun onPasswordChange(value: String) {
        _passwordError.value = if (value.isEmpty()) {
            "密码不能为空"
        } else if (!authRepository.PASSWORD_REGEX.matches(value)) {
            "密码只能包含数字、字母、特殊字符（@#$%^&*_\\\\-+=?），长度为 8-32"
        } else {
            null
        }
        _password.value = value
    }

    fun onConfirmPasswordChange(value: String) {
        _confirmPasswordError.value = if (value.isEmpty()) {
            "请再次输入密码"
        } else if (_password.value != value) {
            "两次输入不一致"
        } else {
            null
        }
        _confirmPassword.value = value
    }

    fun register() {
        onUsernameChange(_username.value)
        onPasswordChange(_password.value)
        onConfirmPasswordChange(_confirmPassword.value)
        if (
            _usernameError.value != null ||
            _passwordError.value != null ||
            _confirmPasswordError.value != null) {
            return
        }
        val registerRequest = RegisterRequest(
            username = _username.value,
            password = _password.value
        )
        viewModelScope.launch {
            authRepository.register(registerRequest)
        }
    }
}