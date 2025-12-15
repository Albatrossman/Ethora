package com.ethora.wallet

sealed interface ImportWalletScreenEvent {

    class OnImportClick(val alias: String, val mnemonic: String): ImportWalletScreenEvent

}