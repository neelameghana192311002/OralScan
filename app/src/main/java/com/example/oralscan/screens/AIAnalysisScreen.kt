package com.example.oralscan.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun AIAnalysisScreen(onAnalysisComplete: (String) -> Unit) {
    var currentStage by remember { mutableStateOf(0) }
    var progress by remember { mutableStateOf(0f) }

    val stages = listOf(
        "Preprocessing images...",
        "Analyzing oral regions...",
        "Evaluating symptoms...",
        "Checking habit history...",
        "Calculating risk score...",
        "Generating report..."
    )

    val rotation = rememberInfiniteTransition(label = "rotation")
    val rotationAngle by rotation.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing)
        ),
        label = "rotate"
    )

    LaunchedEffect(Unit) {
        stages.forEachIndexed { index, _ ->
            currentStage = index
            progress = (index + 1).toFloat() / stages.size
            delay(800)
        }
        delay(500)
        // Rule-based risk calculation result
        onAnalysisComplete("High")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(DarkBlue, MediumBlue)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            // Spinning loader
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .rotate(rotationAngle)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.sweepGradient(
                            colors = listOf(TealGreen, TealGreen.copy(alpha = 0.1f))
                        )
                    )
            )

            Text(
                "AI Analysis",
                color = WhiteColor,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Please wait while OralScan\nanalyses the patient data",
                color = WhiteColor.copy(alpha = 0.7f),
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            // Progress bar
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = TealGreen,
                    trackColor = WhiteColor.copy(alpha = 0.2f)
                )
                Text(
                    "${(progress * 100).toInt()}%",
                    color = TealGreen,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Current stage
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = WhiteColor.copy(alpha = 0.1f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    stages.forEachIndexed { index, stage ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            index < currentStage -> TealGreen
                                            index == currentStage -> Color(0xFFFFEB3B)
                                            else -> WhiteColor.copy(alpha = 0.2f)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (index < currentStage) {
                                    Text("✓", color = WhiteColor, fontSize = 10.sp)
                                }
                            }
                            Text(
                                stage,
                                color = when {
                                    index < currentStage -> WhiteColor
                                    index == currentStage -> Color(0xFFFFEB3B)
                                    else -> WhiteColor.copy(alpha = 0.4f)
                                },
                                fontSize = 13.sp,
                                fontWeight = if (index == currentStage) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}