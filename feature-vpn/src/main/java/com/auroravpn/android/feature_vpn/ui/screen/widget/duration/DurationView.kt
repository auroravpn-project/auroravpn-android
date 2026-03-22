package com.auroravpn.android.feature_vpn.ui.screen.widget.duration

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
import com.auroravpn.android.feature_vpn.viewmodel.DurationViewModel
import java.util.Locale

fun formatDuration(milliseconds: Long): Pair<String, String> {
    val totalSeconds = milliseconds / 1000
    return when {
        totalSeconds >= 3600 -> Pair(
            String.format(
                Locale.US,
                "%.1f",
                milliseconds.toDouble() / (1000 * 60 * 60)
            ),
            "h"
        )
        totalSeconds >= 60 -> Pair((totalSeconds / 60).toString(), "m")
        totalSeconds == 0L -> Pair("0", "h")
        else -> Pair(totalSeconds.toString(), "s")
    }
}

@Composable
fun RowScope.DurationView(viewModel: DurationViewModel = hiltViewModel()) {
    val duration by viewModel.duration.collectAsState(0L)
    val durationPair = formatDuration(duration)
    MyCard(modifier = Modifier.weight(0.5f)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Duration",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium
            )
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = durationPair.first,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    text = durationPair.second,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.offset(y = 5.dp, x = 3.dp)
                )
            }
        }
    }
}
