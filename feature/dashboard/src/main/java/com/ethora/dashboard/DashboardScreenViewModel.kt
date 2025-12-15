package com.ethora.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ethora.common.exception.onFailure
import com.ethora.common.exception.onSuccess
import com.ethora.common.logger.Log
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.model.MarketChart
import com.ethora.domain.usecase.market.GetMarketChartsUseCase
import com.ethora.domain.usecase.GetPortfolioUseCase
import com.ethora.domain.usecase.balance.GetBalancesUseCase
import com.ethora.domain.usecase.balance.RefreshBalancesUseCase
import com.ethora.domain.usecase.market.RefreshMarketDataUseCase
import com.ethora.domain.usecase.wallet.GetWalletAliasesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class DashboardScreenViewModel @Inject constructor(
    private val getWalletAliasesUseCase: GetWalletAliasesUseCase,
    private val refreshBalancesUseCase: RefreshBalancesUseCase,
    private val getBalancesUseCase: GetBalancesUseCase,
    private val getMarketChartsUseCase: GetMarketChartsUseCase,
    private val refreshMarketDataUseCase: RefreshMarketDataUseCase,
    private val getPortfolioUseCase: GetPortfolioUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = DashboardScreenState())
    internal val state = _state.asStateFlow()

    private val _commands = Channel<DashboardScreenCommand>(capacity = Channel.BUFFERED)
    internal val commands: Flow<DashboardScreenCommand> = _commands.receiveAsFlow()

    init {
        getWallets()
        getBalances()
        refreshBalances()
        refreshMarketData()
        getPortfolio()
    }

    fun getWallets() {
        viewModelScope.launch {
            getWalletAliasesUseCase().collect { resource ->
                resource
                    .onFailure { exception ->

                    }
                    .onSuccess {  aliases ->
                        _state.update { it.copy(walletAliases = aliases) }
                    }
            }
        }
    }

    fun refreshBalances() {
        viewModelScope.launch {
            refreshBalancesUseCase()
                .onFailure { exception ->

                }
                .onSuccess {

                }
        }
    }

    fun getBalances() {
        viewModelScope.launch {
            getBalancesUseCase().collect { resource ->
                resource
                    .onFailure { exception ->

                    }
                    .onSuccess { balances ->
                        _state.update { it.copy(balances = balances) }

                        loadPortfolioChart(balances)
                    }
            }
        }
    }

    private fun loadPortfolioChart(balances: List<AssetBalance>) {
        if (balances.isEmpty()) {
            _state.update { it.copy(chartData = emptyList()) }
            return
        }

        viewModelScope.launch {
            getMarketChartsUseCase()
                .onFailure { exception ->
                    Log.e(message = "Failed to load market charts", throwable = exception)
                }
                .onSuccess {
                    val chartsByAsset: Map<Asset, MarketChart> = it

                    val chartValues: List<Double> = buildPortfolioSeries(
                        balances = balances,
                        chartsByAsset = chartsByAsset
                    )

                    _state.update { it.copy(chartData = chartValues) }

                    refreshMarketData()
                }
        }
    }

    private fun buildPortfolioSeries(
        balances: List<AssetBalance>,
        chartsByAsset: Map<Asset, MarketChart>
    ): List<Double> {
        if (chartsByAsset.isEmpty()) return emptyList()

        val portfolioByDate = mutableMapOf<LocalDate, BigDecimal>()

        for (balance in balances) {
            val chart = chartsByAsset[balance.asset] ?: continue
            val amount = balance.decimal

            val dailyPrices: Map<LocalDate, BigDecimal> =
                chart.prices
                    .groupBy { it.datetime.toLocalDate() }
                    .mapValues { (_, pointsInDay) ->
                        pointsInDay.last().value.toBigDecimal()
                    }

            for ((date, priceUsd) in dailyPrices) {
                val value = amount.multiply(priceUsd)
                portfolioByDate[date] = portfolioByDate.getOrDefault(
                    key = date,
                    defaultValue = BigDecimal.ZERO
                ) + value
            }
        }

        return portfolioByDate
            .toSortedMap()
            .entries
            .map { it.value.toDouble() }
    }

    private fun refreshMarketData() {
        viewModelScope.launch {
            refreshMarketDataUseCase(assets = state.value.balances.map { it.asset })
                .onFailure { exception ->  }
                .onSuccess {

                }
        }
    }

    private fun getPortfolio() {
        viewModelScope.launch {
            getPortfolioUseCase().collect { resource ->
                resource
                    .onFailure { exception ->
                        Log.e(message = "Getting portfolio failed", throwable = exception)
                    }
                    .onSuccess { portfolio ->
                        _state.update { it.copy(portfolio = portfolio) }
                    }
            }
        }
    }

}