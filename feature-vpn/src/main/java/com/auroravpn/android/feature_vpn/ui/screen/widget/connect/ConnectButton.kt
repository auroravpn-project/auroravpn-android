package com.auroravpn.android.feature_vpn.ui.screen.widget.connect

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.feature_vpn.R
import com.auroravpn.android.feature_vpn.viewmodel.ConnectViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import com.auroravpn.android.feature_vpn.service.ConnectState

@Composable
fun ConnectButton(viewModel: ConnectViewModel = hiltViewModel()) {
    val connectState by viewModel.connectState.collectAsState(ConnectState.Disconnected)
    Box(
        modifier = Modifier
            .size(168.dp)
            .offset(y = 72.dp)
            .shadow(
                elevation = 8.dp,
                shape = CircleShape
            )
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surface)
            .clickable {
                when (connectState) {
                    ConnectState.Connected -> {
                        viewModel.disconnect()
                    }
                    ConnectState.Connecting, ConnectState.Disconnecting -> {
                        return@clickable
                    }
                    else -> {
                        viewModel.connect()
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.power),
            contentDescription = "connect",
            modifier = Modifier.size(80.dp)
        )
    }
}