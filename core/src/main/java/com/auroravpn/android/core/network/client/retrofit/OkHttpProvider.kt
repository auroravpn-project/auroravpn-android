package com.auroravpn.android.core.network.client.retrofit

import com.auroravpn.android.core.data.repository.TokenRepository
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import javax.inject.Inject

object OkHttpProvider {
    fun createOkHttp(authRepository: TokenRepository): OkHttpClient {
        val authInterceptor = object : Interceptor {
            override fun intercept(chain: Interceptor.Chain): Response {
                val originalRequest = chain.request()
                val token = authRepository.getToken()
                val newRequest = originalRequest.newBuilder()
                    .addHeader("Authorization", "Bearer $token")
                    .addHeader("Platform", "Android")
                    .build()
                val response = chain.proceed(newRequest)
                if (response.code == 401) {
                    authRepository.clearToken()
                    return response
                } else {
                    return response
                }
            }
        }
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .build()
    }
}