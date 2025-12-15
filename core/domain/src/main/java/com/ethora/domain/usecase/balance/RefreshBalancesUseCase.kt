package com.ethora.domain.usecase.balance

import com.ethora.common.exception.Resource
import com.ethora.common.exception.getOrElse
import com.ethora.common.logger.Log
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.repo.BalanceRepository
import com.ethora.domain.repo.WalletRepository
import com.ethora.domain.usecase.asset.GetEnabledAssetsUseCase
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class RefreshBalancesUseCase @Inject constructor(
    private val walletRepository: WalletRepository,
    private val balanceRepository: BalanceRepository,
    private val getEnabledAssetsUseCase: GetEnabledAssetsUseCase,
) {

    suspend operator fun invoke(alias: Alias = Alias.from(value = "imported")): Resource<Unit> {
        val assets: List<Asset> = when (val assetsResource = getEnabledAssetsUseCase().first()) {
            is Resource.Success -> assetsResource.data
            is Resource.Failure -> return Resource.Failure(exception = assetsResource.exception)
        }

        if (assets.isEmpty()) {
            return Resource.Success(data = Unit)
        }

        val balances = mutableListOf<AssetBalance>()

        loop@ for (crypto in assets) {
            val addressResult = walletRepository.getWalletsAddress(
                alias = alias,
                asset = crypto
            )

            val address = addressResult.getOrElse {
                Log.e(message = "Failed to get address for $crypto", throwable = it)
                continue@loop
            }

            when (val res = balanceRepository.getBalance(address = address, asset = crypto)) {
                is Resource.Success -> balances += res.data
                is Resource.Failure -> {
                    Log.e(message = "Failed to get balance for $crypto", throwable = res.exception)
                    continue
                }
            }
        }

        return when (val saveRes = balanceRepository.saveBalances(alias = alias, balances = balances)) {
            is Resource.Success -> Resource.Success(data = Unit)
            is Resource.Failure -> saveRes
        }
    }

}