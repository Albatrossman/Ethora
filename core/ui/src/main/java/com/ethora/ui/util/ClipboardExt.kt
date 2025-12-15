package com.ethora.ui.util

import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.Clipboard
import com.ethora.common.logger.Log

suspend fun Clipboard.getLastContent(): String? {
    val clipEntry: ClipEntry = this.getClipEntry() ?: return null

    return try {
        val clipData = clipEntry.clipData
        val itemCount = clipData.itemCount

        for (i in 0 until itemCount) {
            val item = clipData.getItemAt(i)
            val text = item?.text

            if (!text.isNullOrEmpty()) {
                return text.toString()
            }
        }

        null
    } catch (exception: Exception) {
        Log.e(message = "Failed to get text from clipboard", throwable = exception)
        null
    }
}