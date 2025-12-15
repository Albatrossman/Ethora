package com.ethora.ui.util

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer

fun Modifier.capture(layer: GraphicsLayer): Modifier {
    return this.drawWithContent {
        layer.record {
            this@drawWithContent.drawContent()
        }

        this.drawLayer(graphicsLayer = layer)
    }
}