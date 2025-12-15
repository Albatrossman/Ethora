package com.ethora.di

import com.ethora.data.service.preferences.CryptoPreferencesManager
import com.ethora.data.service.preferences.CryptoPreferencesManagerImpl
import com.ethora.data.service.preferences.BalancePreferencesManager
import com.ethora.data.service.preferences.BalancePreferencesManagerImpl
import com.ethora.data.service.preferences.DekPreferencesManager
import com.ethora.data.service.preferences.DekPreferencesManagerImpl
import com.ethora.data.service.preferences.MarketDataPreferencesManager
import com.ethora.data.service.preferences.MarketDataPreferencesManagerImpl
import com.ethora.data.service.preferences.PasscodePreferencesManager
import com.ethora.data.service.preferences.PasscodePreferencesManagerImpl
import com.ethora.data.service.preferences.WalletPreferencesManager
import com.ethora.data.service.preferences.WalletPreferencesManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class PreferencesModule {

    @Binds
    @Singleton
    abstract fun provideDekPreferencesManager(impl: DekPreferencesManagerImpl): DekPreferencesManager

    @Binds
    @Singleton
    abstract fun providePasscodePreferencesManager(impl: PasscodePreferencesManagerImpl): PasscodePreferencesManager

    @Binds
    @Singleton
    abstract fun provideWalletPreferencesManager(impl: WalletPreferencesManagerImpl): WalletPreferencesManager

    @Binds
    @Singleton
    abstract fun provideCryptoPreferencesManager(impl: CryptoPreferencesManagerImpl): CryptoPreferencesManager

    @Binds
    @Singleton
    abstract fun provideBalancePreferencesManager(impl: BalancePreferencesManagerImpl): BalancePreferencesManager

    @Binds
    @Singleton
    abstract fun provideMarketDataPreferencesManager(impl: MarketDataPreferencesManagerImpl): MarketDataPreferencesManager

}