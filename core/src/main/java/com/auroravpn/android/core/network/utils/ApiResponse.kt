package com.auroravpn.android.core.network.utils

data class ApiResponse<T>(
    val status: Int,
    val message: String,
    val data: T
)