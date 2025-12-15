package com.ethora.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.wallet.ImportWalletUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ImportWalletScreenViewModel @Inject constructor(
    private val importWalletUseCase: ImportWalletUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = ImportWalletScreenState())
    internal val state = _state.asStateFlow()

    fun import(alias: String, mnemonic: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            importWalletUseCase(alias = alias, mnemonic = mnemonic)
                .onFailure { exception ->  }
                .onSuccess {
                    onSuccess()
                }
        }
    }

}