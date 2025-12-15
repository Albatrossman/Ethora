package com.ethora.wallet

import android.app.Application
import androidx.lifecycle.ProcessLifecycleOwner
import com.ethora.common.logger.Log
import com.ethora.wallet.util.SessionLifecycleObserver
import com.ethora.wallet.util.TimberLogger
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import javax.inject.Inject

@HiltAndroidApp
class App : Application() {

    @Inject
    lateinit var sessionLifecycleObserver: SessionLifecycleObserver

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(tree = Timber.DebugTree())
            Log.init(logger = TimberLogger())
        }

        ProcessLifecycleOwner.get().lifecycle.addObserver(sessionLifecycleObserver)
    }

}