package com.auroravpn.android

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AuroraVPNApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}