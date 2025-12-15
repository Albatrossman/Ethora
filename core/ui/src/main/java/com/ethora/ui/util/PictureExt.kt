package com.ethora.ui.util

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Picture
import androidx.core.graphics.createBitmap

fun Picture.toBitmap(): Bitmap {
    val bitmap = createBitmap(
        width = width.coerceAtLeast(minimumValue = 1),
        height = height.coerceAtLeast(minimumValue = 1)
    )
    val canvas = Canvas(bitmap)

    canvas.drawPicture(this)
    return bitmap
}