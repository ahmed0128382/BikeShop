package com.debi.bikeshop.core.di

import com.debi.bikeshop.features.home.data.repository.BikeRepositoryImpl
import com.debi.bikeshop.features.home.domain.repository.BikeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindBikeRepository(
        bikeRepositoryImpl: BikeRepositoryImpl
    ): BikeRepository
}