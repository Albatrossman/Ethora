package com.ethora.wallet

internal interface CreateWalletScreenEvent {

    data class OnCreateClick(val name: String) : CreateWalletScreenEvent

}