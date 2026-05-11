package com.example.oralscan.screens

import android.content.Context
import android.os.Environment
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ReportScreen(
    patientName: String = "",
    patientId: String = "",
    age: String = "",
    gender: String = "",
    riskLevel: String = "Low",
    confidence: Float = 0.85f,
    recommendation: String = "",
    tobaccoUse: String = "Never",
    smoking: String = "Never",
    alcohol: String = "Never",
    symptoms: List<String> = emptyList(),
    onBack: () -> Unit,
    onExport: () -> Unit
) {
    val context = LocalContext.current
    var exportMessage by remember { mutableStateOf("") }
    val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

    val riskColor = when (riskLevel) {
        "High" -> HighRisk
        "Medium" -> MediumRisk
        else -> LowRisk
    }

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
                Text("Screening Report", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Report header
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WhiteColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("OralScan Report", color = DarkBlue, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(riskColor.copy(alpha = 0.1f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text("${riskLevel.uppercase()} RISK", color = riskColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Divider(color = Color(0xFFEEEEEE))
                    ReportRow("Patient ID", patientId.ifEmpty { "N/A" })
                    ReportRow("Patient Name", patientName.ifEmpty { "N/A" })
                    ReportRow("Age / Gender", "${age.ifEmpty { "N/A" }} / ${gender.ifEmpty { "N/A" }}")
                    ReportRow("Date", currentDate)
                    ReportRow("Confidence", "${(confidence * 100).toInt()}%")
                }
            }

            // Habit summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WhiteColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Habit History", color = TextDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Divider(color = Color(0xFFEEEEEE))
                    ReportRow("Tobacco Use", tobaccoUse)
                    ReportRow("Smoking", smoking)
                    ReportRow("Alcohol", alcohol)
                }
            }

            // Symptoms
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WhiteColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Reported Symptoms", color = TextDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Divider(color = Color(0xFFEEEEEE))
                    if (symptoms.isEmpty()) {
                        Text("No symptoms reported", color = TextGray, fontSize = 14.sp)
                    } else {
                        symptoms.forEach { symptom ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(androidx.compose.foundation.shape.CircleShape)
                                        .background(riskColor)
                                )
                                Text(symptom, color = TextGray, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }

            // Recommendation
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = riskColor.copy(alpha = 0.05f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Recommendation", color = TextDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(recommendation.ifEmpty { "Continue regular monitoring" }, color = TextGray, fontSize = 14.sp)
                }
            }

            if (exportMessage.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = LowRisk.copy(alpha = 0.1f))
                ) {
                    Text(
                        exportMessage,
                        modifier = Modifier.padding(16.dp),
                        color = LowRisk,
                        fontSize = 13.sp
                    )
                }
            }

            // Export button
            Button(
                onClick = {
                    exportReportToTxt(
                        context = context,
                        patientName = patientName,
                        patientId = patientId,
                        age = age,
                        gender = gender,
                        riskLevel = riskLevel,
                        confidence = confidence,
                        recommendation = recommendation,
                        tobaccoUse = tobaccoUse,
                        smoking = smoking,
                        alcohol = alcohol,
                        symptoms = symptoms,
                        date = currentDate
                    )
                    exportMessage = "Report saved to Downloads folder as OralScan_Report_${patientName.replace(" ", "_")}.txt"
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
            ) {
                Text("Download Report", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }

            OutlinedButton(
                onClick = onExport,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkBlue)
            ) {
                Text("Create Referral", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

fun exportReportToTxt(
    context: Context,
    patientName: String,
    patientId: String,
    age: String,
    gender: String,
    riskLevel: String,
    confidence: Float,
    recommendation: String,
    tobaccoUse: String,
    smoking: String,
    alcohol: String,
    symptoms: List<String>,
    date: String
) {
    try {
        val fileName = "OralScan_Report_${patientName.replace(" ", "_")}_$date.txt"
        val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val file = File(downloadsDir, fileName)

        val content = """
╔══════════════════════════════════════════╗
║           ORALSCAN SCREENING REPORT           ║
╚══════════════════════════════════════════╝

PATIENT INFORMATION
──────────────────────────────────────────
Patient ID    : $patientId
Patient Name  : $patientName
Age / Gender  : $age / $gender
Screening Date: $date

RISK ASSESSMENT
──────────────────────────────────────────
Risk Level    : $riskLevel RISK
Confidence    : ${(confidence * 100).toInt()}%

HABIT HISTORY
──────────────────────────────────────────
Tobacco Use   : $tobaccoUse
Smoking       : $smoking
Alcohol       : $alcohol

REPORTED SYMPTOMS
──────────────────────────────────────────
${if (symptoms.isEmpty()) "No symptoms reported" else symptoms.joinToString("\n") { "• $it" }}

RECOMMENDATION
──────────────────────────────────────────
$recommendation

──────────────────────────────────────────
Generated by OralScan - AI Assisted Oral Health Screening
For Primary Health Workers
        """.trimIndent()

        FileOutputStream(file).use { it.write(content.toByteArray()) }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}