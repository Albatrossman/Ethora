package com.ethora.data.service.wallet

import com.ethora.domain.model.Chain

interface WalletManager {

    fun create(): String

    fun import(mnemonic: String): String

    fun getAddress(mnemonic: String, chain: Chain): String

}