package com.ethora.wallet.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import com.ethora.ui.component.Glass
import com.ethora.ui.theme.AppTheme
import com.ethora.ui.theme.LocalBackdrop
import com.ethora.ui.theme.spacing
import com.ethora.ui.util.navigation.MainMenuItem
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import kotlin.enums.EnumEntries

@Composable
fun MainNavigationBar(
    currentDestination: NavDestination?,
    onMenuItemClick: (item: MainMenuItem) -> Unit,
    modifier: Modifier = Modifier,
    items: EnumEntries<MainMenuItem> = MainMenuItem.entries
) {
    val destination: NavDestination? by rememberUpdatedState(newValue = currentDestination)

    Glass(
        modifier = modifier
            .padding(
                horizontal = MaterialTheme.spacing.medium,
                vertical = MaterialTheme.spacing.large
            ),
        content = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height = 64.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    val selected by remember {
                        derivedStateOf {
                            destination?.hierarchy?.any {
                                it.route == item.route::class.qualifiedName
                            } == true
                        }
                    }

                    NavigationBarItem(
                        icon = painterResource(
                            id = if (selected) {
                                item.selectedIconResId
                            } else {
                                item.unselectedIconResId
                            }
                        ),
                        label = stringResource(id = item.labelResId),
                        onClick = { onMenuItemClick(item) }
                    )
                }
            }
        }
    )
}

@Composable
private fun RowScope.NavigationBarItem(
    icon: Painter,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Column(
        modifier = modifier
            .weight(weight = 1.0F)
            .height(height = 64.dp)
            .clickable(enabled = enabled, role = Role.Tab, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 1.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        Icon(
            painter = icon,
            contentDescription = label
        )

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Preview
@Composable
private fun AppBottomBarPreview() {
    AppTheme {
        val backdrop = rememberLayerBackdrop()

        CompositionLocalProvider(value = LocalBackdrop provides backdrop) {
            MainNavigationBar(
                currentDestination = null,
                onMenuItemClick = {}
            )
        }
    }
}