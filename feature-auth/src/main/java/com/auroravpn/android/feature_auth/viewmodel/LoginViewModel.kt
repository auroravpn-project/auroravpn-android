package com.auroravpn.android.feature_auth.viewmodel

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.State
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auroravpn.android.feature_auth.data.remote.LoginRequest
import com.auroravpn.android.feature_auth.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor (
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _identifier = MutableStateFlow("")
    private val _password = MutableStateFlow("")

    val identifier: StateFlow<String> = _identifier
    val password: StateFlow<String> = _password

    private val _identifierError = MutableStateFlow<String?>(null)
    private val _passwordError = MutableStateFlow<String?>(null)

    val identifierError: StateFlow<String?> = _identifierError
    val passwordError: StateFlow<String?> = _passwordError

    fun onIdentifierChange(value: String) {
        _identifierError.value = if (value.isEmpty()) {
            "用户名或邮箱不能为空"
        } else if (
            value.contains("@") &&
            !Patterns
                .EMAIL_ADDRESS
                .matcher(value)
                .matches()
        ) {
            "邮箱格式不正确"
        } else if (!authRepository.USERNAME_REGEX.matches(value)) {
            "用户名只能包含字母、数字、下划线，长度 4-20"
        } else {
            null
        }
        _identifier.value = value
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

    fun login() {
        onIdentifierChange(_identifier.value)
        onPasswordChange(_password.value)
        if (
            _identifierError.value != null ||
            _passwordError.value != null
        ) {
            return
        }
        val loginRequest = if (_identifier.value.contains("@")) {
            LoginRequest(
                username = null,
                email = _identifier.value,
                password = _password.value
            )
        } else {
            LoginRequest(
                username = _identifier.value,
                email = null,
                password = _password.value
            )
        }
        viewModelScope.launch {
            Log.d("tag", loginRequest.toString())
            authRepository.login(loginRequest)
        }
    }
}