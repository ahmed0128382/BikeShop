package com.debi.bikeshop.features.home.data.repository

import com.debi.bikeshop.features.home.data.datasource.LocalBikeDataSource
import com.debi.bikeshop.features.home.domain.model.Bike
import com.debi.bikeshop.features.home.domain.repository.BikeRepository
import javax.inject.Inject

class BikeRepositoryImpl @Inject constructor(
    private val localBikeDataSource: LocalBikeDataSource
) : BikeRepository {

    override fun getBikes(): List<Bike> {
        return localBikeDataSource.getMockBikes()
    }

    override fun getBikeById(id: String): Bike? {
        return localBikeDataSource.getMockBikes().find { it.id == id }
    }
}