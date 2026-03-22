package com.auroravpn.android.core.data.repository

import com.auroravpn.android.core.data.local.TokenDataSource
import javax.inject.Inject

class TokenRepository @Inject constructor(
    private val dataSource: TokenDataSource
) {
    fun clearToken() {
        dataSource.clearToken()
    }

    fun setToken(token: String) {
        dataSource.setToken(token)
    }

    fun getToken(): String? {
        return dataSource.getToken()
    }

    fun registerTokenListener(
        onTokenEmpty: () -> Unit,
        onTokenPresent: () -> Unit
    ) {
        dataSource.registerTokenListener(onTokenEmpty, onTokenPresent)
    }

    fun unregisterTokenListener() {
        dataSource.unregisterTokenListener()
    }
}