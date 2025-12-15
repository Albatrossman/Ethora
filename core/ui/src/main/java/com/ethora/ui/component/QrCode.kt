package com.ethora.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.primaryGradient
import com.ethora.ui.util.drawEthoraHexagon
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import com.google.zxing.qrcode.encoder.ByteMatrix
import com.google.zxing.qrcode.encoder.Encoder
import kotlin.math.min

@Composable
fun QrCode(
    content: String,
    modifier: Modifier = Modifier,
    logo: @Composable (() -> Unit)? = { AppLogoMonochrome() },
    backgroundColor: Color = Color.Transparent,
    foregroundBrush: Brush = MaterialTheme.colorScheme.primaryGradient
) {
    val encodedData = remember(key1 = content) {
        Encoder.encode(
            content,
            ErrorCorrectionLevel.H,
            mapOf(
                EncodeHintType.CHARACTER_SET to "UTF-8",
                EncodeHintType.MARGIN to 4,
                EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H,
            )
        ).matrix
    }

    Box(
        modifier = modifier
            .defaultMinSize(minWidth = 300.dp)
            .aspectRatio(ratio = 1.0F)
            .background(color = backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            encodedData?.let { matrix ->
                val gridSize = matrix.width

                // --- QR square region inside the canvas ---
                val qrSize = size.minDimension
                val originX = (size.width - qrSize) / 2F
                val originY = (size.height - qrSize) / 2F

                val step = qrSize / gridSize
                val overlap = step * 0.06F

                val center = Offset(
                    x = originX + qrSize / 2F,
                    y = originY + qrSize / 2F
                )
                val logoRadius = qrSize * LOGO_HOLE_RADIUS_FRACTION
                val logoRadiusSq = logoRadius * logoRadius

                fun isInLogoHole(x: Int, y: Int): Boolean {
                    val cx = originX + (x + 0.5f) * step
                    val cy = originY + (y + 0.5f) * step
                    val dx = cx - center.x
                    val dy = cy - center.y
                    return dx * dx + dy * dy <= logoRadiusSq
                }

                fun hasModule(x: Int, y: Int): Boolean {
                    if (x !in 0 until gridSize || y !in 0 until gridSize) return false
                    if (isInLogoHole(x, y)) return false
                    return matrix.isOn(x, y)
                }

                for (x in 0 until gridSize) {
                    for (y in 0 until gridSize) {
                        if (isFinderCell(x, y, gridSize)) {
                            continue
                        }

                        if (isInLogoHole(x, y)) {
                            continue
                        }

                        if (!matrix.isOn(x, y)) {
                            continue
                        }

                        val left = originX + x * step - overlap
                        val top = originY + y * step - overlap
                        val right = originX + (x + 1) * step + overlap
                        val bottom = originY + (y + 1) * step + overlap

                        val cellWidth = right - left
                        val cellHeight = bottom - top
                        val radius = min(cellWidth, cellHeight) * 0.4f

                        val up = hasModule(x, y - 1)
                        val down = hasModule(x, y + 1)
                        val leftN = hasModule(x - 1, y)
                        val rightN = hasModule(x + 1, y)

                        val roundTopLeft = !up && !leftN
                        val roundTopRight = !up && !rightN
                        val roundBottomLeft = !down && !leftN
                        val roundBottomRight = !down && !rightN

                        drawRoundedModule(
                            left = left,
                            top = top,
                            right = right,
                            bottom = bottom,
                            radius = radius,
                            roundTopLeft = roundTopLeft,
                            roundTopRight = roundTopRight,
                            roundBottomLeft = roundBottomLeft,
                            roundBottomRight = roundBottomRight,
                            brush = foregroundBrush
                        )
                    }
                }

                drawFinderSquares(
                    cellSize = step,
                    originX = originX,
                    originY = originY,
                    qrSize = qrSize,
                    foregroundColor = foregroundBrush
                )
            }
        }

        Box(modifier = Modifier.requiredSize(size = 48.dp)) {
            logo?.invoke()
        }
    }
}

@Preview
@Composable
private fun QrCodePreview() {
    AppTheme {
        QrCode(
            content = "0x71C7656EC7ab88b098defB751B7401B5f6d8976F"
        )
    }
}

private const val FINDER_SQUARE_DOT_SIZE: Int = 7
private const val FINDER_BORDER_THICKNESS_IN_CELLS = 1.0F
private const val LOGO_HOLE_RADIUS_FRACTION: Float = 0.12F

private fun ByteMatrix.isOn(x: Int, y: Int): Boolean {
    return this.get(x, y).toInt() != 0
}

internal fun isFinderCell(x: Int, y: Int, gridSize: Int): Boolean {
    return (x < FINDER_SQUARE_DOT_SIZE && y < FINDER_SQUARE_DOT_SIZE) ||
            (x < FINDER_SQUARE_DOT_SIZE && y > gridSize - 1 - FINDER_SQUARE_DOT_SIZE) ||
            (x > gridSize - 1 - FINDER_SQUARE_DOT_SIZE && y < FINDER_SQUARE_DOT_SIZE)
}

