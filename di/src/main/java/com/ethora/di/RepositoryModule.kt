package com.ethora.di

import com.ethora.data.repo.AuthRepositoryImpl
import com.ethora.data.repo.AssetRepositoryImpl
import com.ethora.data.repo.BalanceRepositoryImpl
import com.ethora.data.repo.MarketRepositoryImpl
import com.ethora.data.repo.WalletRepositoryImpl
import com.ethora.domain.repo.AuthRepository
import com.ethora.domain.repo.AssetRepository
import com.ethora.domain.repo.BalanceRepository
import com.ethora.domain.repo.MarketRepository
import com.ethora.domain.repo.WalletRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindWalletRepository(impl: WalletRepositoryImpl): WalletRepository

    @Binds
    @Singleton
    abstract fun bindCryptoRepository(impl: AssetRepositoryImpl): AssetRepository

    @Binds
    @Singleton
    abstract fun bindBalanceRepository(impl: BalanceRepositoryImpl): BalanceRepository

    @Binds
    @Singleton
    abstract fun bindMarketRepository(impl: MarketRepositoryImpl): MarketRepository

}