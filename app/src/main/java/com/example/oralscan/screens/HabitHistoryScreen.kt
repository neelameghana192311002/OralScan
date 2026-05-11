package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HabitHistoryScreen(
    onNext: (String, String, String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var tobaccoUse by remember { mutableStateOf("Never") }
    var smoking by remember { mutableStateOf("Never") }
    var alcoholConsumption by remember { mutableStateOf("Never") }
    var paan by remember { mutableStateOf("Never") }
    var gutkha by remember { mutableStateOf("Never") }
    val options = listOf("Never", "Past", "Current")

    Column(
        modifier = Modifier.fillMaxSize().background(LightGray)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(brush = Brush.verticalGradient(colors = listOf(DarkBlue, MediumBlue)))
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = WhiteColor)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Habit History", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        LinearProgressIndicator(
            progress = { 0.30f },
            modifier = Modifier.fillMaxWidth(),
            color = TealGreen,
            trackColor = Color(0xFFE0E0E0)
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WhiteColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Text("Patient Habits", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Please select the appropriate option for each habit", color = TextGray, fontSize = 13.sp)
                    HabitRow("Tobacco Use", tobaccoUse, options) { tobaccoUse = it }
                    HabitRow("Smoking", smoking, options) { smoking = it }
                    HabitRow("Alcohol Consumption", alcoholConsumption, options) { alcoholConsumption = it }
                    HabitRow("Paan / Betel Nut", paan, options) { paan = it }
                    HabitRow("Gutkha / Khaini", gutkha, options) { gutkha = it }
                }
            }

            Button(
                onClick = { onNext(tobaccoUse, smoking, alcoholConsumption, paan, gutkha) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
            ) {
                Text("Continue", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }
        }
    }
}