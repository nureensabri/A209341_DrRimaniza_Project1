package com.example.a209341_drrimaniza_lab1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class PlantViewModel : ViewModel() {

    var selectedPlant by mutableStateOf<Plant?>(null)
        private set

    var userName by mutableStateOf("")
        private set

    val myPlants = mutableStateListOf<Plant>()

    fun selectPlant(plant: Plant) {
        selectedPlant = plant
    }

    fun updateUserName(name: String) {
        userName = name
    }

    fun addPlant(plant: Plant) {
        myPlants.add(plant)
    }
}