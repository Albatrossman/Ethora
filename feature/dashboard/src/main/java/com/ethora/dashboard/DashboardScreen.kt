package com.ethora.dashboard

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.ethora.dashboard.component.BalanceCard
import com.ethora.ui.R
import com.ethora.ui.component.AppTab
import com.ethora.ui.component.Chart
import com.ethora.ui.component.AppTabRow
import com.ethora.ui.component.CryptoRow
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.LocalBackdrop
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.formatted
import com.ethora.ui.util.iconResId
import com.ethora.ui.util.navigation.Screen
import com.kyant.backdrop.backdrops.rememberLayerBackdrop

@Composable
fun DashboardScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: DashboardScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.commands.collect { command ->
            when (command) {
                DashboardScreenCommand.ShowAuthScreen -> navController.navigate(route = Screen.Auth)
            }
        }
    }

    CompositionLocalProvider(value = LocalBackdrop provides rememberLayerBackdrop()) {
        DashboardScreenContent(
            state = state,
            onEvent = { event ->
                when (event) {
                    DashboardScreenEvent.OnReceiveClick -> navController.navigate(route = Screen.Receive)
                }
            },
            modifier = modifier
        )
    }
}

@Composable
private fun DashboardScreenContent(
    state: DashboardScreenState,
    onEvent: (event: DashboardScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val density = LocalDensity.current
    val collapseRangePx = with(receiver = density) { 200.dp.toPx() }
    val progress by remember {
        derivedStateOf {
            val offset = listState.firstVisibleItemScrollOffset.toFloat()

            when {
                listState.firstVisibleItemIndex > 0 -> 1.0F
                else -> (offset / collapseRangePx).coerceIn(0.0F, 1.0F)
            }
        }
    }
    val scale by animateFloatAsState(
        targetValue = 1.0F - progress,
        label = "chartScale"
    )
    val alpha by animateFloatAsState(
        targetValue = 1.0F - progress,
        label = "chartAlpha"
    )

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BalanceCard(
            alias = state.walletAliases.firstOrNull()?.value ?: "Main Wallet",
            balance = state.balance.formatted,
            growth = state.growth,
            onReceiveClick = { onEvent(DashboardScreenEvent.OnReceiveClick) },
            modifier = Modifier
                .padding(top = MaterialTheme.spacing.large)
                .padding(horizontal = MaterialTheme.spacing.medium)
        )

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(
                start = MaterialTheme.spacing.medium,
                top = 16.dp,
                end = MaterialTheme.spacing.medium,
                bottom = 88.dp
            ),
            verticalArrangement = Arrangement.spacedBy(space = 16.dp),
        ) {
            item {
                Chart(
                    data = state.chartData.map { it },
                    modifier = Modifier
                        .padding(horizontal = MaterialTheme.spacing.medium, vertical = 24.dp)
                        .fillMaxWidth()
                        .height(height = 100.dp)
                        .graphicsLayer {
                            this.scaleX = scale
                            this.scaleY = scale
                            this.alpha = alpha
                        }

                )
            }

            stickyHeader {
                AppTabRow(
                    selectedTabIndex = 0,
                    tabs = {
                        AppTab(
                            selected = true,
                            onClick = {},
                            text = { Text(text = stringResource(id = R.string.label_crypto)) }
                        )

                        IconButton(
                            onClick = {},
                            content = {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_primary_plus_light_24),
                                    contentDescription = null
                                )
                            }
                        )
                    }
                )
            }

            items(items = state.portfolio) { balance ->
                CryptoRow(
                    icon = painterResource(id = balance.asset.iconResId),
                    name = balance.asset.name,
                    symbol = balance.asset.symbol,
                    balance = balance.balance.decimal,
                    price = balance.market.price,
                    growth = balance.market.priceChange24hPercent.toFloat()
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun DashboardScreenPreview() {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            DashboardScreenContent(
                state = DashboardScreenState(),
                onEvent = {}
            )
        }
    }
}