package com.auroravpn.android.core.network.client.socket

import com.auroravpn.android.core.network.config.NetworkConfig
import io.socket.client.IO
import io.socket.client.Socket
import io.socket.emitter.Emitter

class MySocket(
    private val opts: IO.Options
) {
    private val socket: Socket = IO.socket(NetworkConfig.BASE_URL, opts)

    fun connect() {
        socket.connect()
    }

    fun disconnect() {
        socket.disconnect()
    }

    fun on(event: String, fn: Emitter.Listener) {
        socket.on(event, fn)
    }

    fun emit(event: String, vararg args: Array<Any>) {
        socket.emit(event, args)
    }
}