package com.auroravpn.android

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.auroravpn.android.core.design.theme.AppTheme
import com.auroravpn.android.feature_auth.ui.screen.AuthScreen
import com.auroravpn.android.feature_home.ui.HomeScreen
import com.auroravpn.android.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity: AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppTheme {
                MainScreen()
            }
        }
    }

}