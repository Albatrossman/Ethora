package com.ethora.wallet.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ethora.auth.AuthScreen
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.LocalBackdrop
import com.ethora.ui.util.navigation.Screen
import com.ethora.ui.util.navigation.Section
import com.ethora.wallet.component.MainNavigationBar
import com.ethora.wallet.component.MainNavHost
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop

@Composable
fun MainScreen(
    onboard: Boolean,
    modifier: Modifier = Modifier,
    viewModel: MainScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = onboard) {
        viewModel.start(onboard = onboard)
    }

    MainScreenContent(
        state = state,
        onEvent = {},
        modifier = modifier
    )
}

@Composable
private fun MainScreenContent(
    state: MainScreenState,
    onEvent: (event: MainScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = MaterialTheme.colorScheme.background
    val backdrop = rememberLayerBackdrop(
        onDraw = {
            this.drawRect(color = backgroundColor)
            this.drawContent()
        }
    )
    val navController: NavHostController = rememberNavController()
    val navBackStackEntry: NavBackStackEntry? by navController.currentBackStackEntryAsState()
    val currentDestination: NavDestination? = navBackStackEntry?.destination
    val destination: NavDestination? by rememberUpdatedState(newValue = currentDestination)
    val bottomBarRoots = setOf(
        Section.Dashboard::class.qualifiedName,
        Section.Analyze::class.qualifiedName,
        Section.Settings::class.qualifiedName,
    )
    val showNavigationBar: Boolean by remember {
        derivedStateOf { destination?.hierarchy?.any { it.route in bottomBarRoots } == true }
    }

    if (state.onboard && (state.locked == true)) {
        AuthScreen()
    } else {
        CompositionLocalProvider(value = LocalBackdrop provides backdrop) {
            Scaffold(modifier = modifier) { innerPadding: PaddingValues ->
                Box {
                    MainNavHost(
                        navController = navController,
                        modifier = Modifier
                            .padding(paddingValues = innerPadding)
                            .layerBackdrop(backdrop = backdrop),
                        startDestination = state.startDestination,
                    )

                    if (showNavigationBar) {
                        MainNavigationBar(
                            currentDestination = currentDestination,
                            onMenuItemClick = { item ->
                                navController.navigate(route = item.route) {
                                    popUpTo(id = navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }

                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            modifier = Modifier
                                .align(alignment = Alignment.BottomCenter)
                        )
                    }
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun MainScreenPreview() {
    AppTheme {
        MainScreenContent(
            state = MainScreenState(),
            onEvent = {}
        )
    }
}