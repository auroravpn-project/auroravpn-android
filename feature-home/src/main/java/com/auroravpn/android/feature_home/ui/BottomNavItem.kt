package com.auroravpn.android.feature_home.ui

import com.auroravpn.android.feature_home.R

sealed  class BottomNavItem(val label: String, val icon: Int) {
    object VPN: BottomNavItem("VPN", R.drawable.shield)
    object Analysis: BottomNavItem("Analysis", R.drawable.analysis)
    object Store: BottomNavItem("Store", R.drawable.store)
    object Profile: BottomNavItem("Profile", R.drawable.profile)
}