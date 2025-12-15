package com.ethora.common.exception

sealed class Resource<out T> {

    data class Failure(val exception: DomainException) : Resource<Nothing>()

    data class Success<out T>(val data: T) : Resource<T>()

    fun exceptionOrNull(): Throwable? {
        return when (this) {
            is Failure -> exception
            else -> null
        }
    }

    override fun toString(): String {
        return when (this) {
            is Failure -> "Failure($exception)"
            is Success -> "Success($data)"
        }
    }

}

inline fun <R, T : R> Resource<T>.getOrElse(onFailure: (DomainException) -> R): R {
    return when (this) {
        is Resource.Success -> data
        is Resource.Failure -> onFailure(exception)
    }
}

fun <R, T : R> Resource<T>.getOrDefault(defaultData: R): R {
    return when (this) {
        is Resource.Success -> data
        is Resource.Failure -> defaultData
    }
}

inline fun <R, T> Resource<T>.map(transform: (T) -> R): Resource<R> {
    return when (this) {
        is Resource.Success -> Resource.Success(transform(data))
        is Resource.Failure -> this
    }
}

inline fun <T> Resource<T>.onFailure(action: (DomainException) -> Unit): Resource<T> {
    return this.also { if (this is Resource.Failure) action(exception) }
}

inline fun <T> Resource<T>.onSuccess(action: (T) -> Unit): Resource<T> {
    return this.also { if (this is Resource.Success) action(data) }
}