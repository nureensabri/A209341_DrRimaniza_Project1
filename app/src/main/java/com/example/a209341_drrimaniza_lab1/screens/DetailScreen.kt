package com.example.a209341_drrimaniza_lab1.screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.a209341_drrimaniza_lab1.PlantViewModel

@Composable
fun DetailScreen(
    navController: NavController,
    viewModel: PlantViewModel
) {
    val plant = viewModel.selectedPlant

    Column(Modifier.padding(16.dp)) {

        Text(plant?.name ?: "", fontSize = 24.sp)
        Text(plant?.scientificName ?: "")
        Text(plant?.description ?: "")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}