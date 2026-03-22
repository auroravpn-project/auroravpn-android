package com.auroravpn.android.feature_vpn.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Binder
import android.os.Build
import androidx.core.app.NotificationCompat
import com.auroravpn.android.core.data.repository.TokenRepository
import com.auroravpn.android.core.network.client.socket.MySocket
import com.auroravpn.android.feature_vpn.data.model.PeerConfig
import com.auroravpn.android.feature_vpn.data.model.DataUsage
import com.auroravpn.android.feature_vpn.data.repository.AppInfoRepository
import com.auroravpn.android.feature_vpn.data.repository.KeyPairRepository
import com.google.gson.Gson
import com.wireguard.android.backend.GoBackend
import com.wireguard.android.backend.Tunnel
import com.wireguard.config.Config
import com.wireguard.config.InetAddresses
import com.wireguard.config.InetEndpoint
import com.wireguard.config.InetNetwork
import com.wireguard.config.Interface
import com.wireguard.config.Peer
import com.wireguard.crypto.Key
import com.wireguard.crypto.KeyPair
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.qualifiers.ApplicationContext
import io.socket.client.IO
import io.socket.client.Socket
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@AndroidEntryPoint
class ConnectService() : Service() {
    @Singleton
    class BackendManager @Inject constructor(
        @ApplicationContext val applicationContext: Context
    ) {
        private var backend: GoBackend? = null
        private var tunnel: Tunnel? = null
        private var config: Config? = null

        private fun genTunnel(): Tunnel {
            return object : Tunnel {
                override fun getName() = "tunnel1"
                override fun onStateChange(newState: Tunnel.State) {
                }
            }
        }

        private fun genConfig(
            peerEndpoint: String,
            peerPublicKey: String,
            interfaceKeyPair: KeyPair,
            interfaceAddress: String,
            excludeApps: List<String>
        ): Config {
            return Config.Builder()
                .setInterface(
                    Interface.Builder()
                        .setKeyPair(interfaceKeyPair)
                        .addAddress(InetNetwork.parse(interfaceAddress))
                        .addDnsServer(InetAddresses.parse("8.8.8.8"))
                        .excludeApplications(excludeApps)
                        .build()
                ).addPeer(
                    Peer.Builder()
                        .setPublicKey(Key.fromBase64(peerPublicKey))
                        .setEndpoint(InetEndpoint.parse(peerEndpoint))
                        .addAllowedIp(InetNetwork.parse("0.0.0.0/0"))
                        .addAllowedIp(InetNetwork.parse("::/0"))
                        .setPersistentKeepalive(25)
                        .build()
                ).build()
        }

        fun connect(
            peerEndpoint: String,
            peerPublicKey: String,
            interfaceAddress: String,
            interfaceKeyPair: KeyPair,
            excludeApps: List<String>
        ) {
            if (backend == null) {
                backend = GoBackend(applicationContext)
            }
            tunnel = genTunnel()
            config = genConfig(
                peerEndpoint = peerEndpoint,
                peerPublicKey = peerPublicKey,
                interfaceAddress = interfaceAddress,
                interfaceKeyPair = interfaceKeyPair,
                excludeApps = excludeApps,
            )
            backend!!.setState(tunnel!!, Tunnel.State.UP, config)
        }

        fun disconnect() {
            backend!!.setState(tunnel!!, Tunnel.State.DOWN, config)
            config = null
            tunnel = null
        }
    }

    @Singleton
    class SocketManager @Inject constructor() {
        private val gson = Gson()
        private var socket: MySocket? = null

        fun connect(
            token: String,
            publicKey: String,
            onSuccess: ((peerConfig: PeerConfig) -> Unit)? = null,
            onError: ((message: String) -> Unit)? = null
        ) {
            val opts = IO.Options().apply {
                auth = mapOf(
                    Pair("publicKey", publicKey),
                    Pair("token", token)
                )
            }
            socket = MySocket(opts)
            socket!!.connect()

            socket!!.on("peer-config") { args ->
                val peerConfigJson = args[0].toString()
                val peerConfig = gson.fromJson(peerConfigJson, PeerConfig::class.java)
                onSuccess?.invoke(peerConfig)
            }

            socket!!.on(Socket.EVENT_CONNECT_ERROR) { args ->
                onError?.invoke(args.firstOrNull()?.toString() ?: "未知错误")
            }
        }

