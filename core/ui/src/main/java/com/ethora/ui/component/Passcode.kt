package com.ethora.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.ethora.ui.theme.AppTheme

@Composable
fun Passcode(
    length: Int,
    modifier: Modifier = Modifier,
    error: Boolean = false
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(times = 6) { index ->
            val color = when {
                index <= length - 1 -> MaterialTheme.colorScheme.outline
                index == length -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.outlineVariant
            }

            Box(
                modifier = Modifier
                    .weight(weight = 1.0F)
                    .height(height = 56.dp)
                    .border(
                        width = 2.dp,
                        color = if (error) MaterialTheme.colorScheme.error else color,
                        shape = MaterialTheme.shapes.medium
                    ),
                contentAlignment = Alignment.Center
            ) {
                val filled: Boolean = remember(key1 = length) { index <= length - 1 }

                this@Row.AnimatedVisibility(
                    visible = filled,
                    enter = scaleIn(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioHighBouncy,
                            stiffness = Spring.StiffnessLow
                        ),
                        initialScale = 0.5F
                    ),
                    exit = scaleOut(),
                    content = {
                        Box(
                            modifier = Modifier
                                .size(size = 8.dp)
                                .clip(CircleShape)
                                .background(color = MaterialTheme.colorScheme.onSurface)
                        )
                    }
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun PasscodePreview() {
    AppTheme {
        Passcode(length = 3)
    }
}