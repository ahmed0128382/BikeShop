package com.debi.bikeshop.features.home.domain.model

data class Bike(
    val id: String,
    val name: String,
    val category: String,
    val price: Double,
    val imagePath: String,         // Replaced imageResId with a dynamic asset path string
    val rating: Double = 0.0,
    val description: String = ""
)