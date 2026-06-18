package com.example.a209341_drrimaniza_lab1.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import com.example.a209341_drrimaniza_lab1.Plant
import com.example.a209341_drrimaniza_lab1.PlantViewModel
import com.example.a209341_drrimaniza_lab1.R

@Composable
fun MyPlantsScreen(
    navController: NavController,
    viewModel: PlantViewModel
) {

    var plantName by remember {
        mutableStateOf("")
    }

    var selectedImage by remember {
        mutableStateOf(R.drawable.flower)
    }

    var showSuccess by remember {
        mutableStateOf(false)
    }

    val plants = listOf(
        Pair("Swiss Cheese Plant", R.drawable.flower8),
        Pair("Snake", R.drawable.flower7),
        Pair("Lily", R.drawable.flower),
        Pair("Rose", R.drawable.flower9)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "My Plants",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = plantName,
            onValueChange = {
                plantName = it
            },

            label = {
                Text("Plant Name")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Insert Plant Name",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.flower),
                contentDescription = null,

                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        selectedImage = R.drawable.flower
                    },

                contentScale = ContentScale.Crop
            )

            Image(
                painter = painterResource(id = R.drawable.flower2),
                contentDescription = null,

                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        selectedImage = R.drawable.flower2
                    },

                contentScale = ContentScale.Crop
            )

            Image(
                painter = painterResource(id = R.drawable.flower6),
                contentDescription = null,

                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        selectedImage = R.drawable.flower6
                    },

                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                if (plantName.isNotEmpty()) {

                    viewModel.addPlant(
                        Plant(
                            plantName,
                            plantName,
                            "My Plant",
                            selectedImage
                        )
                    )

                    plantName = ""

                    navController.navigate("success")
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Plant")
        }

        if (showSuccess) {

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Plant added successfully 🌱",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Added Plants",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        viewModel.myPlants.forEach { plant ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),

                shape = RoundedCornerShape(12.dp)
            ) {

                Text(
                    text = plant.name,
                    modifier = Modifier.padding(16.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        plants.chunked(2).forEach { rowPlants ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                rowPlants.forEach { (name, image) ->

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Image(
                                painter = painterResource(id = image),
                                contentDescription = name,
                                contentScale = ContentScale.Crop,

                                modifier = Modifier
                                    .height(200.dp)
                                    .fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(name)

                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}