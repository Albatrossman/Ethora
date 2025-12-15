package com.ethora.wallet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ethora.ui.R
import com.ethora.ui.component.AppButton
import com.ethora.ui.component.AppOutlinedTextField
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing

@Composable
fun CreateWalletScreen(
    modifier: Modifier = Modifier,
    viewModel: CreateWalletScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CreateWalletScreenContent(
        state = state,
        onEvent = { event: CreateWalletScreenEvent ->
            when (event) {
               is CreateWalletScreenEvent.OnCreateClick -> viewModel.create(name = event.name)
            }
        },
        modifier = modifier
    )
}

@Composable
private fun CreateWalletScreenContent(
    state: CreateWalletScreenState,
    onEvent: (event: CreateWalletScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val alias: TextFieldState = rememberTextFieldState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = MaterialTheme.spacing.medium,
                vertical = MaterialTheme.spacing.large
            ),
        verticalArrangement = Arrangement.spacedBy(space = 16.dp)
    ) {
        AppOutlinedTextField(
            state = alias,
            label = { Text(text = stringResource(id = R.string.label_wallet_name)) },
            modifier = Modifier.fillMaxWidth()
        )

        AppButton(
            onClick = { onEvent(CreateWalletScreenEvent.OnCreateClick(name = alias.text.toString())) },
            modifier = Modifier.fillMaxWidth(),
            content = { Text(text = stringResource(id = R.string.label_create)) }
        )

//        Column {
//            state.wallets.forEach {
//                Text(it.alias)
//            }
//        }
    }
}

@PreviewLightDark
@Composable
private fun CreateWalletScreenPreview() {
    AppTheme {
        CreateWalletScreenContent(
            state = CreateWalletScreenState(),
            onEvent = {}
        )
    }
}