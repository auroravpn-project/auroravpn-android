package com.auroravpn.android.feature_vpn.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auroravpn.android.core.network.utils.ApiResult
import com.auroravpn.android.feature_vpn.data.repository.ConnectRepository
import com.auroravpn.android.feature_vpn.data.repository.DataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DataLeftViewModel @Inject constructor(
    private val connectRepository: ConnectRepository,
    private val dataRepository: DataRepository
) : ViewModel() {
    private val _dataLeft = MutableStateFlow(0L)
    val dataLeft: StateFlow<Long> = _dataLeft

    private val _uiState = MutableSharedFlow<UIState>()
    val uiState: SharedFlow<UIState> = _uiState

    init {
        viewModelScope.launch {
            _uiState.emit(UIState.Loading)
            when (val result = dataRepository.getDataLeft()) {
                is ApiResult.Success -> {
                    _dataLeft.value = result.data
                    _uiState.emit(UIState.Loaded)
                }
                is ApiResult.Error -> {
                    _uiState.emit(UIState.Info(result.message))
                }
            }

            connectRepository.dataUsage.collect {
                if (it.dataLeft <= 3_1000_1000) {
                    _uiState.emit(UIState.Info("流量耗尽"))
                }
                _dataLeft.value = it.dataLeft
            }
        }
    }
}