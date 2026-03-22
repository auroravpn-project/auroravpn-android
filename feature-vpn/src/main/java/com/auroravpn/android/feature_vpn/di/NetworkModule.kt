package com.auroravpn.android.feature_vpn.di

import com.auroravpn.android.feature_vpn.data.remote.DataService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    @Provides
    fun provideDataUsageService(retrofit: Retrofit): DataService {
        return retrofit.create(DataService::class.java)
    }
}