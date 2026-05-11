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
fun ConsentScreen(onNext: () -> Unit, onBack: () -> Unit) {
    var consentGiven by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGray)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(DarkBlue, MediumBlue)
                    )
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = WhiteColor)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Consent Form", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        LinearProgressIndicator(
            progress = { 0.40f },
            modifier = Modifier.fillMaxWidth(),
            color = TealGreen,
            trackColor = Color(0xFFE0E0E0)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WhiteColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Patient Informed Consent", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "This screening is conducted by a trained primary health worker using the OralScan application to assist in early identification of potentially malignant oral disorders.",
                            color = TextGray, fontSize = 14.sp
                        )
                        Text("The following will be collected:", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        listOf(
                            "Personal and demographic information",
                            "Habit and medical history",
                            "Oral photographs of specific regions",
                            "Symptom information"
                        ).forEach {
                            Row(verticalAlignment = Alignment.Top) {
                                Text("• ", color = TealGreen, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Text(it, color = TextGray, fontSize = 14.sp)
                            }
                        }
                        Text(
                            "All information is confidential and used only for health assessment purposes. Results will be shared with the patient and relevant healthcare providers.",
                            color = TextGray, fontSize = 14.sp
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Checkbox(
                        checked = consentGiven,
                        onCheckedChange = { consentGiven = it },
                        colors = CheckboxDefaults.colors(checkedColor = TealGreen)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "I have explained the procedure to the patient and obtained verbal consent",
                        color = TextDark, fontSize = 14.sp
                    )
                }
            }

            Button(
                onClick = onNext,
                enabled = consentGiven,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TealGreen,
                    disabledContainerColor = Color(0xFFB0BEC5)
                )
            ) {
                Text("Continue", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }
        }
    }
}