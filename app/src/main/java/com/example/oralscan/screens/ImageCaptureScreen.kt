package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val oralRegions = listOf(
    Triple("Top of Tongue", "Ask patient to stick out their tongue. Capture the top surface.", Color(0xFFE91E63)),
    Triple("Under Tongue", "Ask patient to lift tongue upward. Capture the underside clearly.", Color(0xFF9C27B0)),
    Triple("Left Cheek", "Ask patient to open mouth wide. Capture the left inner cheek.", Color(0xFF3F51B5)),
    Triple("Right Cheek", "Ask patient to open mouth wide. Capture the right inner cheek.", Color(0xFF2196F3)),
    Triple("Upper Palate", "Ask patient to tilt head back and open mouth. Capture roof of mouth.", Color(0xFF009688)),
    Triple("Lower Gum", "Ask patient to lift lip. Capture the lower gum line and teeth base.", Color(0xFF4CAF50)),
    Triple("Lips", "Capture both inner and outer lip surfaces in relaxed position.", Color(0xFFFF5722)),
    Triple("Floor of Mouth", "Ask patient to lift tongue. Capture the floor area completely.", Color(0xFF795548)),
    Triple("Back of Tongue", "Ask patient to say Aah. Capture back tongue and throat area.", Color(0xFF607D8B)),
    Triple("Full Mouth", "Ask patient to open mouth fully. Capture overall oral cavity.", Color(0xFF1F3A5F))
)

@Composable
fun RegionIllustration(regionIndex: Int, color: Color) {
    val regionName = oralRegions[regionIndex].first
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.08f))
            .border(1.dp, color.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Medical cross icon using boxes
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(12.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
                Box(
                    modifier = Modifier
                        .width(12.dp)
                        .height(40.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = regionName,
                color = color,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Oral Region",
                color = color.copy(alpha = 0.6f),
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun ImageCaptureScreen(
    regionIndex: Int = 0,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val currentRegion = oralRegions[regionIndex]
    val regionName = currentRegion.first
    val regionInstruction = currentRegion.second
    val regionColor = currentRegion.third
    var imageCaptured by remember { mutableStateOf(false) }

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
                Column {
                    Text(
                        "Image Capture",
                        color = WhiteColor,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Region ${regionIndex + 1} of ${oralRegions.size}",
                        color = WhiteColor.copy(alpha = 0.7f),
                        fontSize = 13.sp
                    )
                }
            }
        }

        LinearProgressIndicator(
            progress = { (regionIndex + 1).toFloat() / oralRegions.size },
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
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WhiteColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            regionName,
                            color = TextDark,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            regionInstruction,
                            color = TextGray,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                        RegionIllustration(regionIndex, regionColor)
                    }
                }

                // Camera preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF1A1A2E))
                        .border(
                            2.dp,
                            if (imageCaptured) TealGreen else Color(0xFF444444),
                            RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Camera icon using box
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (imageCaptured)
                                        TealGreen.copy(alpha = 0.3f)
                                    else
                                        Color(0xFF333355)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .border(
                                        2.dp,
                                        if (imageCaptured) TealGreen else WhiteColor,
                                        RoundedCornerShape(12.dp)
                                    )
                            )
                        }
                        if (imageCaptured) {
                            Text(
                                "Image Captured Successfully",
                                color = TealGreen,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            Text(
                                regionName,
                                color = WhiteColor.copy(alpha = 0.7f),
                                fontSize = 13.sp
                            )
                            Text(
                                "Tap Capture to take photo",
                                color = WhiteColor.copy(alpha = 0.4f),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { imageCaptured = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (imageCaptured) Color(0xFF26A69A) else TealGreen
                    )
                ) {
                    Text(
                        if (imageCaptured) "Retake Image" else "Capture Image",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = WhiteColor
                    )
                }

                if (imageCaptured) {
                    Button(
                        onClick = onNext,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DarkBlue)
                    ) {
                        Text(
                            if (regionIndex < oralRegions.size - 1) "Next Region" else "Proceed to Symptoms",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = WhiteColor
                        )
                    }
                }
            }
        }
    }
}