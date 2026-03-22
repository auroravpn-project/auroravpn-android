package com.auroravpn.android.feature_auth.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.auroravpn.android.feature_auth.viewmodel.AuthViewModel
import com.auroravpn.android.feature_auth.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val identifierError by loginViewModel.identifierError.collectAsState()
    val passwordError by loginViewModel.passwordError.collectAsState()
    val identifier by loginViewModel.identifier.collectAsState()
    val password by loginViewModel.password.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("用户名/邮箱")
        OutlinedTextField(
            value = identifier,
            onValueChange = { loginViewModel.onIdentifierChange(it) },
            placeholder = { Text("请输入用户名/邮箱") },
            modifier = Modifier.fillMaxWidth(),
        )

        if (identifierError != null) {
            Text(
                text = identifierError as String,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("密码")
        OutlinedTextField(
            value = password,
            onValueChange = { loginViewModel.onPasswordChange(it) },
            placeholder = { Text("请输入密码") },
            modifier = Modifier.fillMaxWidth(),
        )

        if (passwordError != null) {
            Text(
                text = passwordError as String,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { loginViewModel.login() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("登录")
        }

        Row() {
            Text("没有账号?")
            Text(
                text = "立即注册",
                color = Color.Blue,
                modifier = Modifier.clickable {
                    authViewModel.toggleScreen()
                }
            )
        }
    }
}