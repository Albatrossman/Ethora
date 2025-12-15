package com.ethora.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.wallet.CreateWalletUseCase
import com.ethora.domain.usecase.wallet.GetWalletAliasesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateWalletScreenViewModel @Inject constructor(
    private val createWalletUseCase: CreateWalletUseCase,
    private val getWalletAliasesUseCase: GetWalletAliasesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = CreateWalletScreenState())
    internal val state = _state.asStateFlow()

    init {
        getWallets()
    }

    fun create(name: String) {
        viewModelScope.launch {
            createWalletUseCase.invoke(name = name)
                .onFailure {  }
                .onSuccess {
                    getWallets()
                }
        }
    }

    private fun getWallets() {
        viewModelScope.launch {
            getWalletAliasesUseCase().collect { resource ->
                resource
                    .onFailure {  }
                    .onSuccess {  }
            }
        }
    }

}