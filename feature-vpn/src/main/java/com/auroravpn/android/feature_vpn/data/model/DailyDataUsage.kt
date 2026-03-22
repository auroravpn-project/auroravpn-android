package com.auroravpn.android.feature_vpn.data.model

import com.google.gson.annotations.SerializedName

data class DailyDataUsage(
    val date: String,
    val uid: Number,
    @SerializedName("public_key") val publicKey: String,
    @SerializedName("data_used") val dataUsed: Long,
    val duration: Long,
    val platform: String?
)