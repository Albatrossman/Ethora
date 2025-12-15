package com.ethora.wallet

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.ethora.ui.theme.AppTheme
import com.ethora.wallet.main.MainScreen
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : FragmentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var keepOnScreen = true
        var onboard by mutableStateOf(value = false)
        enableEdgeToEdge()
        installSplashScreen().apply {
            this.setKeepOnScreenCondition {
                keepOnScreen
            }
        }

        viewModel.state.collectWithLifecycle { state ->
            onboard = state.onboard
            keepOnScreen = state.loading
        }

        setContent {
            AppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    MainScreen(onboard = onboard)
                }
            }
        }
    }

    private fun StateFlow<MainState>.collectWithLifecycle(action: (state: MainState) -> Unit) {
        lifecycleScope.launch {
            repeatOnLifecycle(state = Lifecycle.State.STARTED) {
                this@collectWithLifecycle.collect { state ->
                    action(state)
                }
            }
        }
    }

}