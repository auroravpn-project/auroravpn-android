package com.auroravpn.android.feature_vpn.data.model

data class PeerConfig(
    val peerEndpoint: String,
    val peerPublicKey: String,
    val interfaceAddress: String
)
