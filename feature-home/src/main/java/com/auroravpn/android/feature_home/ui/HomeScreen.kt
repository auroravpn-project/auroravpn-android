package com.auroravpn.android.feature_home.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.auroravpn.android.analysis.ui.screen.AnalysisScreen
import com.auroravpn.android.feature_vpn.ui.screen.VpnScreen

@Composable
fun HomeScreen() {
    val navController = rememberNavController()

    Scaffold (
        bottomBar = { BottomNavBar(navController) },
        modifier = Modifier.background(Color(0xFFF5F5F5))
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.VPN.label,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.VPN.label) {
                VpnScreen()
            }
            composable(BottomNavItem.Analysis.label) {
                AnalysisScreen()
            }
            composable(BottomNavItem.Store.label) {
                Text("123")
            }
            composable(BottomNavItem.Profile.label) {
                Text("456")
            }
        }
    }
}