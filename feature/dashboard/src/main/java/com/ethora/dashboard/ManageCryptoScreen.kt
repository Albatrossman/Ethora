package com.ethora.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ethora.domain.model.Asset
import com.ethora.domain.model.Chain
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing

@Composable
fun ManageCryptoScreen(
    modifier: Modifier = Modifier,
    viewModel: ManageCryptoScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ManageCryptoScreenContent(
        state = state,
        onEvent = { event ->

        },
        modifier = modifier
    )
}

@Composable
private fun ManageCryptoScreenContent(
    state: ManageCryptoScreenState,
    onEvent: (event: ManageCryptoScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = MaterialTheme.spacing.medium)
        ) {
            items(items = state.assets) {
//                CryptoRow(
//                    icon = painterResource(id = it.iconResId),
//                    name = it.chain.name,
//                    balance = 0.314.toBigDecimal()
//                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ManageCryptoScreenPreview() {
    AppTheme {
        Surface {
            ManageCryptoScreenContent(
                state = ManageCryptoScreenState(
                    assets = listOf(
                        Asset.Coin(chain = Chain.BITCOIN),
                        Asset.Coin(chain = Chain.ETHEREUM),
                        Asset.Coin(chain = Chain.TRON),
                        Asset.Coin(chain = Chain.ETHEREUMCLASSIC),
                        Asset.Coin(chain = Chain.DOGECOIN)
                    )
                ),
                onEvent = {}
            )
        }
    }
}