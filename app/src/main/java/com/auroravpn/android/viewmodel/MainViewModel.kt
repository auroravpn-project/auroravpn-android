package com.auroravpn.android.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.auroravpn.android.core.data.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val authRepository: TokenRepository
) : ViewModel() {
    private val _isTokenEmpty = MutableStateFlow(true)
    val isTokenEmpty: StateFlow<Boolean> = _isTokenEmpty

    init {
        authRepository.registerTokenListener(
            onTokenEmpty = {
                _isTokenEmpty.value = true
            },
            onTokenPresent = {
                _isTokenEmpty.value = false
            }
        )
    }

}