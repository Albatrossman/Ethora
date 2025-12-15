package com.ethora.dashboard

sealed interface DashboardScreenCommand {

    data object ShowAuthScreen : DashboardScreenCommand

}