package com.ethora.ui.theme

import androidx.compose.material3.Shapes
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

internal val shapes = Shapes()

object EthoraHexagonShape : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path()

        val origLeft = 80f
        val origTop = 48f
        val origRight = 432f
        val origBottom = 464f
        val origWidth = origRight - origLeft
        val origHeight = origBottom - origTop

        val scale = kotlin.math.min(size.width / origWidth, size.height / origHeight)

        val offsetX = (size.width - origWidth * scale) / 2f
        val offsetY = (size.height - origHeight * scale) / 2f

        fun tx(x: Float) = (x - origLeft) * scale + offsetX
        fun ty(y: Float) = (y - origTop) * scale + offsetY

        path.moveTo(tx(256f), ty(48f))

        path.lineTo(tx(416f), ty(140f))
        path.quadraticTo(
            tx(432f), ty(148f),
            tx(432f), ty(168f)
        )

        path.lineTo(tx(432f), ty(344f))
        path.quadraticTo(
            tx(432f), ty(364f),
            tx(416f), ty(372f)
        )

        path.lineTo(tx(256f), ty(464f))

        path.lineTo(tx(96f), ty(372f))
        path.quadraticTo(
            tx(80f), ty(364f),
            tx(80f), ty(344f)
        )

        path.lineTo(tx(80f), ty(168f))
        path.quadraticTo(
            tx(80f), ty(148f),
            tx(96f), ty(140f)
        )

        path.close()

        return Outline.Generic(path)
    }
}