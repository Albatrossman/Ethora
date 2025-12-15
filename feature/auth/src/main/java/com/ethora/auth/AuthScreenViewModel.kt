package com.ethora.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.biometric.GetDecryptionBiometricCipherUseCase
import com.ethora.domain.usecase.lock.UnlockUseCase
import com.ethora.domain.util.Empty
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.crypto.Cipher
import javax.inject.Inject

@HiltViewModel
class AuthScreenViewModel @Inject constructor(
    private val getDecryptionBiometricCipherUseCase: GetDecryptionBiometricCipherUseCase,
    private val unlockUseCase: UnlockUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = AuthScreenState())
    internal val state = _state.asStateFlow()

    private var passcode: CharArray = CharArray(size = 6)

    init {
        getCipher()
    }

    fun digit(digit: Char) {
        val currentLength = state.value.passcodeLength
        if (currentLength >= 6 || state.value.loading) return

        passcode[currentLength] = digit

        val newLength = currentLength + 1

        _state.update { it.copy(passcodeLength = newLength) }

        if (newLength == 6) {
            unlock()
        }
    }

    fun backspace() {
        if (state.value.passcodeLength == 0 || state.value.loading) {
            return
        }

        val indexToClear = state.value.passcodeLength - 1
        passcode.set(index = indexToClear, value = Char.Empty)
        _state.update { it.copy(passcodeLength = it.passcodeLength - 1) }
    }

    fun unlock(cipher: Cipher?) {
        viewModelScope.launch {
            cipher?.let {
                _state.update { it.copy(loading = true) }

                unlockUseCase(cipher = cipher)
                    .onFailure {
                        _state.update { it.copy(loading = false) }
                        reset()
                    }
                    .onSuccess {
                        _state.update { it.copy(loading = false) }
                        reset()
                    }
            }
        }
    }

    private fun unlock() {
        viewModelScope.launch {
            _state.update { it.copy(loading = true) }

            unlockUseCase(passcode = passcode)
                .onFailure {
                    _state.update { it.copy(loading = false) }
                    reset()
                }
                .onSuccess {
                    _state.update { it.copy(loading = false) }
                    reset()
                }
        }
    }

    private fun reset() {
        passcode.fill(element = Char.Empty)
        _state.update { AuthScreenState() }
        getCipher()
    }

    private fun getCipher() {
        viewModelScope.launch {
            getDecryptionBiometricCipherUseCase()
                .onFailure {  }
                .onSuccess { cipher ->
                    _state.update { it.copy(biometricCipher = cipher) }
                }
        }
    }

}