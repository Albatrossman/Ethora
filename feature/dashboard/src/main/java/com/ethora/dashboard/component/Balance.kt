package com.ethora.dashboard.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ethora.ui.R
import com.ethora.ui.component.AppButton
import com.ethora.ui.component.AppHorizontalDivider
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.LocalBackdrop
import com.ethora.ui.theme.negative
import com.ethora.ui.theme.positive
import com.ethora.ui.util.formatAsPercentage
import com.kyant.backdrop.backdrops.rememberLayerBackdrop

@Composable
fun BalanceCard(
    alias: String,
    balance: String,
    growth: Float,
    onReceiveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val growthColor = when {
        growth > 0 -> MaterialTheme.colorScheme.positive
        growth < 0 -> MaterialTheme.colorScheme.negative
        else -> MaterialTheme.colorScheme.outline
    }

    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(all = 12.dp),
            verticalArrangement = Arrangement.spacedBy(space = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(weight = 1.0F),
                    horizontalArrangement = Arrangement.spacedBy(space = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_primary_wallet_bulk_24),
                        contentDescription = null
                    )

                    Text(
                        text = alias,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                AppButton(
                    onClick = onReceiveClick,
                    content = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(space = 8.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_primary_receive_light_24),
                                contentDescription = null,
                                modifier = Modifier.size(size = 22.dp)
                            )

                            Text(text = stringResource(id = R.string.label_receive))
                        }
                    }
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(space = 4.dp)) {
                Text(
                    text = balance,
                    modifier = Modifier.alignByBaseline(),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = growth.formatAsPercentage(),
                    modifier = Modifier.alignByBaseline(),
                    color = growthColor
                )
            }

            AppHorizontalDivider()

            Row(
                horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Action(
                    icon = painterResource(id = R.drawable.ic_primary_send_light_24),
                    label = stringResource(id = R.string.label_send),
                    onClick = {},
                    modifier = Modifier.weight(weight = 1.0F)
                )

                Action(
                    icon = painterResource(id = R.drawable.ic_primary_swap_light_24),
                    label = stringResource(id = R.string.label_swap),
                    onClick = {},
                    modifier = Modifier.weight(weight = 1.0F)
                )

                Action(
                    icon = painterResource(id = R.drawable.ic_primary_buy_light_24),
                    label = stringResource(id = R.string.label_buy),
                    onClick = {},
                    modifier = Modifier.weight(weight = 1.0F)
                )

                Action(
                    icon = painterResource(id = R.drawable.ic_primary_sell_light_24),
                    label = stringResource(id = R.string.label_sell),
                    onClick = {},
                    modifier = Modifier.weight(weight = 1.0F)
                )
            }
        }
    }
}

@Preview
@Composable
private fun BalanceCardPreview() {
    AppTheme {
        CompositionLocalProvider(value = LocalBackdrop provides rememberLayerBackdrop()) {
            BalanceCard(
                alias = "Main Wallet",
                balance = "$25,350.32",
                growth = 5.45F,
                onReceiveClick = {}
            )
        }
    }
}