package com.ethora.data.service.wallet

import com.ethora.common.logger.Log
import com.ethora.data.mapper.wallet
import com.ethora.domain.model.Chain
import wallet.core.jni.HDWallet
import wallet.core.jni.Mnemonic

class WalletManagerImpl : WalletManager {

    init {
        System.loadLibrary("TrustWalletCore")
    }

    override fun create(): String {
        return HDWallet(STRENGTH, PASSPHRASE).mnemonic()
    }

    override fun import(mnemonic: String): String {
        if (!Mnemonic.isValid(mnemonic)) {
            Log.e(message = "Mnemonic($mnemonic) is invalid")
            throw IllegalArgumentException("Mnemonic($mnemonic) is invalid")
        }

        return HDWallet(mnemonic, PASSPHRASE).mnemonic()
    }

    override fun getAddress(mnemonic: String, chain: Chain): String {
        require(value = chain == Chain.ETHEREUM) {
            "Only Ethereum is supported in this version. Requested chain: $chain"
        }

        val wallet = HDWallet(mnemonic, PASSPHRASE)
        return wallet.getAddressForCoin(chain.wallet())
    }

    private companion object {

        private const val STRENGTH: Int = 128
        private const val PASSPHRASE: String = ""

    }


}