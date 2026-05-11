package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(
    onStartNewScreening: () -> Unit,
    onNavigate: (String) -> Unit = {}
) {
    val drawerOpen = remember { mutableStateOf(false) }

    val recentScreenings = listOf(
        Triple("Rajesh Kumar", "10 mins ago", "Low"),
        Triple("Priya Sharma", "2 hours ago", "Medium"),
        Triple("Amit Patel", "5 hours ago", "Low"),
        Triple("Sunita Devi", "Yesterday", "High"),
        Triple("Mohan Das", "Yesterday", "Low"),
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().background(LightGray)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(colors = listOf(DarkBlue, MediumBlue))
                    )
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { drawerOpen.value = true }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = WhiteColor)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Dashboard", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Welcome, Health Worker", color = WhiteColor.copy(alpha = 0.7f), fontSize = 12.sp)
                    }
                    IconButton(onClick = { onNavigate("profile") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = WhiteColor)
                    }
                }
            }

            LazyColumn(modifier = Modifier.weight(1f)) {
                item {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Quick Actions", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(TealGreen, Color(0xFF26A69A))
                                    )
                                )
                                .clickable { onStartNewScreening() }
                                .padding(20.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("Start New Screening", color = WhiteColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                    Text("Begin a new patient assessment", color = WhiteColor.copy(alpha = 0.8f), fontSize = 13.sp)
                                }
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(WhiteColor.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("+", color = WhiteColor, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                item {
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Text("Statistics", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatCard(modifier = Modifier.weight(1f), title = "Today", value = "12", color = Color(0xFF1565C0))
                            StatCard(modifier = Modifier.weight(1f), title = "This Week", value = "47", color = TealGreen)
                        }
                    }
                }

                item {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Recent Screenings", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }

                items(recentScreenings.size) { index ->
                    val (name, time, risk) = recentScreenings[index]
                    PatientListItem(name = name, time = time, risk = risk)
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }
            }

            BottomNavigationBar(
                currentRoute = "dashboard",
                onNavigate = onNavigate
            )
        }

        // Side Drawer
        if (drawerOpen.value) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable { drawerOpen.value = false }
            )
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(280.dp)
                    .background(WhiteColor)
                    .padding(24.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                brush = Brush.verticalGradient(colors = listOf(DarkBlue, MediumBlue))
                            )
                            .padding(16.dp)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(WhiteColor.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("HW", color = WhiteColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Health Worker", color = WhiteColor, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("ID: HW001", color = WhiteColor.copy(alpha = 0.7f), fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    listOf(
                        "🏠" to "Dashboard",
                        "➕" to "New Screening",
                        "📋" to "Patient History",
                        "📊" to "Statistics",
                        "👤" to "Profile",
                        "ℹ️" to "About App",
                        "❓" to "Help & FAQ"
                    ).forEach { (icon, label) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    drawerOpen.value = false
                                    when (label) {
                                        "New Screening" -> onStartNewScreening()
                                        "Patient History" -> onNavigate("patient_history")
                                        "Statistics" -> onNavigate("statistics")
                                        "Profile" -> onNavigate("profile")
                                        else -> {}
                                    }
                                }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(icon, fontSize = 20.sp)
                            Text(label, color = TextDark, fontSize = 15.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(modifier: Modifier = Modifier, title: String, value: String, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = WhiteColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "📋", fontSize = 18.sp)
            }
            Column {
                Text(text = title, color = TextGray, fontSize = 12.sp)
                Text(
                    text = value,
                    color = TextDark,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun PatientListItem(name: String, time: String, risk: String) {
    val riskColor = when (risk) {
        "High" -> HighRisk
        "Medium" -> MediumRisk
        else -> LowRisk
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = WhiteColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(DarkBlue.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        name.first().toString(),
                        color = DarkBlue,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column {
                    Text(name, color = TextDark, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                    Text("🕐 $time", color = TextGray, fontSize = 12.sp)
                }
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(riskColor.copy(alpha = 0.15f))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(risk, color = riskColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}