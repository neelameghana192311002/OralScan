package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SymptomsScreen(
    onNext: (List<String>) -> Unit,
    onBack: () -> Unit
) {
    val symptoms = listOf(
        "White patches in mouth", "Red patches in mouth",
        "Non-healing ulcer", "Burning sensation",
        "Difficulty swallowing", "Lump or swelling",
        "Numbness in mouth", "Bleeding gums",
        "Loose teeth", "Change in voice",
        "Ear pain", "Neck swelling"
    )

    val selectedSymptoms = remember { mutableStateListOf<String>() }
    var additionalNotes by remember { mutableStateOf("") }
    var durationWeeks by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(LightGray)) {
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
                Text("Symptoms", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        LinearProgressIndicator(
            progress = { 0.85f },
            modifier = Modifier.fillMaxWidth(),
            color = TealGreen,
            trackColor = Color(0xFFE0E0E0)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Select Symptoms", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Select all symptoms the patient is experiencing", color = TextGray, fontSize = 13.sp)

            symptoms.chunked(2).forEach { rowSymptoms ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    rowSymptoms.forEach { symptom ->
                        val isSelected = selectedSymptoms.contains(symptom)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isSelected) TealGreen else WhiteColor)
                                .clickable {
                                    if (isSelected) selectedSymptoms.remove(symptom)
                                    else selectedSymptoms.add(symptom)
                                }
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = symptom,
                                color = if (isSelected) WhiteColor else TextDark,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    if (rowSymptoms.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }

            PatientTextField(
                value = durationWeeks,
                onValueChange = { durationWeeks = it },
                label = "Duration of Symptoms",
                placeholder = "e.g. 2 weeks, 1 month"
            )

            Text("Additional Notes", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            OutlinedTextField(
                value = additionalNotes,
                onValueChange = { additionalNotes = it },
                placeholder = { Text("Any other observations", color = TextGray) },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedBorderColor = TealGreen,
                    unfocusedContainerColor = WhiteColor,
                    focusedContainerColor = WhiteColor
                )
            )

            Button(
                onClick = { onNext(selectedSymptoms.toList()) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
            ) {
                Text("Analyse Results", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}