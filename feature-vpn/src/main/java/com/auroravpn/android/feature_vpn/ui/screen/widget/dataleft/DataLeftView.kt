package com.auroravpn.android.feature_vpn.ui.screen.widget.dataleft

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.core.design.components.MyCard
import com.auroravpn.android.feature_vpn.viewmodel.DataLeftViewModel
import java.text.DecimalFormat

fun formatByteSize(bytes: Long): Pair<String, String> {
    val mbValue = bytes / 1_000_000.0
    val gbValue = bytes / 1_000_000_000.0

    val df = DecimalFormat("#.##")

    return when {
        bytes < 0 -> Pair("0", "GB")
        gbValue >= 1.0 -> Pair(df.format(gbValue), "GB")
        else -> Pair(df.format(mbValue), "MB")
    }
}

@Composable
fun RowScope.DataLeftView(viewModel: DataLeftViewModel = hiltViewModel()) {
    val dataLeft by viewModel.dataLeft.collectAsState(0L)
    val dataLeftPair = formatByteSize(dataLeft)
    MyCard(modifier = Modifier.weight(0.5f)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "DataLeft",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium
            )
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = dataLeftPair.first,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    text = dataLeftPair.second,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.offset(y = 5.dp, x = 3.dp)
                )
            }
        }
    }
}