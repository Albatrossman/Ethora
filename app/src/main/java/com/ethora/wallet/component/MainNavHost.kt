package com.ethora.wallet.component

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.ethora.auth.setup.AuthSetupScreen
import com.ethora.dashboard.DashboardScreen
import com.ethora.dashboard.ReceiveScreen
import com.ethora.onboarding.setup.OnboardingScreen
import com.ethora.ui.util.navigation.OnboardingAction
import com.ethora.ui.util.navigation.Screen
import com.ethora.ui.util.navigation.Section
import com.ethora.wallet.CreateWalletScreen
import com.ethora.wallet.ImportWalletScreen
import kotlin.reflect.typeOf

@Composable
fun MainNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: Section = Section.Onboarding,
    contentAlignment: Alignment = Alignment.TopStart
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
        contentAlignment = contentAlignment
    ) {
        navigation<Section.Onboarding>(startDestination = Screen.Onboarding) {
            composable<Screen.Onboarding>(
                content = { OnboardingScreen(navController = navController) }
            )

            composable<Screen.Setup>(
                typeMap = mapOf(typeOf<OnboardingAction>() to NavType.EnumType(OnboardingAction::class.java)),
                content = { AuthSetupScreen(navController = navController) }
            )

            composable<Screen.CreateWallet>(
                content = { CreateWalletScreen() }
            )

            composable<Screen.ImportWallet>(
                content = { ImportWalletScreen(navController = navController) }
            )
        }

        navigation<Section.Dashboard>(startDestination = Screen.Dashboard) {
            composable<Screen.Dashboard>(
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.KeepUntilTransitionsFinished },
                content = { DashboardScreen(navController = navController) }
            )
        }

        navigation<Section.Analyze>(startDestination = Screen.Analyze) {
            composable<Screen.Analyze>(
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.KeepUntilTransitionsFinished },
                content = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Analyze")
                    }
                }
            )
        }

        navigation<Section.Settings>(startDestination = Screen.Settings) {
            composable<Screen.Settings>(
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.KeepUntilTransitionsFinished },
                content = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Settings")
                    }
                }
            )
        }

        composable<Screen.Receive>(
            enterTransition = { slideIntoContainer(towards = AnimatedContentTransitionScope.SlideDirection.Start) },
            exitTransition = { slideOutOfContainer(towards = AnimatedContentTransitionScope.SlideDirection.End) },
            content = { ReceiveScreen(navController = navController) }
        )
    }
}