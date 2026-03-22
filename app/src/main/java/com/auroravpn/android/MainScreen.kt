package com.auroravpn.android

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.viewmodel.MainViewModel
import androidx.compose.runtime.getValue
import com.auroravpn.android.feature_auth.ui.screen.AuthScreen
import com.auroravpn.android.feature_auth.ui.screen.LoginScreen
import com.auroravpn.android.feature_home.ui.HomeScreen

@Composable
fun MainScreen(viewModel: MainViewModel = hiltViewModel()) {
    val isTokenEmpty by viewModel.isTokenEmpty.collectAsState()
    if (isTokenEmpty) {
        AuthScreen()
    } else {
        HomeScreen()
    }
}