package com.auroravpn.android.feature_home.ui

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavBar(navController: NavController) {
    val items = listOf(
        BottomNavItem.VPN,
        BottomNavItem.Analysis,
        BottomNavItem.Store,
        BottomNavItem.Profile
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    NavigationBar(
        containerColor = Color(0xFFFFFFFF),
//        modifier = Modifier.height(49.dp)
    ) {
        items.forEach { item -> NavigationBarItem(
            label = { Text(text = item.label, fontSize = 14.sp, fontWeight = FontWeight.Bold ) },
            icon = { Icon(painterResource(item.icon), contentDescription = item.label) },
            selected = currentRoute == item.label,
            colors = NavigationBarItemDefaults.colors(
                selectedTextColor = Color(0xFF1C1B1E),
                unselectedTextColor = Color(0xFF646464),
                selectedIconColor = Color(0xFF1C1B1E),
                unselectedIconColor = Color(0xFF646464),
                indicatorColor = Color(0xFFDDDDDD),
            ),
            onClick = {
                navController.navigate(item.label) {
                    launchSingleTop = true
                    restoreState = true
                    popUpTo(navController.graph.startDestinationId) {
                        saveState = true
                    }
                }
            }
        ) }
    }
}