package com.auroravpn.android.feature_vpn.ui.screen.widget.excludeapps

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.core.graphics.drawable.toBitmap
import com.auroravpn.android.feature_vpn.data.model.AppInfo

@Composable
fun AppIcon(appInfo: AppInfo) {
    Image(
        bitmap = appInfo.icon.toBitmap().asImageBitmap(),
        contentDescription = appInfo.appName,
        modifier = Modifier.fillMaxSize(0.8f),
        contentScale = ContentScale.Fit
    )
}