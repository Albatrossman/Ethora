package com.ethora.common.exception

import com.ethora.common.logger.Log
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import com.ethora.common.exception.DomainException.Connection.toDomainException
import kotlin.coroutines.cancellation.CancellationException

interface Repository {

    suspend fun <R> catching(block: suspend () -> R): Resource<R> {
        val tag = this::class.simpleName ?: "Repository"

        return runCatching { block() }.fold(
            onSuccess = {
                Log.tag(tag = tag).i(message = "Success: $it")
                Resource.Success(data = it)
            },
            onFailure = { throwable ->
                if (throwable is CancellationException) throw throwable
                Log.tag(tag = tag).e(message = "Error: $throwable")
                Resource.Failure(exception = throwable.toDomainException())
            }
        )
    }

    fun <R> Flow<R>.asResourceFlow(): Flow<Resource<R>> = flow {
        val tag = this@Repository::class.simpleName ?: "RepositoryFlow"

        try {
            collect { value ->
                Log.tag(tag = tag).i(message = "Flow value: $value")
                emit(value = Resource.Success(data = value))
            }
        } catch (throwable: Throwable) {
            if (throwable is CancellationException) throw throwable
            Log.tag(tag = tag).e(message = "Flow error: $throwable")
            emit(value = Resource.Failure(exception = throwable.toDomainException()))
        }
    }

}