package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TrismusScreen(
    onNext: (Boolean, Int) -> Unit,
    onBack: () -> Unit
) {
    var mouthOpening by remember { mutableStateOf("") }
    var canOpenNormally by remember { mutableStateOf<Boolean?>(null) }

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
                Text("Trismus Test", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        LinearProgressIndicator(
            progress = { 0.50f },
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
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("Trismus Assessment", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFE3F2FD))
                            .padding(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.Top) {
                            Text("ℹ ", fontSize = 16.sp)
                            Text(
                                "Ask the patient to open their mouth as wide as possible. Measure the distance between upper and lower incisors.",
                                color = Color(0xFF1565C0), fontSize = 13.sp
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(LightGray),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(contentAlignment = Alignment.Center) {
                                Box(modifier = Modifier.width(50.dp).height(8.dp).clip(RoundedCornerShape(4.dp)).background(TextDark))
                                Box(modifier = Modifier.width(8.dp).height(50.dp).clip(RoundedCornerShape(4.dp)).background(TextDark))
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Mouth Opening Measurement", color = TextGray, fontSize = 12.sp)
                        }
                    }

                    PatientTextField(
                        value = mouthOpening,
                        onValueChange = { mouthOpening = it },
                        label = "Mouth Opening (mm)",
                        placeholder = "Enter measurement in mm",
                        keyboardType = KeyboardType.Number
                    )

                    Text("Can the patient open their mouth normally?", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        listOf(true to "Yes", false to "No").forEach { (value, label) ->
                            Button(
                                onClick = { canOpenNormally = value },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (canOpenNormally == value) TealGreen else WhiteColor
                                )
                            ) {
                                Text(label, color = if (canOpenNormally == value) WhiteColor else TextDark, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    onNext(
                        canOpenNormally ?: true,
                        mouthOpening.toIntOrNull() ?: 40
                    )
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
            ) {
                Text("Continue to Image Capture", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }
        }
    }
}