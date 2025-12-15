package com.ethora.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.lock.IsOnboardUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val isOnboardUseCase: IsOnboardUseCase) : ViewModel() {

    private val _state = MutableStateFlow(value = MainState())
    internal val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            isOnboardUseCase()
                .onFailure { exception ->
                    _state.update {
                        it.copy(
                            loading = false,
                            onboard = false
                        )
                    }
                }
                .onSuccess {  onboard ->
                    _state.update {
                        it.copy(
                            loading = false,
                            onboard = onboard
                        )
                    }
                }
        }
    }

}