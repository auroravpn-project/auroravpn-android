package com.auroravpn.android.feature_auth.data.remote

data class LoginRequest (
    val username: String?,
    val password: String,
    val email: String?
) {
    init {
        require(username.isNullOrBlank() || email.isNullOrBlank()) {
            "用户名和邮箱必选填一个"
        }
    }
}
