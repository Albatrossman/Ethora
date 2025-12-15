package com.ethora.ui.util.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.ethora.ui.R

enum class MainMenuItem(
    @param:DrawableRes val selectedIconResId: Int,
    @param:DrawableRes val unselectedIconResId: Int,
    @param:StringRes val labelResId: Int,
    val route: Section
) {
    DASHBOARD(
        selectedIconResId = R.drawable.ic_primary_wallet_bulk_24,
        unselectedIconResId = R.drawable.ic_primary_wallet_twotone_24,
        labelResId = R.string.label_dashboard,
        route = Section.Dashboard
    ),
    ANALYZE(
        selectedIconResId = R.drawable.ic_primary_chart_board_bulk_24,
        unselectedIconResId = R.drawable.ic_primary_chart_board_twotone_24,
        labelResId = R.string.label_analyze,
        route = Section.Analyze
    ),
    SETTINGS(
        selectedIconResId = R.drawable.ic_primary_settings_bulk_24,
        unselectedIconResId = R.drawable.ic_primary_settings_twotone_24,
        labelResId = R.string.label_settings,
        route = Section.Settings
    )
}