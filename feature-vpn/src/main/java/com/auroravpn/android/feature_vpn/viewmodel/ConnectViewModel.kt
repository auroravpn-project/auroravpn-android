package com.auroravpn.android.feature_vpn.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auroravpn.android.feature_vpn.data.repository.DataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.auroravpn.android.core.network.utils.ApiResult
import com.auroravpn.android.feature_vpn.data.repository.ConnectRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class ConnectViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val connectRepository: ConnectRepository,
    private val dataRepository: DataRepository
) : ViewModel() {
    val connectState = connectRepository.connectState
    private val _uiState = MutableSharedFlow<UIState>()
    val uiState: SharedFlow<UIState> = _uiState

    fun connect() {
        viewModelScope.launch {
            connectRepository.connect()
        }
    }

    fun disconnect() {
        viewModelScope.launch {
            connectRepository.disconnect()
        }
    }
}