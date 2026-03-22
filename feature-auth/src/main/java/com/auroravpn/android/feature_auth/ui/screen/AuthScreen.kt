package com.auroravpn.android.feature_auth.ui.screen

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.feature_auth.viewmodel.AuthViewModel
import androidx.compose.runtime.getValue

@Composable
fun AuthScreen(viewModel: AuthViewModel = hiltViewModel()) {
    val isLoginScreen by viewModel.isLoginScreen.collectAsState()
    Log.d("tag", isLoginScreen.toString())
    if (isLoginScreen) {
        LoginScreen()
    } else {
        RegisterScreen()
    }
}
