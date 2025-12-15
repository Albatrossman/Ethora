package com.ethora.dashboard

sealed interface ReceiveScreenEvent {

    data object OnBackClick : ReceiveScreenEvent

}