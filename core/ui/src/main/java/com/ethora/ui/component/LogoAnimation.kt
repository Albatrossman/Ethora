package com.ethora.ui.component

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

@Composable
fun EthoraLogoAnimated(modifier: Modifier = Modifier) {
    val outerPathData = "M256,48 L416,140 Q432,148 432,168 V344 Q432,364 416,372 L256,464 L96,372 Q80,364 80,344 V168 Q80,148 96,140 Z"
    val innerPathData = "M256,92 L384,166 Q392,170 392,180 V332 Q392,342 384,346 L256,420 L128,346 Q120,342 120,332 V180 Q120,170 128,166 Z"

    val outer = remember { PathParser().parsePathString(outerPathData).toPath() }
    val inner = remember { PathParser().parsePathString(innerPathData).toPath() }

    val rot by animateFloatAsState(
        targetValue = 360f,
        animationSpec = tween(durationMillis = 1500, easing = CubicBezierEasing(0.4f, 0f, 0.2f, 1f)),
        label = "core-rotate"
    )

    Canvas(modifier = modifier.width(100.dp).aspectRatio(1f)) {
        val s = size.minDimension / 512f
        withTransform({
            scale(scaleX = s, scaleY = s)
        }) {
            val grad = Brush.linearGradient(
                colors = listOf(Color(0xFF6D28D9), Color(0xFF3B82F6), Color(0xFF06B6D4)),
                start = Offset(0f, 0f),
                end = Offset(512f, 512f)
            )

            drawPath(
                path = outer,
                brush = grad,
                style = Stroke(width = 28f, join = StrokeJoin.Round)
            )

            // CORE group rotates around (256,256)
            withTransform({
                rotate(degrees = rot, pivot = Offset(256f, 256f))
            }) {
                // Inner hexagon fill (gradient)
                drawPath(path = inner, brush = grad)

                // E bars (rounded rects, opacities 0.95 / 0.9 / 0.95)
                drawRoundRect(
                    color = Color(0xF2F9FAFB),
                    topLeft = Offset(168f, 172f),
                    size = Size(176f, 32f),
                    cornerRadius = CornerRadius(16f, 16f)
                )
                drawRoundRect(
                    color = Color(0xE6E0F2FE),
                    topLeft = Offset(168f, 240f),
                    size = Size(120f, 32f),
                    cornerRadius = CornerRadius(16f, 16f)
                )
                drawRoundRect(
                    color = Color(0xF2F9FAFB),
                    topLeft = Offset(168f, 308f),
                    size = Size(176f, 32f),
                    cornerRadius = CornerRadius(16f, 16f)
                )
            }
        }
    }
}