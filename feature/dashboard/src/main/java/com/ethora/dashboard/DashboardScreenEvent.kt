package com.ethora.dashboard

sealed interface DashboardScreenEvent {

    data object OnReceiveClick : DashboardScreenEvent

}