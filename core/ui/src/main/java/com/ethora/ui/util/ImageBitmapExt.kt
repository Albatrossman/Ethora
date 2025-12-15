package com.ethora.ui.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

fun ImageBitmap.share(
    context: Context,
    text: String,
    fileName: String = "shared_receive_card.png"
) {
    val cacheDir = File(context.cacheDir, "images").apply { mkdirs() }
    val imageFile = File(cacheDir, fileName)

    FileOutputStream(imageFile).use { out ->
         this.asAndroidBitmap().compress(
             Bitmap.CompressFormat.PNG,
             100,
             out
         )
    }

    val uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        imageFile
    )

    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "image/png"
        putExtra(Intent.EXTRA_STREAM, uri)
        putExtra(Intent.EXTRA_TEXT, text)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    context.startActivity(Intent.createChooser(shareIntent, null))
}