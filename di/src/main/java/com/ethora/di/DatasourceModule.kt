package com.ethora.di

import com.ethora.data.repo.source.AssetLocalDatasource
import com.ethora.data.repo.source.AssetLocalDatasourceImpl
import com.ethora.data.repo.source.AuthLocalDatasource
import com.ethora.data.repo.source.AuthLocalDatasourceImpl
import com.ethora.data.repo.source.BalanceLocalDatasource
import com.ethora.data.repo.source.BalanceLocalDatasourceImpl
import com.ethora.data.repo.source.BalanceRemoteDatasource
import com.ethora.data.repo.source.BalanceRemoteDatasourceImpl
import com.ethora.data.repo.source.MarketLocalDatasource
import com.ethora.data.repo.source.MarketLocalDatasourceImpl
import com.ethora.data.repo.source.MarketRemoteDatasource
import com.ethora.data.repo.source.MarketRemoteDatasourceImpl
import com.ethora.data.repo.source.WalletLocalDatasource
import com.ethora.data.repo.source.WalletLocalDatasourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DatasourceModule {

    @Binds
    @Singleton
    abstract fun bindAuthLocalDatasource(impl: AuthLocalDatasourceImpl): AuthLocalDatasource

    @Binds
    @Singleton
    abstract fun bindWalletLocalDatasource(impl: WalletLocalDatasourceImpl): WalletLocalDatasource

    @Binds
    @Singleton
    abstract fun bindCryptoLocalDatasource(impl: AssetLocalDatasourceImpl): AssetLocalDatasource

    @Binds
    @Singleton
    abstract fun bindBalanceLocalDatasource(impl: BalanceLocalDatasourceImpl): BalanceLocalDatasource

    @Binds
    @Singleton
    abstract fun bindBalanceRemoteDatasource(impl: BalanceRemoteDatasourceImpl): BalanceRemoteDatasource

    @Binds
    @Singleton
    abstract fun bindMarketLocalDatasource(impl: MarketLocalDatasourceImpl): MarketLocalDatasource

    @Binds
    @Singleton
    abstract fun bindMarketRemoteDatasource(impl: MarketRemoteDatasourceImpl): MarketRemoteDatasource

}