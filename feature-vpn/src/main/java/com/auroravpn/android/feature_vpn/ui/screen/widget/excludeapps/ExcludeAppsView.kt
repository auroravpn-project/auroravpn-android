package com.auroravpn.android.feature_vpn.ui.screen.widget.excludeapps

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.feature_vpn.viewmodel.AppInfoViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import com.auroravpn.android.core.design.components.MyCard
import com.auroravpn.android.feature_vpn.R


@Composable
fun RowScope.ExcludeAppsView(viewModel: AppInfoViewModel = hiltViewModel()) {
    val excludeApps by viewModel.excludeApps.collectAsState(emptyList())
    val maxCount = 12
    val displayItems = if (excludeApps.size >= maxCount) {
        excludeApps.take(maxCount - 1)
            .map { DisplayItem.Normal(it) } + DisplayItem.More
    } else {
        excludeApps.map { DisplayItem.Normal(it) } + DisplayItem.Add
    }
    val isSelectDialogVisible by viewModel.isSelectDialogVisible.collectAsState(false)
    MyCard(modifier = Modifier.weight(0.5f)) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Exclude Apps",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(displayItems) {
                    when (it) {
                        is DisplayItem.Normal -> AppIconVector(content = { AppIcon(it.appInfo) })
                        is DisplayItem.Add -> AppIconVector(content = {
                            Icon(
                                painter = painterResource(R.drawable.add),
                                contentDescription = "Add",
                                modifier = Modifier.fillMaxSize(0.6f),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }, onClick = {
                            viewModel.toggleSelectDialogState()
                        })

                        is DisplayItem.More -> AppIconVector(content = {
                            Icon(
                                painter = painterResource(R.drawable.more),
                                contentDescription = "More",
                                modifier = Modifier.fillMaxSize(0.8f),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }, onClick = {
                            viewModel.toggleSelectDialogState()
                        })
                    }
                }
            }
        }
    }
//    Column(
//        modifier = Modifier.fillMaxWidth()
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            Text(
//                text = "Exclude Apps",
//                fontWeight = FontWeight.Medium,
//                fontSize = 16.sp
//            )
//            Icon(
//                imageVector = ImageVector.vectorResource(R.drawable.filter),
//                contentDescription = "筛选",
//                modifier = Modifier.clickable {
//                    viewModel.toggleSelectDialogState()
//                }
//            )
//        }
//        MyDivider()
//        LazyVerticalGrid(
//            columns = GridCells.Adaptive(minSize = 40.dp),
//            modifier = Modifier.fillMaxWidth().padding(10.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp),
//            horizontalArrangement = Arrangement.spacedBy(12.dp),
//        ) {
//            items(excludeApps.toList()) { appInfo ->
//                AppIcon(
//                    appInfo = appInfo,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .aspectRatio(1f)
//                )
//            }
//        }
//    }
    if (isSelectDialogVisible) {
        ExcludeAppsDialog()
    }
}