package com.ethora.onboarding.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ethora.ui.R
import com.ethora.ui.component.AppButton
import com.ethora.ui.component.AppLogo
import com.ethora.ui.component.AppOutlinedButton
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.navigation.OnboardingAction
import com.ethora.ui.util.navigation.Screen

@Composable
fun OnboardingScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    OnboardingScreenContent(
        onEvent = { event: OnboardingScreenEvent ->
            when (event) {
                OnboardingScreenEvent.OnCreateWalletClick -> {
                    navController.navigate(
                        route = Screen.Setup(action = OnboardingAction.CREATE_WALLET)
                    )
                }
                OnboardingScreenEvent.OnImportWalletClick -> {
                    navController.navigate(
                        route = Screen.Setup(action = OnboardingAction.IMPORT_WALLET)
                    )
                }
            }
        },
        modifier = modifier
    )
}

@Composable
private fun OnboardingScreenContent(
    onEvent: (event: OnboardingScreenEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AppLogo()

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = MaterialTheme.spacing.large,
                        vertical = MaterialTheme.spacing.large
                    ),
                verticalArrangement = Arrangement.spacedBy(space = 8.dp),
            ) {
                AppButton(
                    onClick = { onEvent(OnboardingScreenEvent.OnCreateWalletClick) },
                    modifier = Modifier

                        .fillMaxWidth(),
                    content = { Text(text = stringResource(id = R.string.label_create_wallet)) }
                )

                AppOutlinedButton(
                    onClick = { onEvent(OnboardingScreenEvent.OnImportWalletClick) },
                    modifier = Modifier.fillMaxWidth(),
                    content = { Text(text = stringResource(id = R.string.label_import_wallet)) }
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun OnboardingScreenPreview() {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            OnboardingScreenContent(onEvent = {})
        }
    }
}