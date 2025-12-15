package com.ethora.di

import com.ethora.common.dispatchers.DefaultDispatcherProvider
import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.data.util.serializer.BigDecimalSerializer
import com.ethora.data.util.serializer.ZonedDateTimeSerializer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.contextual
import java.math.BigDecimal
import java.time.ZonedDateTime
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UtilModule {

    @Provides
    @Singleton
    fun provideJson(): Json {
        return Json {
            this.isLenient = true
            this.prettyPrint = true
            this.explicitNulls = false
            this.ignoreUnknownKeys = true
            this.serializersModule = SerializersModule {
                this.contextual(kClass = BigDecimal::class, serializer = BigDecimalSerializer)
                this.contextual(kClass = ZonedDateTime::class, serializer = ZonedDateTimeSerializer)
            }
        }
    }

    @Provides
    @Singleton
    fun provideHttpClient(json: Json): HttpClient {
        return HttpClient(engineFactory = Android) {
            install(plugin = ContentNegotiation) {
                this.json(json = json)
            }

            install(plugin = Logging) {
                this.logger = Logger.ANDROID
                this.level = LogLevel.ALL
            }
        }
    }

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider {
        return DefaultDispatcherProvider()
    }

}