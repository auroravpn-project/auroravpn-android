package com.auroravpn.android.feature_vpn.data.remote

import com.auroravpn.android.core.network.utils.ApiResponse
import com.auroravpn.android.feature_vpn.data.model.DailyDataUsage
import com.auroravpn.android.feature_vpn.data.model.DataUsage
import com.auroravpn.android.feature_vpn.data.model.MonthlyDataUsage
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DataService {
    @GET("/data/dataleft")
    suspend fun getDataUsage(): Response<ApiResponse<DataUsage>>

    @GET("/data/{date}")
    suspend fun getDailyData(
        @Path("date") date: String
    ): Response<ApiResponse<List<DailyDataUsage>>>

    @GET("/data/{date}")
    suspend fun getMonthlyData(
        @Path("date") date: String
    ): Response<ApiResponse<List<MonthlyDataUsage>>>
}