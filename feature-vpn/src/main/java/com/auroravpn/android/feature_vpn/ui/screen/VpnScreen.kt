package com.auroravpn.android.feature_vpn.ui.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.feature_vpn.viewmodel.ConnectViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.auroravpn.android.core.design.components.MyCard
import com.auroravpn.android.feature_vpn.service.ConnectState
import com.auroravpn.android.feature_vpn.ui.screen.widget.connect.ConnectView
import com.auroravpn.android.feature_vpn.ui.screen.widget.dataleft.DataLeftView
import com.auroravpn.android.feature_vpn.ui.screen.widget.duration.DurationView
import com.auroravpn.android.feature_vpn.ui.screen.widget.excludeapps.ExcludeAppsView
import com.auroravpn.android.feature_vpn.ui.screen.widget.location.LocationView
import com.auroravpn.android.feature_vpn.viewmodel.UIState
import kotlinx.coroutines.launch


@Composable()
fun VpnScreen(viewModel: ConnectViewModel = hiltViewModel()) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        launch {
            viewModel.uiState.collect {
                if (it is UIState.Info) {
                    Toast.makeText(context, it.info, Toast.LENGTH_SHORT).show()
                }
            }
        }
        launch {
            viewModel.connectState.collect {
                when (it) {
                    ConnectState.Connected -> {
                        Toast.makeText(context, "连接成功", Toast.LENGTH_SHORT).show()
                    }
                    ConnectState.Disconnected -> {
                        Toast.makeText(context, "连接已关闭", Toast.LENGTH_SHORT).show()
                    }
                    is ConnectState.Error -> {
                        Toast.makeText(context, it.message, Toast.LENGTH_SHORT)
                    }
                    else -> {}
                }
            }
        }
    }
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(bottom = 32.dp)
    ) {
        ConnectView()
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DataLeftView()
                DurationView()
            }

            LocationView()

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ExcludeAppsView()
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .weight(0.5f)
                ) {
                    MyCard(modifier = Modifier.weight(0.5f)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Analysis",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.labelMedium
                            )
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {

                            }
                        }
                    }
                    MyCard(modifier = Modifier.weight(0.5f)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Protocol",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.labelMedium
                            )
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {

                            }
                        }
                    }
                }
            }
        }
    }
}