package com.ethora.wallet.util

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.ethora.domain.util.session.Session
import javax.inject.Inject

class SessionLifecycleObserver @Inject constructor(private val session: Session) : DefaultLifecycleObserver {

    override fun onStop(owner: LifecycleOwner) {
        session.close()
        super.onStop(owner)
    }

}