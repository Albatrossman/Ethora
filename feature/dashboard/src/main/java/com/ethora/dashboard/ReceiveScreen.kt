package com.ethora.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.ethora.domain.model.Chain
import com.ethora.domain.model.Asset
import com.ethora.ui.R
import com.ethora.ui.component.Alert
import com.ethora.ui.component.AppImage
import com.ethora.ui.component.AppTopAppBar
import com.ethora.ui.component.LabeledIconButton
import com.ethora.ui.component.QrCode
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.capture
import com.ethora.ui.util.iconResId
import com.ethora.ui.util.share
import kotlinx.coroutines.launch

@Composable
fun ReceiveScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: ReceiveScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ReceiveScreenContent(
        state = state,
        onEvent = { event ->
            when (event) {
                ReceiveScreenEvent.OnBackClick -> navController.navigateUp()
            }
        },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReceiveScreenContent(
    state: ReceiveScreenState,
    onEvent: (event: ReceiveScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val graphicsLayer = rememberGraphicsLayer()

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppTopAppBar(
            title = { Text(text = stringResource(id = R.string.title_receive)) },
            navigationIcon = {
                IconButton(
                    onClick = { onEvent(ReceiveScreenEvent.OnBackClick) },
                    content = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_primary_arrow_left_light_24),
                            contentDescription = null
                        )
                    }
                )
            }
        )

        Alert(
            message = "Only Send Ethereum (ETH) assets to this address. Other assets will be lost forever.",
            modifier = Modifier.padding(horizontal = MaterialTheme.spacing.medium)
        )

        Column(
            modifier = Modifier
                .weight(weight = 1.0F)
                .padding(horizontal = MaterialTheme.spacing.large)
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier.capture(layer = graphicsLayer),
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant
                ),
                tonalElevation = 1.dp
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(space = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AssetType(
                        icon = state.asset!!.iconResId,
                        symbol = state.asset.symbol,
                        type = if (state.asset is Asset.Coin) "COIN" else "TOKEN",
                        modifier = Modifier
                            .padding(top = 12.dp)
                            .padding(horizontal = 12.dp)
                    )
                    
                    Surface(color = Color.White) {
                        Box(
                            modifier = Modifier.padding(all = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            QrCode(
                                content = state.address!!,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Text(
                        text = state.address!!,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .padding(horizontal = 12.dp)
                            .padding(bottom = 12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(height = 16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LabeledIconButton(
                    painter = painterResource(id = R.drawable.ic_primary_copy_bulk_24),
                    label = stringResource(id = R.string.label_copy),
                    onClick = {}
                )

                LabeledIconButton(
                    painter = painterResource(id = R.drawable.ic_primary_hashtag_bulk_24),
                    label = stringResource(id = R.string.label_set_amount),
                    onClick = {}
                )

                LabeledIconButton(
                    painter = painterResource(id = R.drawable.ic_primary_share_bulk_24),
                    label = stringResource(id = R.string.label_share),
                    onClick = {
                        scope.launch {
                            val bitmap = graphicsLayer.toImageBitmap()

                            val text = buildString {
                                append("Only send ${state.asset?.symbol ?: "ETH"} to this address.\n")
                                append("Other assets will be lost forever.\n\n")
                                append("Address:\n")
                                append(state.address ?: "")
                            }

                            bitmap.share(
                                context = context,
                                text = text,
                                fileName = "receive_${state.asset?.symbol ?: "eth"}.png"
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun AssetType(
    icon: Any?,
    symbol: String,
    type: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(space = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppImage(
            model = icon,
            contentDescription = null,
            modifier = Modifier.size(size = 24.dp)
        )

        Text(
            text = symbol,
            style = MaterialTheme.typography.titleSmall
        )

        Surface(
            shape = CircleShape,
            tonalElevation = 4.dp
        ) {
            Text(
                text = type,
                modifier = Modifier.padding(
                    horizontal = 4.dp,
                    vertical = 2.dp
                ),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ReceiveScreenPreview() {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            ReceiveScreenContent(
                state = ReceiveScreenState(
                    asset = Asset.Coin(chain = Chain.ETHEREUM),
                    address = "0xd1ED0f88daD6992Ad842381D12FBb3eF0Aa487aF"
                ),
                onEvent = {}
            )
        }
    }
}