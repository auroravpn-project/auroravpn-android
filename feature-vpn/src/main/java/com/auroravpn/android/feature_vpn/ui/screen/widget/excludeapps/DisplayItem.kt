package com.auroravpn.android.feature_vpn.ui.screen.widget.excludeapps

import com.auroravpn.android.feature_vpn.data.model.AppInfo

sealed class DisplayItem {
    data class Normal(val appInfo: AppInfo) : DisplayItem()
    object More : DisplayItem()
    object Add : DisplayItem()
}