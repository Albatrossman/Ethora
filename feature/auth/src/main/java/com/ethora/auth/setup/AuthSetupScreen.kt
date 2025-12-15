package com.ethora.auth.setup

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.ethora.ui.R
import com.ethora.ui.component.AppAlertDialog
import com.ethora.ui.component.AppButton
import com.ethora.ui.component.AppLottieLoader
import com.ethora.ui.component.Keyboard
import com.ethora.ui.component.Passcode
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.launchBiometricAuth
import com.ethora.ui.util.navigation.OnboardingAction
import com.ethora.ui.util.navigation.Screen
import com.ethora.ui.util.navigation.Section

@Composable
fun AuthSetupScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: AuthSetupScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    AuthSetupScreenContent(
        state = state,
        onEvent = { event: AuthSetupScreenEvent ->
            when (event) {
                is AuthSetupScreenEvent.OnDigit -> viewModel.digit(digit = event.value)
                AuthSetupScreenEvent.OnBackspace -> viewModel.backspace()
                AuthSetupScreenEvent.OnBiometricDialogDismissRequest -> {
                    viewModel.hideBiometricDialog()
                    viewModel.setPasscode(
                        cipher = null,
                        onSuccess = {
                            navController.navigate(
                                route = if (it == OnboardingAction.CREATE_WALLET) {
                                    Section.Dashboard
                                } else {
                                    Screen.ImportWallet
                                }
                            ) {
                                this.popUpTo(
                                    route = if (it == OnboardingAction.IMPORT_WALLET) {
                                        Section.Dashboard
                                    } else {
                                        Screen.ImportWallet
                                    }
                                ) {
                                    this.inclusive = true
                                }
                            }
                        }
                    )
                }
                is AuthSetupScreenEvent.OnBiometricSuccess -> {
                    viewModel.setPasscode(
                        cipher = event.cipher,
                        onSuccess = {
                            navController.navigate(
                                route = if (it == OnboardingAction.CREATE_WALLET) {
                                    Section.Dashboard
                                } else {
                                    Screen.ImportWallet
                                }
                            ) {
                                this.popUpTo(
                                    route = if (it == OnboardingAction.IMPORT_WALLET) {
                                        Section.Dashboard
                                    } else {
                                        Screen.ImportWallet
                                    }
                                ) {
                                    this.inclusive = true
                                }
                            }
                        }
                    )
                }
            }
        },
        modifier = modifier
    )
}

@Composable
private fun AuthSetupScreenContent(
    state: AuthSetupScreenState,
    onEvent: (event: AuthSetupScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val context: Context = LocalContext.current
    val haptic: HapticFeedback = LocalHapticFeedback.current

    LaunchedEffect(key1 = state.confirmationFailed) {
        if (state.confirmationFailed) {
            haptic.performHapticFeedback(hapticFeedbackType = HapticFeedbackType.Reject)
        }
    }

    if (state.biometricPrompt) {
        AppAlertDialog(
            onDismissRequest = { onEvent(AuthSetupScreenEvent.OnBiometricDialogDismissRequest) },
            confirm = {
                AppButton(
                    onClick = {
                        state.biometricCipher?.let { it ->
                            context.launchBiometricAuth(
                                cipher = it,
                                onSuccess = { cipher ->
                                    onEvent(AuthSetupScreenEvent.OnBiometricSuccess(cipher = cipher))
                                },
                                onFailure = {
                                    onEvent(AuthSetupScreenEvent.OnBiometricDialogDismissRequest)
                                }
                            )
                        }
                    },
                    modifier = Modifier.weight(weight = 1.0F),
                    content = {
                        Text(text = stringResource(id = R.string.label_confirm))
                    }
                )
            },
            dismiss = {
                AppButton(
                    onClick = { onEvent(AuthSetupScreenEvent.OnBiometricDialogDismissRequest) },
                    modifier = Modifier.weight(weight = 1.0F),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    content = { Text(text = stringResource(id = R.string.label_deny)) }
                )
            },
            icon = {
                Image(
                    painter = painterResource(id = R.drawable.img_dialog_biometric_login),
                    contentDescription = null,
                    modifier = Modifier.width(width = 150.dp)
                )
            },
            title = { Text(text = stringResource(id = R.string.title_biometric_login)) },
            text = { Text(text = stringResource(id = R.string.description_biometric_login)) }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(
                horizontal = MaterialTheme.spacing.large,
                vertical = MaterialTheme.spacing.medium
            )
    ) {
        Column(
            modifier = Modifier
                .weight(weight = 1.0F),
            verticalArrangement = Arrangement.spacedBy(
                space = 32.dp,
                alignment = Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppLottieLoader(
                rawResId = R.raw.loading_logo,
                modifier = Modifier.size(size = 100.dp)
            )

            Text(
                text = stringResource(
                    id = if (state.step == AuthSetupScreenState.Step.SETUP) {
                        R.string.title_set_passcode
                    } else {
                        R.string.title_confirm_passcode
                    }
                ),
                style = MaterialTheme.typography.titleMedium
            )

            Passcode(length = state.passcodeLength, error = state.confirmationFailed)
        }

        Keyboard(
            onKeyClick = { digit -> onEvent(AuthSetupScreenEvent.OnDigit(value = digit)) },
            onBiometricClick = {  },
            onClearClick = { onEvent(AuthSetupScreenEvent.OnBackspace) },
            isBiometricAvailable = true
        )
    }
}

@PreviewLightDark
@Composable
private fun AuthSetupScreenPreview() {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            AuthSetupScreenContent(
                state = AuthSetupScreenState(),
                onEvent = {}
            )
        }
    }
}