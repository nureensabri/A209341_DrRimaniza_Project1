package com.example.a209341_drrimaniza_lab1.screens

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.Image
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.animation.animateContentSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.navigation.NavController

import com.example.a209341_drrimaniza_lab1.Plant
import com.example.a209341_drrimaniza_lab1.PlantViewModel
import com.example.a209341_drrimaniza_lab1.R
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: PlantViewModel,
    modifier: Modifier = Modifier
) {
    var userInput by rememberSaveable { mutableStateOf("") }
    var searchTriggered by rememberSaveable { mutableStateOf(false) }



    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    )
    {

        Text(
            text = "Malaysia",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            fontFamily = FontFamily.SansSerif
        )
        if (viewModel.userName.isNotEmpty()) {

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Welcome, ${viewModel.userName}!",
                fontSize = 30.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = userInput,
            onValueChange = {
                userInput = it
                searchTriggered = it.isNotEmpty() // reset when typing
            },

            placeholder = { Text("Search plants") },

            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Search
            ),

            keyboardActions = KeyboardActions(
                onSearch = {
                    searchTriggered = true
                },
                onDone = {
                    searchTriggered = true
                }
            ),

            trailingIcon = {
                if (userInput.isNotEmpty()) {
                    IconButton(onClick = {
                        userInput = ""        // clear text
                        searchTriggered = false
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Clear",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                } else {
                    IconButton(onClick = {
                        searchTriggered = true
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

            },

            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color(0xFFE0E0E0),
                unfocusedContainerColor = Color(0xFFE0E0E0),

                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,

                cursorColor = MaterialTheme.colorScheme.primary,

                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray,

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),

            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
        )


        Spacer(modifier = Modifier.height(10.dp))

        if (searchTriggered) {

            val results = when (userInput.lowercase()) {
                "lily" -> listOf(
                    Triple("Lily", "Lilium", R.drawable.flower)
                )

                "tulip" -> listOf(
                    Triple("Tulip", "Tulipa", R.drawable.flower2)
                )

                else -> emptyList()
            }

            if (results.isEmpty()) {
                Text(
                    text = "No result",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {

                    results.forEach { (name, subtitle, image) ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val plant = Plant(name, subtitle, "Description", image)
                                    viewModel.selectPlant(plant)
                                    navController.navigate("details")
                                },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Image(
                                    painter = painterResource(id = image),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(70.dp)
                                        .clip(RoundedCornerShape(10.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )
                                    Text(
                                        text = subtitle,
                                        color = Color.Gray,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))



        if (userInput.isEmpty()) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MenuItem(Icons.Filled.CameraAlt, "Identify")
                MenuItem(Icons.Filled.Insights, "Diagnose")
                MenuItem(Icons.Filled.Eco, "My Garden")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Trending in Malaysia",
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                fontFamily = FontFamily.SansSerif
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PlantCard(
                    "Lily",
                    R.drawable.flower,
                    "Lilies (Lilium) are tall, perennial, bulb-forming flowers known for their large, often fragrant, trumpet-shaped blooms with six petals. Ranging from 1–6 ft tall, they thrive in well-drained soil and are popular for gardening,, blooming, and bouquets. Common types include Asiatic, Oriental, and Tiger lilies.",
                    navController, viewModel
                )

                PlantCard(
                    "Tulip",
                    R.drawable.flower2,
                    "Tulips are popular, spring-blooming herbaceous perennials in the genus Tulipa (family Liliaceae), known for their large, often cup-shaped, showy flowers and vibrant colors (except true blue). Native to Central Asia, they are commonly grown from bulbs in well-drained soil. Tulips generally bloom in April/May and symbolize perfect love, spring, and renewal.",
                    navController, viewModel
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Plant Index in Malaysia",
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                fontFamily = FontFamily.SansSerif
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                IndexCard("Native Plants", R.drawable.flower5)

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    IndexCardSmall("Toxic Plants", R.drawable.flower4)
                    IndexCardSmall("Flowers", R.drawable.flower6)
                }
            }
        }
    }
}

@Composable
fun MenuItem(icon: ImageVector, title: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Icon(
            imageVector = icon,
            contentDescription = title,
            modifier = Modifier.size(50.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = title,
            fontSize = 18.sp
        )
    }
}

@Composable
fun PlantCard(
    name: String,
    imageRes: Int,
    description: String,
    navController: NavController,
    viewModel: PlantViewModel
){

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(180.dp)
            .clickable {
                val plant = Plant(name, name, description, imageRes)
                viewModel.selectPlant(plant)
                navController.navigate("details")
            }
            .padding(4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .animateContentSize()
                .padding(0.dp)
        ) {

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(150.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = name,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 19.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Button(
                onClick = { expanded = !expanded },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(if (expanded) "Hide" else "Details")
            }

            if (expanded) {
                Text(
                    text = description,
                    modifier = Modifier.padding(8.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
@Composable
fun IndexCard(title: String, imageRes: Int) {
    Column(
        modifier = Modifier
            .width(180.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFe0e5d1))
    ) {

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5D4037)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "— Malaysia —",
                color = Color(0xFF5D4037)
            )
        }

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(160.dp)
                .fillMaxWidth()
        )
    }
}

@Composable
fun IndexCardSmall(title: String, imageRes: Int) {
    Column(
        modifier = Modifier
            .width(150.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFe0e5d1))
    ) {

        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF5D4037)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "— Malaysia —",
                fontSize = 12.sp,
                color = Color(0xFF5D4037)
            )
        }

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(100.dp)
                .fillMaxWidth()
        )
    }
}