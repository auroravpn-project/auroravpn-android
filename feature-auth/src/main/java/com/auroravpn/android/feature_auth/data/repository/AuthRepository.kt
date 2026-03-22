package com.auroravpn.android.feature_auth.data.repository

import android.util.Log
import com.auroravpn.android.core.data.repository.TokenRepository
import com.auroravpn.android.feature_auth.data.remote.AuthService
import com.auroravpn.android.feature_auth.data.remote.LoginRequest
import com.auroravpn.android.feature_auth.data.remote.RegisterRequest
import javax.inject.Inject

class AuthRepository @Inject constructor (
    private val authService: AuthService,
    private val tokenRepository: TokenRepository
) {
    val USERNAME_REGEX = Regex("^[A-Za-z0-9_]{4,20}$")
    val PASSWORD_REGEX = Regex("^[A-Za-z\\d!@#$%^&*_\\-+=?.]{8,32}$")
    suspend fun login(loginRequest: LoginRequest) {
        val token = authService.login(loginRequest).body()!!.data.token
//        return try {
//            val response = authService.login(loginRequest)
//
//            when {
//                response.isSuccessful -> Result.Success(response.body()!!.data)
//                response.code() === 401 -> Result.Error("请重新登录")
//                else -> Result.Error("未知错误: ${response.code()}")
//            }
//        } catch (e: IOException) {
//            Result.Error("网络异常")
//        }
        tokenRepository.setToken(token)
//        Log.d("setter", token)
        Log.d("tag", tokenRepository.getToken().toString())
    }

    suspend fun register(registerRequest: RegisterRequest) {
        authService.register(registerRequest)
        login(LoginRequest(
            username = registerRequest.username,
            password = registerRequest.password,
            email = null
        ))
    }
}