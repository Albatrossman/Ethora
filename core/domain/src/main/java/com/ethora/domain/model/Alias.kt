package com.ethora.domain.model

import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class Alias(val value: String) {

    override fun toString(): String {
        return this.value
    }

    companion object {

        fun from(value: String): Alias {
            return Alias(value = value)
        }

    }

}