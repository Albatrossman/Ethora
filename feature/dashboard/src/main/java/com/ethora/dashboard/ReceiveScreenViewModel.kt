package com.ethora.dashboard

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ReceiveScreenViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(value = ReceiveScreenState())
    internal val state = _state.asStateFlow()

}