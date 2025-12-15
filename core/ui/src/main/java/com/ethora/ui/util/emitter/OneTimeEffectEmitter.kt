package com.ethora.ui.util.emitter

import kotlinx.coroutines.flow.Flow

interface OneTimeEffectEmitter<T> {

    val events: Flow<T>

    fun T.emit()

}