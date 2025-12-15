package com.ethora.data.repo.source

import com.ethora.common.logger.Log
import com.ethora.data.service.preferences.WalletPreferencesManager
import com.ethora.data.service.wallet.WalletManager
import com.ethora.data.util.WalletSealer
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.WalletInfo
import com.ethora.domain.util.session.Session
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class WalletLocalDatasourceImpl @Inject constructor(
    private val session: Session,
    private val walletSealer: WalletSealer,
    private val walletManager: WalletManager,
    private val walletPreferencesManager: WalletPreferencesManager
) : WalletLocalDatasource {

    override suspend fun createWallet(alias: String) {
        if (!session.isActive.value) {
            Log.e(message = "Session is not active")
            return
        }

        val mnemonic = walletManager.create()
        val secret = walletSealer.seal(dek = session.peek(), alias = alias, secret = mnemonic)

        walletPreferencesManager.save(
            wallet = WalletInfo(
                alias = Alias.from(value = alias),
                mnemonic = secret
            )
        )
    }

    override suspend fun importWallet(alias: String, mnemonic: String) {
        if (!session.isActive.value) {
            Log.e(message = "Session is not active")
            return
        }

        val result = walletManager.import(mnemonic = mnemonic)
        val secret = walletSealer.seal(dek = session.peek(), alias = alias, secret = result)

        walletPreferencesManager.save(
            wallet = WalletInfo(
                alias = Alias.from(value = alias),
                mnemonic = secret
            )
        )
    }

    override suspend fun getWalletAliases(): Flow<List<Alias>> {
        return walletPreferencesManager.getAliases()
    }

    override suspend fun getWalletAddress(alias: Alias, asset: Asset): String {
        val wallet = walletPreferencesManager.get(alias).firstOrNull()
            ?: error("Wallet not found for alias: $alias")

        val mnemonic = walletSealer.unseal(
            dek = session.peek(),
            alias = alias.value,
            ciphertext = wallet.mnemonic
        )

        return walletManager.getAddress(
            chain = asset.chain,
            mnemonic = mnemonic
        )
    }

    override suspend fun getWallet(alias: Alias): Flow<WalletInfo?> {
        return walletPreferencesManager.get(alias = alias)
    }

    override suspend fun deleteWallet(alias: Alias?) {
        return walletPreferencesManager.clear(alias = alias)
    }

}