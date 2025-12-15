package com.ethora.auth

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ethora.ui.R
import com.ethora.ui.component.AppLottieLoader
import com.ethora.ui.component.Keyboard
import com.ethora.ui.component.Passcode
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.launchBiometricAuth

@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    BackHandler(onBack = {})

    AuthScreenContent(
        state = state,
        onEvent = { event: AuthScreenEvent ->
            when (event) {
                is AuthScreenEvent.OnDigit -> viewModel.digit(digit = event.value)
                AuthScreenEvent.OnBackspace -> viewModel.backspace()
                is AuthScreenEvent.OnBiometricSuccess -> viewModel.unlock(cipher = event.cipher)
            }
        },
        modifier = modifier
    )
}

@Composable
private fun AuthScreenContent(
    state: AuthScreenState,
    onEvent: (event: AuthScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val context: Context = LocalContext.current

    LaunchedEffect(key1 = state.biometricCipher) {
        state.biometricCipher?.let { cipher ->
            context.launchBiometricAuth(
                cipher = cipher,
                onSuccess = { onEvent(AuthScreenEvent.OnBiometricSuccess(cipher = it)) }
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(
                horizontal = MaterialTheme.spacing.large,
                vertical = MaterialTheme.spacing.medium
            ),
        horizontalAlignment = Alignment.CenterHorizontally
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
                text = stringResource(id = R.string.title_enter_passcode),
                style = MaterialTheme.typography.titleMedium
            )

            Passcode(length = state.passcodeLength)
        }

        Keyboard(
            onKeyClick = { onEvent(AuthScreenEvent.OnDigit(value = it)) },
            onBiometricClick = {
                state.biometricCipher?.let { cipher ->
                    context.launchBiometricAuth(
                        cipher = cipher,
                        onSuccess = { onEvent(AuthScreenEvent.OnBiometricSuccess(cipher = it)) }
                    )
                }
            },
            onClearClick = { onEvent(AuthScreenEvent.OnBackspace) }
        )
    }
}

@PreviewLightDark
@Composable
private fun AuthScreenPreview() {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            AuthScreenContent(
                state = AuthScreenState(),
                onEvent = {}
            )
        }
    }
}