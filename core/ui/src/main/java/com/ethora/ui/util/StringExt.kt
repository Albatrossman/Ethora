package com.ethora.ui.util

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import com.ethora.common.logger.Log
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

internal fun String.toQrCode(
    size: Int = 512,
    colors: IntArray? = intArrayOf(
        0xFF6D28D9.toInt(),
        0xFF3B82F6.toInt(),
        0xFF06B6D4.toInt()
    ),
    gapFraction: Float = 0.10f // 0f = solid grid, 0.05–0.15f = visible circles
): Bitmap? {
    return try {
        val hints = mapOf(
            EncodeHintType.MARGIN to 1,
            EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H
        )

        val matrix = QRCodeWriter().encode(
            this,
            BarcodeFormat.QR_CODE,
            size,
            size,
            hints
        )

        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Background
        canvas.drawColor(Color.WHITE)

        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            isFilterBitmap = true
            style = Paint.Style.FILL

            if (colors != null && colors.size >= 2) {
                shader = LinearGradient(
                    0f,
                    0f,
                    size.toFloat(),
                    size.toFloat(),
                    colors,
                    null,
                    Shader.TileMode.CLAMP
                )
            } else {
                color = Color.BLACK
            }
        }

        val moduleSize = size.toFloat() / matrix.width

        // small white gap between cells to reveal round shapes
        val gap = moduleSize * gapFraction
        val dotSize = moduleSize - 2f * gap
        val radius = dotSize / 2f  // fully rounded (circle in a square cell)

        for (x in 0 until matrix.width) {
            for (y in 0 until matrix.height) {
                if (matrix[x, y]) {
                    val left = x * moduleSize + gap
                    val top = y * moduleSize + gap
                    val right = left + dotSize
                    val bottom = top + dotSize

                    // This is effectively a circle because radius = half of side
                    canvas.drawRoundRect(
                        left,
                        top,
                        right,
                        bottom,
                        radius,
                        radius,
                        paint
                    )
                }
            }
        }

        bitmap
    } catch (e: Exception) {
        Log.e( "Error generating QR code", e)
        null
    }
}
