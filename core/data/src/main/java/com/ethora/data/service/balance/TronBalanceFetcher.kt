package com.ethora.data.service.balance

import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.domain.model.Asset
import com.ethora.domain.model.Chain
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.isSuccess
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import java.math.BigInteger

class TronBalanceFetcher(
    private val client: HttpClient,
    private val dispatchers: DispatcherProvider
) : BalanceFetcher {

    override suspend fun fetch(address: String, asset: Asset): BigInteger {
        require(asset is Asset.Coin && asset.chain == Chain.TRON) {
            "TronBalanceFetcher only supports native TRX coins"
        }

        return withContext(dispatchers.io) {
            val url = "https://apilist.tronscanapi.com/api/account?address=$address"

            val response = client.get(urlString = url)
            if (!response.status.isSuccess()) {
                throw Exception("Tronscan rate limit exceeded")
            }

            val body = response.body<TronAccountResponse>()

            val balanceInSun: Long = body.balance ?: 0L

            BigInteger.valueOf(balanceInSun)
        }
    }

    @Serializable
    data class TronAccountResponse(
        val balance: Long? = null,
    )

}