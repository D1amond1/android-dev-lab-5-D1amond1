package com.example.dessertclicker

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.dessertclicker.model.Dessert
import com.example.dessertclicker.data.Datasource

class DessertViewModel : ViewModel() {

    private val desserts: List<Dessert> = Datasource.dessertList

    var uiState by mutableStateOf(
        DessertUiState(
            currentDessertImageId = desserts[0].imageId,
            currentDessertPrice = desserts[0].price
        )
    )
        private set


    fun onDessertClicked() {

        val newRevenue = uiState.revenue + uiState.currentDessertPrice
        val newDessertsSold = uiState.dessertsSold + 1

        val dessertToShow = determineDessertToShow(
            desserts,
            newDessertsSold
        )

        uiState = uiState.copy(
            revenue = newRevenue,
            dessertsSold = newDessertsSold,
            currentDessertImageId = dessertToShow.imageId,
            currentDessertPrice = dessertToShow.price
        )
    }
}