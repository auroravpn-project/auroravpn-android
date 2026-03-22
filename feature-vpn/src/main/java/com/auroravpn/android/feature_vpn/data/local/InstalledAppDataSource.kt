package com.auroravpn.android.feature_vpn.data.local

import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import com.auroravpn.android.feature_vpn.data.model.AppInfo
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InstalledAppDataSource @Inject constructor(
   @ApplicationContext private val context: Context
) {
    private val pm = context.packageManager
     fun getInstalledApps(): Set<AppInfo> {
        val intent = Intent(Intent.ACTION_MAIN, null)
        intent.addCategory(Intent.CATEGORY_LAUNCHER)
        val resolveInfos = pm.queryIntentActivities(intent, 0)
        return resolveInfos.map {
            AppInfo.get(
                appName = it.loadLabel(pm).toString(),
                packageName = it.activityInfo.packageName,
                icon = it.loadIcon(pm)
            )
        }.toSet()
    }

    fun getAppIcon(packageName: String): Drawable {
        return pm.getApplicationIcon(packageName)
    }
}