        fun disconnect() {
            socket?.disconnect()
            socket = null
        }

        fun onDataUsage(fn: (dataUsage: DataUsage) -> Unit) {
            socket?.on("data-usage") { args ->
                val dataUsageJson = args[0].toString()
                val dataUsage = gson.fromJson(dataUsageJson, DataUsage::class.java)
                fn(dataUsage)
            }
        }

        fun onDataExhausted(fn: () -> Unit) {
            socket?.on("data-exhausted") {
                fn()
            }
        }

        fun emitDataUsage() {
            socket?.emit("data-usage")
        }
    }

    @Inject lateinit var keyPairRepository: KeyPairRepository
    @Inject lateinit var tokenRepository: TokenRepository
    @Inject lateinit var appInfoRepository: AppInfoRepository
    @Inject lateinit var socketManager: SocketManager
    @Inject lateinit var backendManager: BackendManager
    private val serviceScope = CoroutineScope(Dispatchers.IO)

    private val _connectState = MutableSharedFlow<ConnectState>()
    val connectState: SharedFlow<ConnectState> = _connectState

    private val _dataUsage = MutableSharedFlow<DataUsage>()
    val dataUsage: SharedFlow<DataUsage> = _dataUsage

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = "vpn_service_channel"
            val channelName = "VPN Service"
            val channel = NotificationChannel(
                channelId,
                channelName,
                NotificationManager.IMPORTANCE_LOW // 低重要性，不会打扰用户
            ).apply {
                description = "VPN service is running"
            }

            val manager = applicationContext.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun createNotification(): Notification {
        val channelId = "vpn_service_channel"
        return NotificationCompat.Builder(applicationContext, channelId)
            .setContentTitle("VPN is running")
            .setContentText("Your VPN tunnel is active")
            .setOngoing(true)
            .build()
    }


    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        val notification = createNotification()
        startForeground(1, notification)
    }
    inner class ConnectBinder : Binder() {
        fun getConnectState() = connectState
        fun getDataUsage() = dataUsage
    }

    private val mBinder = ConnectBinder()
    override fun onBind(intent: Intent?) = mBinder

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        serviceScope.launch {
            _connectState.emit(ConnectState.Connecting)
            val token = "Bearer ${tokenRepository.getToken()!!}"
            val excludeApps = appInfoRepository.getExcludePackageNames().toMutableList().apply {
                add("com.auroravpn.android")
                toList()
            }
            val keyPair = keyPairRepository.getKeyPair() ?: keyPairRepository.insertKeyPair()

            socketManager.connect(
                token = token,
                publicKey = keyPair.publicKey.toBase64().toString(),
                onSuccess = {
                    serviceScope.launch {
                        backendManager.connect(
                            peerEndpoint = it.peerEndpoint,
                            peerPublicKey = it.peerPublicKey,
                            interfaceAddress = it.interfaceAddress,
                            interfaceKeyPair = keyPair,
                            excludeApps = excludeApps
                        )
                        _connectState.emit(ConnectState.Connected)
                        socketManager.onDataUsage {
                            serviceScope.launch {
                                _dataUsage.emit(it)
                            }
                        }
                        socketManager.onDataExhausted {
                            serviceScope.launch {
                                _dataUsage.emit(DataUsage(dataLeft = 0L))
                                _connectState.emit(ConnectState.Error("流量耗尽"))
                            }
                        }
                        while (true) {
                            socketManager.emitDataUsage()
                            delay(60_000)
                        }
                    }
                },
                onError = {
                    serviceScope.launch {
                        _connectState.emit(ConnectState.Error(it))
                    }
                }
            )
        }
        return super.onStartCommand(intent, flags, startId)
    }


    override fun onDestroy() {
        serviceScope.launch {
            _connectState.emit(ConnectState.Disconnecting)
            backendManager.disconnect()
            socketManager.disconnect()
            _connectState.emit(ConnectState.Disconnected)
            cancel()
        }
        super.onDestroy()
    }
}