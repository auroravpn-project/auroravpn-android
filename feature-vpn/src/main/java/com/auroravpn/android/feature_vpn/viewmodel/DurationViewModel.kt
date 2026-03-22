package com.auroravpn.android.feature_vpn.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auroravpn.android.core.network.utils.ApiResult
import com.auroravpn.android.feature_vpn.data.repository.DataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DurationViewModel @Inject constructor(
    val dataRepository: DataRepository
) : ViewModel() {
    private val _duration = MutableStateFlow(0L)
    val duration: StateFlow<Long> = _duration

    private val _uiState = MutableSharedFlow<UIState>()
    val uiState: SharedFlow<UIState> = _uiState

    init {
        viewModelScope.launch {
            when (val result = dataRepository.getDuration()) {
                is ApiResult.Success -> {
                    _duration.value = result.data
                    _uiState.emit(UIState.Loaded)
                }
                is ApiResult.Error -> {
                    _uiState.emit(UIState.Info(result.message))
                }
            }
        }
    }
}