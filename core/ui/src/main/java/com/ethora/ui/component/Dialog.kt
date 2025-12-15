package com.ethora.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.ethora.ui.theme.spacing

@Composable
fun AppDialog(
    onDismissRequest: () -> Unit,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = properties,
        content = {
            Surface(
                modifier = Modifier.padding(all = MaterialTheme.spacing.large),
                shape = MaterialTheme.shapes.medium,
                content = content
            )
        }
    )
}

@Composable
fun AppAlertDialog(
    onDismissRequest: () -> Unit,
    confirm: @Composable RowScope.() -> Unit,
    modifier: Modifier = Modifier,
    dismiss: @Composable (RowScope.() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
) {
    AppDialog(
        onDismissRequest = onDismissRequest,
        content = {
            Column(
                modifier = modifier.fillMaxWidth().padding(all = 12.dp),
                verticalArrangement = Arrangement.spacedBy(space = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                icon?.invoke()

                title?.let {
                    ProvideTextStyle(
                        value = MaterialTheme.typography.titleMedium,
                        content = it
                    )
                }

                text?.let {
                    ProvideTextStyle(
                        value = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.outline,
                            textAlign = TextAlign.Center
                        ),
                        content = it
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    dismiss?.invoke(this)

                    confirm()
                }
            }
        }
    )
}