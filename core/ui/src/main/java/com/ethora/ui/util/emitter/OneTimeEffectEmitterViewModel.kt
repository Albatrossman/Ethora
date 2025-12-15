package com.ethora.ui.util.emitter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

open class OneTimeEffectEmitterViewModel<T> : ViewModel(), OneTimeEffectEmitter<T> {

    private val channel: Channel<T> = Channel(capacity = Channel.BUFFERED)
    override val events: Flow<T> = channel.receiveAsFlow()

    override fun T.emit() {
        viewModelScope.launch {
            channel.send(element = this@emit)
        }
    }

}