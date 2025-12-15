package com.ethora.common.logger

internal class NoOpLogger : Logger {

    override fun log(
        level: LogLevel,
        tag: String?,
        message: String?,
        throwable: Throwable?,
        fields: Array<out Pair<String, Any?>>
    ) = Unit

}