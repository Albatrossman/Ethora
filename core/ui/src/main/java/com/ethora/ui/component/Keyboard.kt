package com.ethora.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ethora.ui.R
import com.ethora.ui.theme.AppTheme

@Composable
fun Keyboard(
    onKeyClick: (value: Char) -> Unit,
    onBiometricClick: () -> Unit,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier,
    isBiometricAvailable: Boolean = true
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(space = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
            (1..3).forEach { number ->
                Key(
                    value = number,
                    onClick = { onKeyClick(number.toChar()) }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
            (4..6).forEach { number ->
                Key(
                    value = number,
                    onClick = { onKeyClick(number.toChar()) }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
            (7..9).forEach { number ->
                Key(
                    value = number,
                    onClick = { onKeyClick(number.toChar()) }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
            if (isBiometricAvailable) {
                Key(
                    value = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_primary_fingerprint_twotone_24),
                            contentDescription = stringResource(id = R.string.content_description_fingerprint),
                            modifier = Modifier.size(size = 32.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    onClick = onBiometricClick
                )
            } else {
                Spacer(modifier = Modifier.size(size = KeySize))
            }

            Key(
                value = 0,
                onClick = { onKeyClick('0') }
            )

            Key(
                value = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_primary_clear_twotone_24),
                        contentDescription = stringResource(id = R.string.content_description_fingerprint),
                        modifier = Modifier
                            .size(size = 36.dp)
                            .padding(end = 2.dp)
                    )
                },
                onClick = onClearClick
            )
        }
    }
}

@Composable
private fun RowScope.Key(
    value: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .weight(weight = 1.0F)
            .height(height = KeySize)
            .clip(shape = CircleShape)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
private fun RowScope.Key(
    value: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .weight(weight = 1.0F)
            .height(height = KeySize)
            .clip(shape = CircleShape)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            value()
        }
    }
}

@Preview
@Composable
private fun KeyboardPreview() {
    AppTheme {
        Keyboard(
            onKeyClick = {},
            onBiometricClick = {},
            onClearClick = {}
        )
    }
}

private val KeySize: Dp = 64.dp