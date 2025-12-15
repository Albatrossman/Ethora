package com.ethora.wallet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.Clipboard
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.ethora.ui.R
import com.ethora.ui.component.AppButton
import com.ethora.ui.component.AppOutlinedTextField
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.getLastContent
import com.ethora.ui.util.navigation.Section
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun ImportWalletScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: ImportWalletScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ImportWalletScreenContent(
        state = state,
        onEvent = { event ->
            when (event) {
                is ImportWalletScreenEvent.OnImportClick -> {
                    viewModel.import(
                        alias = event.alias,
                        mnemonic = event.mnemonic,
                        onSuccess = {
                            navController.navigate(route = Section.Dashboard) {
                                this.popUpTo(route = Section.Onboarding) {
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
private fun ImportWalletScreenContent(
    state: ImportWalletScreenState,
    onEvent: (event: ImportWalletScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboard: Clipboard = LocalClipboard.current
    val scope: CoroutineScope = rememberCoroutineScope()
    val nameState: TextFieldState = rememberTextFieldState()
    val secretState: TextFieldState = rememberTextFieldState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(
                horizontal = MaterialTheme.spacing.medium,
                vertical = MaterialTheme.spacing.large
            ),
        verticalArrangement = Arrangement.spacedBy(space = 32.dp)
    ) {
        AppOutlinedTextField(
            state = nameState,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(id = R.string.label_wallet_name)) }
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(space = 16.dp)
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                AppOutlinedTextField(
                    state = secretState,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = stringResource(id = R.string.label_secret_phrase)) },
                    trailingIcon = {},
                    lineLimits = TextFieldLineLimits.MultiLine(minHeightInLines = 3, maxHeightInLines = 10)
                )

                TextButton(
                    onClick = {
                        scope.launch {
                            clipboard.getLastContent()?.let {
                                secretState.edit { append(text = it) }
                            }
                        }
                    },
                    content = { Text(text = "Paste") }
                )
            }

            Text(
                text = stringResource(id = R.string.description_secret_phrase),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
            )
        }

        AppButton(
            onClick = {
                onEvent(
                    ImportWalletScreenEvent.OnImportClick(
                        alias = nameState.text.toString(),
                        mnemonic = secretState.text.toString()
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nameState.text.isNotBlank() && secretState.text.isNotBlank(),
            content = { Text(text = stringResource(id = R.string.label_import_wallet)) }
        )
    }
}

@PreviewLightDark
@Composable
private fun ImportWalletScreenPreview() {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            ImportWalletScreenContent(
                state = ImportWalletScreenState(),
                onEvent = {}
            )
        }
    }
}