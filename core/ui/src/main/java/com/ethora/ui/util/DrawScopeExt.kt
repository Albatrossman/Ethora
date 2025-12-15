package com.ethora.ui.util

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.min

internal fun DrawScope.drawEthoraHexagon(
    topLeft: Offset,
    size: Size,
    color: Brush
) {
    val origLeft = 80.0F
    val origTop = 48.0F
    val origRight = 432.0F
    val origBottom = 464.0F
    val origWidth = origRight - origLeft
    val origHeight = origBottom - origTop

    val scale = min(a = size.width / origWidth, b = size.height / origHeight)

    val offsetX = topLeft.x + (size.width - origWidth * scale) / 2.0F
    val offsetY = topLeft.y + (size.height - origHeight * scale) / 2.0F

    fun tx(x: Float): Float {
        return (x - origLeft) * scale + offsetX
    }

    fun ty(y: Float): Float {
        return (y - origTop) * scale + offsetY
    }

    val path = Path().apply {
        moveTo(x = tx(x = 256f), y = ty(y = 48f))

        lineTo(x = tx(x = 416f), y = ty(y = 140f))
        quadraticTo(
            x1 = tx(x = 432F),
            y1 = ty(y = 148F),
            x2 = tx(x = 432F),
            y2 = ty(y = 168F)
        )

        lineTo(x = tx(x = 432F), y = ty(y = 344F))
        quadraticTo(
            x1 = tx(x = 432F),
            y1 = ty(y = 364F),
            x2 = tx(x = 416F),
            y2 = ty(y = 372F)
        )

        lineTo(x = tx(x = 256.0F), y = ty(y = 464.0F))

        lineTo(x = tx(x = 96.0F), y = ty(y = 372.0F))
        quadraticTo(
            x1 = tx(x = 80.0F),
            y1 = ty(y = 364.0F),
            x2 = tx(x = 80.0F),
            y2 = ty(y = 344.0F)
        )

        lineTo(x = tx(x = 80.0F), y = ty(y = 168.0F))
        quadraticTo(
            x1 = tx(x = 80.0F),
            y1 = ty(y = 148.0F),
            x2 = tx(x = 96.0F),
            y2 = ty(y = 140.0F)
        )

        close()
    }

    drawPath(path = path, brush = color)
}