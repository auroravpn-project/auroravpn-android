package com.auroravpn.android.feature_vpn.data.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.auroravpn.android.feature_vpn.data.remote.DataService
import javax.inject.Inject
import com.auroravpn.android.core.network.utils.ApiResult
import com.auroravpn.android.core.network.utils.map
import com.auroravpn.android.core.network.utils.safeApiCall
import okio.IOException
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class DataRepository @Inject constructor(
    private val dataService: DataService
) {
    suspend fun getDataLeft(): ApiResult<Long> {
        return safeApiCall { dataService.getDataUsage() }.map { it.dataLeft }
    }

    // TODO: subprojects安装desugaring
    suspend fun getDuration(): ApiResult<Long> {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-DD")
        val date = LocalDate.now().format(formatter)
        return safeApiCall { dataService.getDailyData(date) }
            .map { data -> data.sumOf { it.duration } }
    }
}