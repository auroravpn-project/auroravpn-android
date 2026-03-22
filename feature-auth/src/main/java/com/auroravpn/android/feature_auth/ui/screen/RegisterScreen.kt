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
import com.auroravpn.android.feature_auth.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(
    registerViewModel: RegisterViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {

    val username by registerViewModel.username.collectAsState()
    val password by registerViewModel.password.collectAsState()
    val confirmPassword by registerViewModel.confirmPassword.collectAsState()
    val usernameError by registerViewModel.usernameError.collectAsState()
    val passwordError by registerViewModel.passwordError.collectAsState()
    val confirmPasswordError by registerViewModel.confirmPasswordError.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("用户名")
        OutlinedTextField(
            value = username,
            onValueChange = { registerViewModel.onUsernameChange(it) },
            placeholder = { Text("请输入用户名") },
            modifier = Modifier.fillMaxWidth(),
        )

        if (usernameError != null) {
            Text(
                text = usernameError as String,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("密码")
        OutlinedTextField(
            value = password,
            onValueChange = { registerViewModel.onPasswordChange(it) },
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

        Text("确认密码")
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { registerViewModel.onConfirmPasswordChange(it) },
            placeholder = { Text("请再次输入密码") },
            modifier = Modifier.fillMaxWidth(),
        )

        if (confirmPasswordError != null) {
            Text(
                text = confirmPasswordError as String,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { registerViewModel.register() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("注册")
        }

        Row() {
            Text("已有账号?")
            Text(
                text = "现在登录",
                color = Color.Blue,
                modifier = Modifier.clickable {
                    authViewModel.toggleScreen()
                }
            )
        }
    }
}