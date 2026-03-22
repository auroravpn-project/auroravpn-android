package com.auroravpn.android.feature_vpn.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auroravpn.android.feature_vpn.data.model.AppInfo
import com.auroravpn.android.feature_vpn.data.repository.AppInfoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppInfoViewModel @Inject constructor(
    private val appInfoRepository: AppInfoRepository
): ViewModel() {
    private val _installedApps = MutableStateFlow<Set<AppInfo>>(emptySet())
    private val _excludeApps = MutableStateFlow<Set<AppInfo>>(emptySet())
    private val _selectedApps = MutableStateFlow<Set<AppInfo>>(mutableSetOf())
    val installedApps: StateFlow<Set<AppInfo>> = _installedApps
    val excludeApps: StateFlow<Set<AppInfo>> = _excludeApps
    val selectedApps: StateFlow<Set<AppInfo>> = _selectedApps

    private val _isSelectDialogVisible = MutableStateFlow(false)

    val isSelectDialogVisible: StateFlow<Boolean> = _isSelectDialogVisible

    init {
        viewModelScope.launch {
            _installedApps.value = appInfoRepository.getInstalledApps()
            _excludeApps.value = appInfoRepository.getLocalExcludeApps()
            _selectedApps.value = _excludeApps.value
        }
    }

    fun toggleSelectDialogState() {
        _isSelectDialogVisible.value = !_isSelectDialogVisible.value
    }

    fun updateExcludeApps() {
        _excludeApps.value = _selectedApps.value
        viewModelScope.launch {
            appInfoRepository.setLocalExcludeApps(_excludeApps.value)
        }
    }

    fun resetSelectedApps() {
        _selectedApps.value = _excludeApps.value.toMutableSet()
    }

    fun removeSelectedApp(appInfo: AppInfo) {
        _selectedApps.update { it - appInfo }
    }

    fun addSelectedApp(appInfo: AppInfo) {
        _selectedApps.update { it + appInfo }
    }
}
