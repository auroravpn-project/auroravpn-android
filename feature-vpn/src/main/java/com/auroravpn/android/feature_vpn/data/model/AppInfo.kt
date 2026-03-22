package com.auroravpn.android.feature_vpn.data.model

import android.content.Context
import android.graphics.drawable.Drawable
import java.lang.ref.WeakReference

data class AppInfo(
    val appName: String,
    val packageName: String,
    val icon: Drawable
) {
    override fun equals(other: Any?): Boolean =
        other is AppInfo &&
        other.packageName == packageName

    override fun hashCode() = packageName.hashCode()

    companion object {
        private val cache = mutableMapOf<String, WeakReference<AppInfo>>()

        fun get(
            packageName: String,
            appName: String,
            icon: Drawable
        ) : AppInfo {
            cache[packageName]?.get()?.let { return it }
            val appInfo = AppInfo(appName = appName, packageName = packageName, icon = icon)
            cache[packageName] = WeakReference(appInfo)
            return appInfo
        }
    }
}
