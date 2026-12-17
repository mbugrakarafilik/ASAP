package com.asap.app.features.vehicles

data class VehicleItem(
    val id: String,
    val brand: String,
    val model: String,
    val year: Int,
    val price: String,
    val status: String,
    val imageUrl: String = ""
)
