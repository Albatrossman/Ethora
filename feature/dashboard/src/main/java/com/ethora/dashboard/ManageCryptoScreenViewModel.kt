package com.ethora.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.asset.DisableAssetUseCase
import com.ethora.domain.usecase.asset.EnableAssetUseCase
import com.ethora.domain.usecase.asset.GetEnabledAssetsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ManageCryptoScreenViewModel @Inject constructor(
    private val getEnabledAssetsUseCase: GetEnabledAssetsUseCase,
    private val enableAssetUseCase: EnableAssetUseCase,
    private val disableAssetUseCase: DisableAssetUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = ManageCryptoScreenState())
    internal val state = _state.asStateFlow()

    private fun getEnabledAssets() {
        viewModelScope.launch {
            getEnabledAssetsUseCase().collect { resource ->
                resource
                    .onFailure {  }
                    .onSuccess { assets ->

                    }
            }
        }
    }


}