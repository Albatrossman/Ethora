package com.ethora.wallet.util

import android.util.Log
import com.ethora.common.logger.LogLevel
import com.ethora.common.logger.Logger
import timber.log.Timber

class TimberLogger : Logger {

    override fun log(
        level: LogLevel,
        tag: String?,
        message: String?,
        throwable: Throwable?,
        fields: Array<out Pair<String, Any?>>
    ) {
        if (!loggable(level = level, tag = tag)) {
            return
        }

        val body = buildString {
            if (!message.isNullOrEmpty()) {
                append(message)
            }

            if (fields.isNotEmpty()) {
                if (isNotEmpty()) {
                    append(" | ")
                }

                fields.joinTo(buffer = this) { (k, v) -> "$k=$v" }
            }
        }

        Timber.Forest.apply { if (!tag.isNullOrBlank()) this.tag(tag = tag) }.log(
            priority = level.priority,
            t = throwable,
            message = body
        )
    }

    private val LogLevel.priority: Int
        get() = when (this) {
            LogLevel.VERBOSE -> Log.VERBOSE
            LogLevel.DEBUG   -> Log.DEBUG
            LogLevel.INFO    -> Log.INFO
            LogLevel.WARN    -> Log.WARN
            LogLevel.ERROR   -> Log.ERROR
        }

}