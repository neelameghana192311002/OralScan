package com.example.oralscan.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ReferralScreen(onBack: () -> Unit) {
    var referralNotes by remember { mutableStateOf("") }
    var selectedSpecialist by remember { mutableStateOf("") }
    var urgency by remember { mutableStateOf("Urgent") }
    var referralSent by remember { mutableStateOf(false) }

    val specialists = listOf(
        "Dental Oncologist",
        "Oral & Maxillofacial Surgeon",
        "General Dentist",
        "ENT Specialist",
        "Oncologist"
    )

    val urgencyOptions = listOf("Urgent", "Within 1 Week", "Routine")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGray)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(colors = listOf(DarkBlue, MediumBlue))
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = WhiteColor)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Referral", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        if (referralSent) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("✅", fontSize = 64.sp)
                    Text("Referral Sent!", color = TealGreen, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Patient has been referred to\n$selectedSpecialist", color = TextGray, fontSize = 14.sp)
                    Button(
                        onClick = onBack,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
                    ) {
                        Text("Back to Dashboard", color = WhiteColor, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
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
                        Text("Create Referral", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)

                        // Patient info
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(LightGray, RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Patient: Rajesh Kumar", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                Text("Risk Level: HIGH", color = HighRisk, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                Text("Date: 22 Apr 2026", color = TextGray, fontSize = 13.sp)
                            }
                        }

                        // Specialist selection
                        Text("Refer To", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        specialists.forEach { specialist ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                RadioButton(
                                    selected = selectedSpecialist == specialist,
                                    onClick = { selectedSpecialist = specialist },
                                    colors = RadioButtonDefaults.colors(selectedColor = TealGreen)
                                )
                                Text(specialist, color = TextDark, fontSize = 14.sp)
                            }
                        }

                        // Urgency
                        Text("Urgency", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            urgencyOptions.forEach { option ->
                                val isSelected = urgency == option
                                Button(
                                    onClick = { urgency = option },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = when {
                                            isSelected && option == "Urgent" -> HighRisk
                                            isSelected -> TealGreen
                                            else -> WhiteColor
                                        }
                                    )
                                ) {
                                    Text(
                                        option,
                                        color = if (isSelected) WhiteColor else TextDark,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        // Notes
                        Text("Referral Notes", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        OutlinedTextField(
                            value = referralNotes,
                            onValueChange = { referralNotes = it },
                            placeholder = { Text("Additional notes for specialist...", color = TextGray) },
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color(0xFFE0E0E0),
                                focusedBorderColor = TealGreen,
                                unfocusedContainerColor = WhiteColor,
                                focusedContainerColor = WhiteColor
                            )
                        )
                    }
                }

                Button(
                    onClick = { if (selectedSpecialist.isNotEmpty()) referralSent = true },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TealGreen,
                        disabledContainerColor = Color(0xFFB0BEC5)
                    ),
                    enabled = selectedSpecialist.isNotEmpty()
                ) {
                    Text("Send Referral", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}