package com.auroravpn.android.feature_vpn.data.repository

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Build
import android.os.IBinder
import com.auroravpn.android.feature_vpn.service.ConnectState
import com.auroravpn.android.feature_vpn.data.model.DataUsage
import com.auroravpn.android.feature_vpn.service.ConnectService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch


class ConnectRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val _connectState = MutableSharedFlow<ConnectState>()
    private val _dataUsage = MutableSharedFlow<DataUsage>()

    val connectState: SharedFlow<ConnectState> = _connectState
    val dataUsage: SharedFlow<DataUsage> = _dataUsage

    val repositoryScope = CoroutineScope(Dispatchers.IO)

    private lateinit var binder: ConnectService.ConnectBinder

    val connection = object : ServiceConnection {
        override fun onServiceConnected(
            name: ComponentName?,
            service: IBinder?
        ) {
            binder = service as ConnectService.ConnectBinder
            repositoryScope.launch {
                binder.getConnectState().collect {
                    _connectState.emit(it)
                }
                binder.getDataUsage().collect {
                    _dataUsage.emit(it)
                }
            }
        }
        override fun onServiceDisconnected(name: ComponentName?) {
        }
    }
    fun connect() {
        val intent = Intent(context, ConnectService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
        context.bindService(intent, connection, Context.BIND_AUTO_CREATE)
    }

    fun disconnect() {
        val intent = Intent(context, ConnectService::class.java)
        context.unbindService(connection)
        context.stopService(intent)
    }
}