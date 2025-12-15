package com.ethora.domain.usecase.balance

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Alias
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.repo.BalanceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBalancesUseCase @Inject constructor(private val repository: BalanceRepository) {

    operator fun invoke(alias: Alias = Alias.from(value = "imported")): Flow<Resource<List<AssetBalance>>> {
        return repository.getBalances(alias = alias)
    }

}