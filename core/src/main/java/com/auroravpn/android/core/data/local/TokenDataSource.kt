package com.auroravpn.android.core.data.local

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenDataSource @Inject constructor (
    @ApplicationContext private val context: Context
) {
    private val sharedPrefs: SharedPreferences =
        context.getSharedPreferences("prefs", Context.MODE_PRIVATE)
    private val sharedPrefsEditor = sharedPrefs.edit()

    private var sharedPrefsListener: SharedPreferences.OnSharedPreferenceChangeListener? = null

    fun clearToken() {
        sharedPrefsEditor.apply {
            remove("USER_TOKEN")
            apply()
        }
    }

    fun setToken(token: String) {
        sharedPrefsEditor.apply {
            putString("USER_TOKEN", token)
            apply()
        }
    }

    fun getToken(): String? {
        return sharedPrefs.getString("USER_TOKEN", null)
    }

    private fun withToken(
        onTokenEmpty: () -> Unit,
        onTokenPresent: () -> Unit
    ) {
        val token = sharedPrefs.getString("USER_TOKEN", null)
        if (token.isNullOrBlank()) {
            onTokenEmpty()
        } else {
            onTokenPresent()
        }
    }

    fun registerTokenListener(
        onTokenEmpty: () -> Unit,
        onTokenPresent: () -> Unit
    ) {
        withToken(
            onTokenEmpty = onTokenEmpty,
            onTokenPresent = onTokenPresent
        )

        if (sharedPrefsListener != null) {
            return
        }
        Log.d("tag", "listener")
        sharedPrefsListener = SharedPreferences.OnSharedPreferenceChangeListener {
            sharedPreferences, key ->
            when (key) {
                "USER_TOKEN" -> withToken(
                    onTokenEmpty = onTokenEmpty,
                    onTokenPresent = onTokenPresent
                )
            }
        }
        sharedPrefs.registerOnSharedPreferenceChangeListener(sharedPrefsListener)
    }

    fun unregisterTokenListener() {
        sharedPrefsListener.let {
            sharedPrefs.unregisterOnSharedPreferenceChangeListener(sharedPrefsListener)
            sharedPrefsListener = null
        }
    }
}