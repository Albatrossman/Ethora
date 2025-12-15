package com.ethora.data.service.balance

import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.domain.model.Asset
import kotlinx.coroutines.withContext
import org.web3j.abi.FunctionEncoder
import org.web3j.abi.FunctionReturnDecoder
import org.web3j.abi.TypeReference
import org.web3j.abi.datatypes.Address
import org.web3j.abi.datatypes.Function
import org.web3j.abi.datatypes.generated.Uint256
import org.web3j.protocol.Web3j
import org.web3j.protocol.core.DefaultBlockParameterName
import org.web3j.protocol.core.methods.request.Transaction
import org.web3j.protocol.http.HttpService
import java.math.BigInteger

class EvmBalanceFetcher(
    url: String,
    private val dispatchers: DispatcherProvider
) : BalanceFetcher {

    private val web3j: Web3j = Web3j.build(HttpService(url))

    override suspend fun fetch(address: String, asset: Asset): BigInteger {
        return when (asset) {
            is Asset.Coin -> getNative(address = address)
            is Asset.Token -> getToken(
                walletAddress = address,
                contractAddress = asset.contractAddress
            )
        }
    }

    private suspend fun getNative(address: String): BigInteger {
        return withContext(context = dispatchers.io) {
            val ethGetBalance = web3j
                .ethGetBalance(address, DefaultBlockParameterName.LATEST)
                .send()

            ethGetBalance.balance
        }
    }

    private suspend fun getToken(walletAddress: String, contractAddress: String): BigInteger {
        return withContext(context = dispatchers.io) {
            val function = Function(
                "balanceOf",
                listOf(Address(walletAddress)),
                listOf(object : TypeReference<Uint256>() {})
            )

            val encodedFunction = FunctionEncoder.encode(function)
            val response = web3j.ethCall(
                Transaction.createEthCallTransaction(
                    walletAddress,
                    contractAddress,
                    encodedFunction
                ),
                DefaultBlockParameterName.LATEST
            ).send()

            if (response.hasError()) {
                throw Exception("EVM Error: ${response.error.message}")
            }

            val result = FunctionReturnDecoder.decode(
                response.value,
                function.outputParameters
            )

            if (result.isNotEmpty()) {
                result[0].value as BigInteger
            } else {
                BigInteger.ZERO
            }
        }
    }

}