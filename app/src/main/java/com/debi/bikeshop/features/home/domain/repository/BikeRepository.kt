package com.debi.bikeshop.features.home.domain.repository

import com.debi.bikeshop.features.home.domain.model.Bike

interface BikeRepository {
    fun getBikes(): List<Bike>
    fun getBikeById(id: String): Bike?
}