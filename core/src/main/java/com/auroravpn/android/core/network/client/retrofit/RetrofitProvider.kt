package com.auroravpn.android.core.network.client.retrofit

import com.auroravpn.android.core.network.config.NetworkConfig
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitProvider {
    fun createRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(NetworkConfig.BASE_URL)
            .client((client))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}