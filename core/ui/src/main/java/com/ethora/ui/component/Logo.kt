package com.ethora.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ethora.ui.R
import com.ethora.ui.theme.AppTheme

@Composable
fun AppLogo(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.ic_logo),
        contentDescription = stringResource(id = R.string.content_description_fingerprint),
        modifier = modifier.defaultMinSize(minWidth = DefaultMinSize, minHeight = DefaultMinSize),
    )
}

@PreviewLightDark
@Composable
private fun AppLLogoPreview() {
    AppTheme {
        AppLogo()
    }
}

//@Composable
//fun AppLogoMonochrome(
//    modifier: Modifier = Modifier,
//    color: Color = MaterialTheme.colorScheme.primary
//) {
//    Image(
//        painter = painterResource(id = R.drawable.ic_logo_monochrome),
//        contentDescription = stringResource(id = R.string.content_description_fingerprint),
//        modifier = modifier.defaultMinSize(minWidth = DefaultMinSize, minHeight = DefaultMinSize),
//        colorFilter = ColorFilter.tint(color = color)
//    )
//}

@Composable
fun AppLogoMonochrome(
    modifier: Modifier = Modifier,
    brush: Brush = Brush.linearGradient(colors = listOf(
        Color(color = 0xFF6D28D9),
        Color(color = 0xFF3B82F6),
        Color(color = 0xFF06B6D4)
    ))
) {
    Icon(
        painter = painterResource(id = R.drawable.ic_logo_monochrome),
        contentDescription = stringResource(id = R.string.content_description_fingerprint),
        modifier = modifier
            .defaultMinSize(minWidth = DefaultMinSize, minHeight = DefaultMinSize)
            .graphicsLayer(alpha = 0.99f)
            .drawWithContent {
                drawContent()
                drawRect(
                    brush = brush,
                    blendMode = BlendMode.SrcIn
                )
            },
        tint = Color.White
    )
}

@PreviewLightDark
@Composable
private fun AppLLogoMonochromePreview() {
    AppTheme {
        AppLogoMonochrome()
    }
}

private val DefaultMinSize: Dp = 100.dp