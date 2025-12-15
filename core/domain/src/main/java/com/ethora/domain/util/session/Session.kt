package com.ethora.domain.util.session

import kotlinx.coroutines.flow.StateFlow

interface Session {

    val isActive: StateFlow<Boolean>

    fun peek(): ByteArray

    fun open(dek: ByteArray)

    fun close()

}