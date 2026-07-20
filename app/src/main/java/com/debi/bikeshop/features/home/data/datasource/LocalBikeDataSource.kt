package com.debi.bikeshop.features.home.data.datasource

import com.debi.bikeshop.features.home.domain.model.Bike
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalBikeDataSource @Inject constructor() {

    fun getMockBikes(): List<Bike> {
        return listOf(
            Bike(
                id = "1",
                name = "Nebula Carbon X",
                category = "Mountain",
                price = 2499.00,
                imagePath = "images/bike1.png", // Prepended with subfolder path
                rating = 4.9,
                description = "Premium lightweight composite engineering crafted for maximum velocity."
            ),
            Bike(
                id = "2",
                name = "Cyber Track Pro",
                category = "Electric",
                price = 3199.50,
                imagePath = "images/bike2.png",
                rating = 4.8,
                description = "Aerodynamic racing machinery built to dominate urban transits."
            ),
            Bike(
                id = "3",
                name = "Quantum Commuter",
                category = "Urban",
                price = 1450.00,
                imagePath = "images/bike3.png",
                rating = 4.7,
                description = "Intelligent design optimized for fluid urban performance metrics."
            ),
            Bike(
                id = "4",
                name = "Aero Shield V2",
                category = "Accessory",
                price = 180.00,
                imagePath = "images/helmet.png",
                rating = 4.6,
                description = "Advanced safety impact metrics layered with lightweight ventilation."
            )
        )
    }
}