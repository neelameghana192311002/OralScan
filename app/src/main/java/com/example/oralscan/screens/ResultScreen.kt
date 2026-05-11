package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ResultScreen(
    riskLevel: String = "Low",
    confidence: Float = 0.85f,
    patientName: String = "",
    onViewReport: () -> Unit,
    onNewScreening: () -> Unit
) {
    val riskColor = when (riskLevel) {
        "High" -> HighRisk
        "Medium" -> MediumRisk
        else -> LowRisk
    }
    val riskEmoji = when (riskLevel) {
        "High" -> "🔴"
        "Medium" -> "🟡"
        else -> "🟢"
    }
    val riskMessage = when (riskLevel) {
        "High" -> "Immediate referral to dental specialist recommended"
        "Medium" -> "Follow-up screening recommended within 2 weeks"
        else -> "Continue regular monitoring every 3 months"
    }
    val recommendations = when (riskLevel) {
        "High" -> listOf(
            "Refer immediately to dental oncologist",
            "Schedule biopsy if lesion present",
            "Advise complete cessation of tobacco/alcohol",
            "Document and photograph all lesions",
            "Follow up within 48 hours"
        )
        "Medium" -> listOf(
            "Schedule follow-up within 2 weeks",
            "Advise reduction of tobacco/alcohol use",
            "Monitor lesion size and color changes",
            "Refer to dentist for professional evaluation",
            "Educate patient about warning signs"
        )
        else -> listOf(
            "Continue regular oral health monitoring",
            "Advise good oral hygiene practices",
            "Schedule next screening in 3 months",
            "Educate on risk factors and prevention",
            "Encourage tobacco/alcohol cessation if applicable"
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(LightGray)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(brush = Brush.verticalGradient(colors = listOf(DarkBlue, MediumBlue)))
                .padding(16.dp)
        ) {
            Text("Screening Results", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (patientName.isNotEmpty()) {
                Text("Patient: $patientName", color = TextGray, fontSize = 14.sp)
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WhiteColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(riskEmoji, fontSize = 48.sp)
                    Text("$riskLevel Risk", color = riskColor, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(riskColor.copy(alpha = 0.1f))
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Text(
                            "Confidence: ${(confidence * 100).toInt()}%",
                            color = riskColor, fontSize = 14.sp, fontWeight = FontWeight.Bold
                        )
                    }
                    Text(riskMessage, color = TextGray, fontSize = 14.sp, textAlign = TextAlign.Center)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WhiteColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Recommendations", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    recommendations.forEach { rec ->
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .offset(y = 6.dp)
                                    .clip(androidx.compose.foundation.shape.CircleShape)
                                    .background(riskColor)
                            )
                            Text(rec, color = TextGray, fontSize = 14.sp)
                        }
                    }
                }
            }

            Button(
                onClick = onViewReport,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
            ) {
                Text("View Full Report", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }

            OutlinedButton(
                onClick = onNewScreening,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkBlue)
            ) {
                Text("Start New Screening", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}