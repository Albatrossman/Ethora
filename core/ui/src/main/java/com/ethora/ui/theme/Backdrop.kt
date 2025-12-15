package com.ethora.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.kyant.backdrop.backdrops.LayerBackdrop

val LocalBackdrop = staticCompositionLocalOf<LayerBackdrop> {
    error(message = "No LayerBackdrop provided")
}