package com.auroravpn.android.feature_vpn.data.repository

import com.auroravpn.android.feature_vpn.data.local.InstalledAppDataSource
import com.auroravpn.android.feature_vpn.data.local.SharedPrefsDataSource
import com.auroravpn.android.feature_vpn.data.model.AppInfo
import com.auroravpn.android.feature_vpn.data.model.PackageInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppInfoRepository @Inject constructor(
    private val installedAppsDataSource: InstalledAppDataSource,
    private val sharedPrefsDataSource: SharedPrefsDataSource
) {
    suspend fun getInstalledApps(): Set<AppInfo> =
        withContext(Dispatchers.IO) {
            installedAppsDataSource.getInstalledApps()
        }

    suspend fun getExcludePackageNames(): Set<String> = withContext(Dispatchers.IO) {
        val packageInfo = sharedPrefsDataSource.getLocalExcludePackages()
        packageInfo.map {
            it.packageName
        }.toSet()
    }

    suspend fun getLocalExcludeApps(): Set<AppInfo> =
        withContext(Dispatchers.IO) {
            val packageInfo = sharedPrefsDataSource.getLocalExcludePackages()
            packageInfo.map {
                AppInfo.get(
                    appName = it.appName,
                    packageName = it.packageName,
                    icon = installedAppsDataSource.getAppIcon(it.packageName)
                )
            }.toSet()
        }

    suspend fun setLocalExcludeApps(excludeApps: Set<AppInfo>) =
        withContext(Dispatchers.IO) {
            val excludePackages = excludeApps.map {
                PackageInfo(
                    packageName = it.packageName,
                    appName = it.appName
                )
            }.toSet()
            sharedPrefsDataSource.setLocalExcludePackages(excludePackages)
        }
}