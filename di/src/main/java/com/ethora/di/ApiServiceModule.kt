package com.ethora.di

import com.ethora.data.service.price.PriceApiService
import com.ethora.data.service.price.PriceApiServiceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ApiServiceModule {

    @Binds
    @Singleton
    abstract fun bindPriceApiService(impl: PriceApiServiceImpl): PriceApiService

}