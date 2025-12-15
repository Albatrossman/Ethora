package com.ethora.domain.util.session

import com.ethora.domain.util.wipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

class DefaultSession @Inject constructor() : Session {

    private var key: ByteArray? = null
        set(value) {
            field?.wipe()
            field = value
            _isActive.update { value != null }
        }

    private val _isActive = MutableStateFlow(value = key != null)
    override val isActive: StateFlow<Boolean> = _isActive

    override fun peek(): ByteArray {
        return key ?: error(message = "Session closed")
    }

    override fun open(dek: ByteArray) {
        key = dek
    }

    override fun close() {
        key?.wipe()
        key = null
    }

}