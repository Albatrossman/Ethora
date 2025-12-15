package com.ethora.di

import android.content.Context
import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.data.service.wallet.WalletManager
import com.ethora.data.service.wallet.WalletManagerImpl
import com.ethora.data.util.WalletSealer
import com.ethora.data.util.WalletSealerImpl
import com.ethora.data.util.crypto.BiometricCryptoHelper
import com.ethora.data.util.crypto.BiometricCryptoHelperImpl
import com.ethora.data.util.key.KeyManager
import com.ethora.data.util.key.KeyManagerImpl
import com.ethora.data.util.crypto.CryptoHelper
import com.ethora.data.util.crypto.CryptoHelperImpl
import com.ethora.data.util.crypto.RawCryptoHelper
import com.ethora.data.util.crypto.RawCryptoHelperImpl
import com.ethora.data.util.dek.DekManager
import com.ethora.data.util.dek.DekManagerImpl
import com.ethora.data.util.passcode.PasscodeHelper
import com.ethora.data.util.passcode.PasscodeHelperImpl
import com.ethora.domain.util.session.DefaultSession
import com.ethora.domain.util.session.Session
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.security.SecureRandom
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CryptoModule {

    @Provides
    @Singleton
    fun provideKeyManager(@ApplicationContext context: Context): KeyManager {
        return KeyManagerImpl(context = context)
    }

    @Provides
    @Singleton
    fun provideCryptoHelper(
        @ApplicationContext context: Context,
        dispatchers: DispatcherProvider
    ): CryptoHelper {
        return CryptoHelperImpl(
            context = context,
            keyAlias = "passcode",
            dispatchers = dispatchers
        )
    }

    @Provides
    @Singleton
    fun provideBiometricCryptoHelper(
        keyManager: KeyManager,
        dispatchers: DispatcherProvider
    ): BiometricCryptoHelper {
        return BiometricCryptoHelperImpl(
            keyManager = keyManager,
            dispatchers = dispatchers
        )
    }

    @Provides
    @Singleton
    fun provideRawCryptoHelper(dispatchers: DispatcherProvider): RawCryptoHelper {
        return RawCryptoHelperImpl(dispatchers = dispatchers, secureRandom = SecureRandom())
    }

    @Provides
    @Singleton
    fun providePasscodeHelper(dispatchers: DispatcherProvider): PasscodeHelper {
        return PasscodeHelperImpl(dispatchers = dispatchers, secureRandom = SecureRandom())
    }

    @Provides
    @Singleton
    fun provideDekManager(
        rawCryptoHelper: RawCryptoHelper,
        biometricCryptoHelper: BiometricCryptoHelper
    ): DekManager {
        return DekManagerImpl(
            raw = rawCryptoHelper,
            bio = biometricCryptoHelper,
            secureRandom = SecureRandom()
        )
    }

    @Provides
    @Singleton
    fun provideWalletSealer(rawCryptoHelper: RawCryptoHelper): WalletSealer {
        return WalletSealerImpl(crypto = rawCryptoHelper)
    }

    @Provides
    @Singleton
    fun provideSession(): Session {
        return DefaultSession()
    }

    @Provides
    @Singleton
    fun provideWalletManager(): WalletManager {
        return WalletManagerImpl()
    }

}