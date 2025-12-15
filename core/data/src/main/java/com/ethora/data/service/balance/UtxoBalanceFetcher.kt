package com.ethora.data.service.balance

import com.ethora.domain.model.Asset
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.Serializable
import java.math.BigInteger

class UtxoBalanceFetcher(
    private val client: HttpClient,
    private val url: String
) : BalanceFetcher {

    override suspend fun fetch(address: String, asset: Asset): BigInteger {
        val details = if (asset is Asset.Token) "?details=tokenBalances" else ""
        val url = "$url/api/v2/address/$address$details"
        val response = client.get(urlString = url)
        val info = response.body<Response>()

        return if (asset is Asset.Token) {
            val contractId = asset.contractAddress.toIntOrNull() ?: throw IllegalArgumentException("Invalid contract address for token")
            val tokenBal = info.tokenBalances?.firstOrNull { it.propertyid == contractId }?.balance ?: "0"
            BigInteger(tokenBal)
        } else {
            val confirmed = BigInteger(info.balance)
            val unconfirmed = BigInteger(info.unconfirmedBalance)
            confirmed.add(unconfirmed)
        }
    }

    @Serializable
    data class Response(
        val balance: String, // Confirmed balance in satoshi
        val unconfirmedBalance: String, // Pending balance
        val tokenBalances: List<TokenBalance>? = null
    )

    @Serializable
    data class TokenBalance(
        val propertyid: Int,
        val balance: String,
        val reserved: String? = null,
        val frozen: String? = null
    )

}