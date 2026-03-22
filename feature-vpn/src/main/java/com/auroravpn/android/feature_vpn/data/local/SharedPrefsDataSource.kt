package com.auroravpn.android.feature_vpn.data.local

import android.content.Context
import android.content.SharedPreferences
import android.util.Base64
import android.util.Log
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.wireguard.crypto.Key
import com.wireguard.crypto.KeyPair
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import com.auroravpn.android.feature_vpn.data.model.AppInfo
import com.auroravpn.android.feature_vpn.data.model.PackageInfo

@Singleton
class SharedPrefsDataSource @Inject constructor (
    @ApplicationContext private val context: Context
) {
    private val sharedPrefs: SharedPreferences =
        context.getSharedPreferences("prefs", Context.MODE_PRIVATE)
    private val sharedPrefsEditor = sharedPrefs.edit()

    private val securePrefs = EncryptedSharedPreferences.create(
         context,
        "secure_prefs",
        MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    private val securePrefsEditor = securePrefs.edit()

    private val gson = Gson()

    fun getKeyPair(): KeyPair? {
        val privateKey = securePrefs.getString("WG_SECRET_KEY", null)
        return privateKey?.let {
            val privateKeyBytes =  Base64.decode(it, Base64.NO_WRAP)
            KeyPair(Key.fromBytes(privateKeyBytes))
        }
    }

    fun setKeyPair(keyPair: KeyPair) {
        securePrefsEditor.apply {
            val privateKey = Base64.encodeToString(keyPair.privateKey.bytes, Base64.NO_WRAP)
            putString("WG_SECRET_KEY", privateKey)
            apply()
        }
    }

    fun getLocalExcludePackages(): Set<PackageInfo> {
        val json = sharedPrefs.getString("EXCLUDE_APPS", "[]")
        val listType = object : TypeToken<Set<PackageInfo>>() {}.type
        val localExcludePackages: Set<PackageInfo> = gson.fromJson(json, listType)
        return localExcludePackages
    }

    fun setLocalExcludePackages(excludePackages: Set<PackageInfo>) {
        val json: String = gson.toJson(excludePackages)
        sharedPrefsEditor.apply {
            putString("EXCLUDE_APPS", json)
            apply()
        }
    }
}