package com.auroravpn.android.core.di

import com.auroravpn.android.core.data.repository.TokenRepository
import com.auroravpn.android.core.network.client.retrofit.OkHttpProvider
import com.auroravpn.android.core.network.client.retrofit.RetrofitProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttp(authRepository: TokenRepository): OkHttpClient {
        return OkHttpProvider.createOkHttp(authRepository)
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return RetrofitProvider.createRetrofit(client)
    }
}