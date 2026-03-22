package com.auroravpn.android.feature_vpn.viewmodel

sealed class UIState {
    object Loading: UIState()
    object Loaded: UIState()
    data class Info(val info: String): UIState()
}