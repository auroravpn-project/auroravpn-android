package com.auroravpn.android.feature_vpn.data.repository

import com.auroravpn.android.feature_vpn.data.local.SharedPrefsDataSource
import com.wireguard.crypto.KeyPair
import jakarta.inject.Singleton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

@Singleton
class KeyPairRepository @Inject constructor (
    private val dataSource: SharedPrefsDataSource
) {
    suspend fun getKeyPair(): KeyPair? =
        withContext(Dispatchers.IO) {
            dataSource.getKeyPair()
        }

    suspend fun insertKeyPair(): KeyPair =
        withContext(Dispatchers.IO) {
            val keyPair = KeyPair()
            dataSource.setKeyPair(keyPair)
            keyPair
        }
}