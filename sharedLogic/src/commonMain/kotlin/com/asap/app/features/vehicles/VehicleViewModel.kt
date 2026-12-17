package com.asap.app.features.vehicles

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class VehicleListUiState(
    val vehicles: List<VehicleItem> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = ""
)

class VehicleViewModel {
    private val _uiState = MutableStateFlow(
        VehicleListUiState(
            vehicles = listOf(
                VehicleItem("1", "BMW", "X5 xDrive30d", 2023, "₺4.850.000", "Stokta"),
                VehicleItem("2", "Mercedes-Benz", "C 200 AMG", 2022, "₺3.250.000", "Stokta"),
                VehicleItem("3", "Audi", "A6 Sedan 40 TDI", 2024, "₺5.100.000", "Rezerve"),
                VehicleItem("4", "Volkswagen", "Passat Variant", 2021, "₺2.150.000", "Satıldı"),
                VehicleItem("5", "Ford", "Kuga 1.5 EcoBoost", 2023, "₺1.950.000", "Stokta")
            )
        )
    )
    val uiState: StateFlow<VehicleListUiState> = _uiState.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }
}
