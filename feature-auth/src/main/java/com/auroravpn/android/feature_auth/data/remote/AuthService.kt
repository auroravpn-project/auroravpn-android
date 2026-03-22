package com.auroravpn.android.feature_auth.data.remote

import com.auroravpn.android.core.network.utils.ApiResponse
import com.auroravpn.android.feature_auth.data.model.TokenResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("/auth/login")
    suspend fun login(@Body loginRequest: LoginRequest) : Response<ApiResponse<TokenResponse>>

    @POST("/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest) : Response<ApiResponse<Nothing>>
}
