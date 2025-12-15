package com.ethora.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.ethora.domain.model.Price
import com.ethora.ui.R
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.negative
import com.ethora.ui.theme.positive
import com.ethora.ui.util.formatAsPercentage
import com.ethora.ui.util.formatted
import java.math.BigDecimal

@Composable
fun CryptoRow(
    icon: Painter,
    name: String,
    symbol: String,
    balance: BigDecimal,
    price: Price,
    growth: Float,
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
        Row(
            modifier = modifier
                .height(height = 56.dp)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(space = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = icon,
                contentDescription = null,
                modifier = Modifier.size(size = 32.dp)
            )

            Column(modifier = Modifier.weight(weight = 1.0F)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(space = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = symbol,
                        style = MaterialTheme.typography.titleSmall
                    )

                    Surface(shape = MaterialTheme.shapes.extraSmall, tonalElevation = 4.dp) {
                        Text(
                            text = name,
                            modifier = Modifier.padding(
                                horizontal = 2.dp,
                                vertical = 1.dp
                            ),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(space = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = price.formatted,
                        style = MaterialTheme.typography.bodySmall
                    )

                    Text(
                        text = growth.formatAsPercentage(),
                        color = growthColor,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Column(modifier = Modifier, horizontalAlignment = Alignment.End) {
                Text(
                    text = balance.toString(),
                    style = MaterialTheme.typography.titleSmall
                )

                Text(
                    text = (price * balance).formatted,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun CryptoRowPreview() {
    AppTheme {
        CryptoRow(
            icon = painterResource(id = R.drawable.ic_asset_bitcoin),
            name = "Bitcoin",
            symbol = "BTC",
            balance = 0.003042114.toBigDecimal(),
            price = Price.from(value = 98000.toBigDecimal()),
            growth = 0.26F
        )
    }
}