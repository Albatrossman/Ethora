package com.ethora.wallet.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.lock.IsLockedUseCase
import com.ethora.ui.util.navigation.Section
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val isLockedUseCase: IsLockedUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = MainScreenState())
    internal val state = _state.asStateFlow()

    fun start(onboard: Boolean) {
        _state.update {
            it.copy(
                onboard = onboard,
                startDestination = if (onboard) {
                    Section.Dashboard
                } else {
                    Section.Onboarding
                }
            )
        }

        if (onboard) {
            getIsLocked()
        } else {
            _state.update { it.copy(locked = null) }
        }
    }

    private fun getIsLocked() {
        viewModelScope.launch {
            isLockedUseCase().collect { resource ->
                resource
                    .onFailure {  }
                    .onSuccess { locked ->
                        _state.update { it.copy(locked = locked) }
                    }
            }
        }
    }

}