private fun DrawScope.drawRoundedModule(
    left: Float,
    top: Float,
    right: Float,
    bottom: Float,
    radius: Float,
    roundTopLeft: Boolean,
    roundTopRight: Boolean,
    roundBottomLeft: Boolean,
    roundBottomRight: Boolean,
    brush: Brush
) {
    val w = right - left
    val h = bottom - top
    val r = min(a = radius, b = min(a = w, b = h) / 2.0F)

    val path = Path().apply {
        moveTo(x = left + if (roundTopLeft) r else 0.0F, y = top)

        // Top edge → top-right corner
        lineTo(right - if (roundTopRight) r else 0.0F, top)
        if (roundTopRight) {
            arcTo(
                rect = Rect(
                    left = right - 2.0F * r,
                    top = top,
                    right = right,
                    bottom = top + 2.0F * r
                ),
                startAngleDegrees = -90f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
        }

        lineTo(x = right, y = bottom - if (roundBottomRight) r else 0.0F)
        if (roundBottomRight) {
            arcTo(
                rect = Rect(
                    left = right - 2.0F * r,
                    top = bottom - 2.0F * r,
                    right = right,
                    bottom = bottom
                ),
                startAngleDegrees = 0.0f,
                sweepAngleDegrees = 90.0f,
                forceMoveTo = false
            )
        }

        lineTo(x = left + if (roundBottomLeft) r else 0.0F, y = bottom)
        if (roundBottomLeft) {
            arcTo(
                rect = Rect(
                    left = left,
                    top = bottom - 2.0F * r,
                    right = left + 2.0F * r,
                    bottom = bottom
                ),
                startAngleDegrees = 90f,
                sweepAngleDegrees = 90f,
                forceMoveTo = false
            )
        }

        lineTo(x = left, y = top + if (roundTopLeft) r else 0.0F)
        if (roundTopLeft) {
            arcTo(
                rect = Rect(
                    left = left,
                    top = top,
                    right = left + 2.0F * r,
                    bottom = top + 2.0F * r
                ),
                startAngleDegrees = 180.0F,
                sweepAngleDegrees = 90.0F,
                forceMoveTo = false
            )
        }

        close()
    }

    drawPath(path = path, brush = brush)
}

internal fun DrawScope.drawFinderSquares(
    cellSize: Float,
    originX: Float,
    originY: Float,
    qrSize: Float,
    foregroundColor: Brush
) {
    val squareSizePx = FINDER_SQUARE_DOT_SIZE * cellSize

    drawFinderSquare(
        topLeft = Offset(originX, originY),
        sizePx = squareSizePx,
        cellSize = cellSize,
        foregroundColor = foregroundColor
    )

    drawFinderSquare(
        topLeft = Offset(originX + qrSize - squareSizePx, originY),
        sizePx = squareSizePx,
        cellSize = cellSize,
        foregroundColor = foregroundColor,
    )

    drawFinderSquare(
        topLeft = Offset(originX, originY + qrSize - squareSizePx),
        sizePx = squareSizePx,
        cellSize = cellSize,
        foregroundColor = foregroundColor
    )
}

private fun DrawScope.drawFinderSquare(
    topLeft: Offset,
    sizePx: Float,
    cellSize: Float,
    foregroundColor: Brush,
) {
    val borderPx = cellSize * FINDER_BORDER_THICKNESS_IN_CELLS
    val cornerRadius = cellSize * 1.5F

    val outerRect = Rect(
        left = topLeft.x,
        top = topLeft.y,
        right = topLeft.x + sizePx,
        bottom = topLeft.y + sizePx
    )

    val innerTopLeft = topLeft + Offset(x = borderPx, y = borderPx)
    val innerSize = 5f * cellSize

    val innerRect = Rect(
        left = innerTopLeft.x,
        top = innerTopLeft.y,
        right = innerTopLeft.x + innerSize,
        bottom = innerTopLeft.y + innerSize
    )

    // --- Gradient donut (ring only) ---
    val ringPath = Path().apply {
        fillType = PathFillType.EvenOdd
        addRoundRect(
            RoundRect(
                rect = outerRect,
                cornerRadius = CornerRadius(cornerRadius)
            )
        )
        addRoundRect(
            RoundRect(
                rect = innerRect,
                cornerRadius = CornerRadius(cornerRadius)
            )
        )
    }

    // Paint only the ring, inner remains untouched (transparent)
    drawPath(path = ringPath, brush = foregroundColor)

    // Inner 3×3 hexagon “eye” with the same gradient
    val logoTopLeft = innerTopLeft + Offset(x = cellSize, y = cellSize)
    val logoSize = Size(width = 3.0F * cellSize, height = 3.0F * cellSize)

    drawEthoraHexagon(
        topLeft = logoTopLeft,
        size = logoSize,
        color = foregroundColor
    )
}