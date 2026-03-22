package com.auroravpn.android.feature_vpn.service

sealed class ConnectState {
    object Connecting : ConnectState()
    object Connected : ConnectState()
    data class Error(val message: String) : ConnectState()
    object Disconnecting : ConnectState()
    object Disconnected : ConnectState()
}