package com.auroravpn.android.core.network.utils

import retrofit2.Response
import java.io.IOException

suspend fun <T> safeApiCall(
    apiCall: suspend () -> Response<ApiResponse<T>>
): ApiResult<T> {
    return try {
        val response = apiCall()
        when {
            response.isSuccessful -> ApiResult.Success(response.body()!!.data)
            response.code() == 401 -> ApiResult.Error("请重新登录")
            else -> ApiResult.Error("未知错误")
        }
    } catch (e: IOException) {
        ApiResult.Error("网络异常")
    }
}

inline fun<T, R> ApiResult<T>.map(transform: (T) -> R): ApiResult<R> {
    return when (this) {
        is ApiResult.Success -> ApiResult.Success(transform(data))
        is ApiResult.Error -> this
    }
}