package com.ethora.common.exception

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.IOException
import java.nio.channels.UnresolvedAddressException

sealed class DomainException(
    message: String? = null,
    cause: Throwable? = null
) : Throwable() {

    data object Unknown : DomainException(message = "Unknown error") {

        private fun readResolve(): Any = Unknown

    }

    data object Connection : DomainException(message = "Connection error") {

        private fun readResolve(): Any = Connection

    }

    data object Timeout : DomainException(message = "Timeout error") {

        private fun readResolve(): Any = Timeout

    }

    sealed class Server(val code: Int, val description: String?) : DomainException() {

        class Unauthorized(code: Int = 401, description: String?) : Server(code = code, description = description)

        class Forbidden(code: Int = 403, description: String?) : Server(code = code, description = description)

        class Dynamic(code: Int, description: String?) : Server(code = code, description = description)

    }

    suspend fun Throwable.toDomainException(): DomainException = when (this) {
        is TimeoutCancellationException -> Timeout
        is UnresolvedAddressException -> Connection
        is IOException -> Connection
        is RedirectResponseException -> this.toServerDomainException()
        is ClientRequestException -> this.toServerDomainException()
        is ServerResponseException -> this.toServerDomainException()
        is ResponseException -> this.toServerDomainException()
        is DomainException -> this
        else -> Unknown
    }

    private suspend fun ResponseException.toServerDomainException(): DomainException {
        val statusCode = response.status.value
        val body = response.bodyAsText()
        val message = parseMessageFromBody(body) ?: "HTTP error $statusCode"

        return when (statusCode) {
            401 -> Server.Unauthorized(code = statusCode, description = message)
            403 -> Server.Forbidden(code = statusCode, description = message)
            else -> Server.Dynamic(code = statusCode, description = message)
        }
    }

    private fun parseMessageFromBody(body: String): String? = try {
        val json = Json.parseToJsonElement(string = body) as? JsonObject
        json?.get("message")?.jsonPrimitive?.content
    } catch (_: Exception) {
        null
    }

}