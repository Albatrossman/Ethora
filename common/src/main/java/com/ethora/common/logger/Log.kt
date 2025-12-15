package com.ethora.common.logger

object Log {

    const val DEFAULT_TAG: String = "Ethora"

    @Volatile
    private var delegate: Logger = NoOpLogger()

    fun init(logger: Logger) {
        delegate = logger
    }

    fun i(message: String) {
        tag(tag = DEFAULT_TAG).i(message = message)
    }

    fun i(message: String, throwable: Throwable) {
        tag(tag = DEFAULT_TAG).i(message = message, throwable = throwable)
    }

    fun i(message: String, vararg fields: Pair<String, Any?>) {
        tag(tag = DEFAULT_TAG).i(message = message, fields = fields)
    }

    fun d(message: String) {
        tag(tag = DEFAULT_TAG).d(message = message)
    }

    fun d(message: String, throwable: Throwable) {
        tag(tag = DEFAULT_TAG).d(message = message, throwable = throwable)
    }

    fun d(message: String, vararg fields: Pair<String, Any?>) {
        tag(tag = DEFAULT_TAG).d(message = message, fields = fields)
    }

    fun v(message: String) {
        tag(tag = DEFAULT_TAG).v(message = message)
    }

    fun v(message: String, throwable: Throwable) {
        tag(tag = DEFAULT_TAG).v(message = message, throwable = throwable)
    }

    fun v(message: String, vararg fields: Pair<String, Any?>) {
        tag(tag = DEFAULT_TAG).v(message = message, fields = fields)
    }

    fun w(message: String) {
        tag(tag = DEFAULT_TAG).w(message = message)
    }

    fun w(message: String, throwable: Throwable) {
        tag(tag = DEFAULT_TAG).w(message = message, throwable = throwable)
    }

    fun w(message: String, vararg fields: Pair<String, Any?>) {
        tag(tag = DEFAULT_TAG).w(message = message, fields = fields)
    }

    fun e(message: String) {
        tag(tag = DEFAULT_TAG).e(message = message)
    }

    fun e(message: String, throwable: Throwable) {
        tag(tag = DEFAULT_TAG).e(message = message, throwable = throwable)
    }

    fun e(message: String, vararg fields: Pair<String, Any?>) {
        tag(tag = DEFAULT_TAG).e(message = message, fields = fields)
    }

    fun tag(tag: String): Tagged {
        return Tagged(logger = delegate, tag = tag)
    }

    class Tagged internal constructor(val logger: Logger, val tag: String) {

        fun i(message: String) {
            log(level = LogLevel.INFO, message = message)
        }

        fun i(message: String, throwable: Throwable) {
            log(level = LogLevel.INFO, message = message, throwable = throwable)
        }

        fun i(message: String, vararg fields: Pair<String, Any?>) {
            log(level = LogLevel.INFO, message = message, fields = fields)
        }

        fun d(message: String) {
            log(level = LogLevel.DEBUG, message = message)
        }

        fun d(message: String, throwable: Throwable) {
            log(level = LogLevel.DEBUG, message = message, throwable = throwable)
        }

        fun d(message: String, vararg fields: Pair<String, Any?>) {
            log(level = LogLevel.DEBUG, message = message, fields = fields)
        }

        fun v(message: String) {
            log(level = LogLevel.VERBOSE, message = message)
        }

        fun v(message: String, throwable: Throwable) {
            log(level = LogLevel.VERBOSE, message = message, throwable = throwable)
        }

        fun v(message: String, vararg fields: Pair<String, Any?>) {
            log(level = LogLevel.VERBOSE, message = message, fields = fields)
        }

        fun w(message: String) {
            log(level = LogLevel.WARN, message = message)
        }

        fun w(message: String, throwable: Throwable) {
            log(level = LogLevel.WARN, message = message, throwable = throwable)
        }

        fun w(message: String, vararg fields: Pair<String, Any?>) {
            log(level = LogLevel.WARN, message = message, fields = fields)
        }

        fun e(message: String) {
            log(level = LogLevel.ERROR, message = message)
        }

        fun e(message: String, throwable: Throwable) {
            log(level = LogLevel.ERROR, message = message, throwable = throwable)
        }

        fun e(message: String, vararg fields: Pair<String, Any?>) {
            log(level = LogLevel.ERROR, message = message, fields = fields)
        }

        private fun log(
            level: LogLevel,
            message: String?,
            throwable: Throwable? = null,
            fields: Array<out Pair<String, Any?>> = emptyArray()
        ) {
            if (logger.loggable(level = level, tag = tag)) {
                logger.log(
                    level = level,
                    tag = tag,
                    message = message,
                    throwable = throwable,
                    fields = fields
                )
            }
        }

    }

}