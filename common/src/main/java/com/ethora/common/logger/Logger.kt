package com.ethora.common.logger

interface Logger {

    fun loggable(level: LogLevel, tag: String?): Boolean = true

    fun log(
        level: LogLevel,
        tag: String?,
        message: String? = null,
        throwable: Throwable? = null,
        fields: Array<out Pair<String, Any?>> = emptyArray()
    )

}