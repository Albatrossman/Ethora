package com.ethora.auth.setup

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.domain.usecase.biometric.GetEncryptionBiometricCipherUseCase
import com.ethora.domain.usecase.passcode.SetPasscodeUseCase
import com.ethora.domain.usecase.wallet.CreateWalletUseCase
import com.ethora.domain.util.Empty
import com.ethora.domain.util.wipe
import com.ethora.ui.util.navigation.OnboardingAction
import com.ethora.ui.util.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.crypto.Cipher
import javax.inject.Inject

@HiltViewModel
class AuthSetupScreenViewModel @Inject constructor(
      savedStateHandle: SavedStateHandle,
    private val setPasscodeUseCase: SetPasscodeUseCase,
    private val createWalletUseCase: CreateWalletUseCase,
    private val getEncryptionBiometricCipherUseCase: GetEncryptionBiometricCipherUseCase
) : ViewModel() {

    val action: Screen.Setup = savedStateHandle.toRoute()

    private val _state = MutableStateFlow(value = AuthSetupScreenState())
    internal val state = _state.asStateFlow()

    private var passcode: CharArray = CharArray(size = 6)
    private var passcodeConfirmation: CharArray = CharArray(size = 6)

    init {
        viewModelScope.launch {
            getEncryptionBiometricCipherUseCase()
                .onFailure {  }
                .onSuccess { cipher ->
                    _state.update { it.copy(biometricCipher = cipher) }
                }
        }
    }

    fun setPasscode(cipher: Cipher?, onSuccess: (action: OnboardingAction) -> Unit) {
        viewModelScope.launch {
            setPasscodeUseCase(passcode = passcode, cipher = cipher)
                .onFailure { exception ->  }
                .onSuccess {
                    passcode.wipe()
                    passcodeConfirmation.wipe()

                    if (action.action == OnboardingAction.CREATE_WALLET) {
                        createWalletUseCase(name = "Main Wallet")
                    }

                    onSuccess(action.action)
                }
        }
    }

    fun digit(digit: Char) {
        val state = this@AuthSetupScreenViewModel.state.value
        val index = state.passcodeLength

        if (index >= 6) {
            return
        }

        when (state.step) {
            AuthSetupScreenState.Step.SETUP -> {
                passcode[index] = digit
            }
            AuthSetupScreenState.Step.VERIFY -> {
                passcodeConfirmation[index] = digit
            }
        }

        next()
    }

    fun backspace() {
        if (state.value.passcodeLength == 0) {
            return
        }

        val indexToClear = state.value.passcodeLength - 1

        when (state.value.step) {
            AuthSetupScreenState.Step.SETUP -> {
                passcode.set(index = indexToClear, value = Char.Empty)
            }
            AuthSetupScreenState.Step.VERIFY -> {
                passcodeConfirmation.set(index = indexToClear, value = Char.Empty)
            }
        }

        _state.update { it.copy(passcodeLength = it.passcodeLength - 1) }
    }

    fun hideBiometricDialog() {
        _state.update { it.copy(biometricPrompt = false) }
    }

    private fun next() {
        val state = this@AuthSetupScreenViewModel.state.value
        val newLength = state.passcodeLength + 1

        _state.update {
            it.copy(
                passcodeLength = newLength,
                confirmationFailed = false
            )
        }

        if (newLength < 6) {
            return
        }

        when (state.step) {
            AuthSetupScreenState.Step.SETUP -> {
                if (state.passcodeLength + 1 >= 6) {
                    _state.update {
                        it.copy(
                            step = AuthSetupScreenState.Step.VERIFY,
                            passcodeLength = 0
                        )
                    }
                } else {
                    _state.update {
                        it.copy(
                            passcodeLength = it.passcodeLength + 1,
                            confirmationFailed = false
                        )
                    }
                }
            }
            AuthSetupScreenState.Step.VERIFY -> {
                if (state.passcodeLength + 1 >= 6) {
                    confirmPasscode()
                } else {
                    _state.update {
                        it.copy(passcodeLength = it.passcodeLength + 1)
                    }
                }
            }
        }
    }

    private fun confirmPasscode() {
        val ok = passcode.contentEquals(other = passcodeConfirmation)

        if (ok) {
            _state.update {
                it.copy(
                    confirmationFailed = false,
                    biometricPrompt = true
                )
            }
        } else {
            clear()

            _state.update {
                it.copy(
                    step = AuthSetupScreenState.Step.SETUP,
                    passcodeLength = 0,
                    confirmationFailed = true
                )
            }
        }
    }

    private fun clear() {
        passcode.wipe()
        passcodeConfirmation.wipe()
    }

}