package com.ethora.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.ethora.ui.theme.LocalBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy

@Composable
fun Glass(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(backgroundColor = color),
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier.then(
            other = Modifier.drawBackdrop(
                backdrop = LocalBackdrop.current,
                shape = { shape },
                effects = {
                    this.vibrancy()
                    this.blur(radius = 4.0F.dp.toPx())
                    this.lens(
                        refractionHeight = 16.0F.dp.toPx(),
                        refractionAmount = 32.0F.dp.toPx()
                    )
                },
                onDrawSurface = {
                    this.drawRect(color = color.copy(alpha = 0.5F))
                }
            )
        ),
        color = Color.Transparent,
        contentColor = contentColor,
        content = content
    )
}

@Composable
fun Glass(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(backgroundColor = color),
    content: @Composable () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier.then(
            other = Modifier.drawBackdrop(
                backdrop = LocalBackdrop.current,
                shape = { shape },
                effects = {
                    this.vibrancy()
                    this.blur(radius = 4.0F.dp.toPx())
                    this.lens(
                        refractionHeight = 16.0F.dp.toPx(),
                        refractionAmount = 32.0F.dp.toPx()
                    )
                },
                onDrawSurface = {
                    this.drawRect(color = color.copy(alpha = 0.5F))
                }
            )
        ),
        color = Color.Transparent,
        contentColor = contentColor,
        content = content
    )
}