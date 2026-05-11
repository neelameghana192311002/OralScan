package com.example.oralscan.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.oralscan.network.RiskCalculator
import com.example.oralscan.screens.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Shared state across screens
    var riskResult by remember { mutableStateOf("Low") }
    var riskConfidence by remember { mutableStateOf(0.85f) }
    var riskRecommendation by remember { mutableStateOf("") }

    // Patient data
    var patientFirstName by remember { mutableStateOf("") }
    var patientLastName by remember { mutableStateOf("") }
    var patientAge by remember { mutableStateOf("") }
    var patientGender by remember { mutableStateOf("") }
    var patientContact by remember { mutableStateOf("") }
    var patientPlace by remember { mutableStateOf("") }
    var patientId by remember { mutableStateOf("") }

    // Habit data
    var tobaccoUse by remember { mutableStateOf("Never") }
    var smoking by remember { mutableStateOf("Never") }
    var alcohol by remember { mutableStateOf("Never") }
    var paan by remember { mutableStateOf("Never") }
    var gutkha by remember { mutableStateOf("Never") }

    // Symptoms
    var selectedSymptoms by remember { mutableStateOf(listOf<String>()) }

    // Trismus
    var canOpenMouth by remember { mutableStateOf(true) }
    var mouthOpeningMm by remember { mutableStateOf(40) }

    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(onNavigateToLogin = {
                navController.navigate("login") {
                    popUpTo("splash") { inclusive = true }
                }
            })
        }

        composable("login") {
            LoginScreen(onLoginSuccess = {
                navController.navigate("dashboard") {
                    popUpTo("login") { inclusive = true }
                }
            })
        }

        composable("dashboard") {
            DashboardScreen(
                onStartNewScreening = { navController.navigate("patient_entry") },
                onNavigate = { route -> navController.navigate(route) }
            )
        }

        composable("patient_entry") {
            PatientEntryScreen(
                onNext = { id, firstName, lastName, age, gender, contact, place ->
                    patientId = id
                    patientFirstName = firstName
                    patientLastName = lastName
                    patientAge = age
                    patientGender = gender
                    patientContact = contact
                    patientPlace = place
                    navController.navigate("habit_history")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("habit_history") {
            HabitHistoryScreen(
                onNext = { tb, sm, al, pa, gu ->
                    tobaccoUse = tb
                    smoking = sm
                    alcohol = al
                    paan = pa
                    gutkha = gu
                    navController.navigate("consent")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("consent") {
            ConsentScreen(
                onNext = { navController.navigate("trismus") },
                onBack = { navController.popBackStack() }
            )
        }

        composable("trismus") {
            TrismusScreen(
                onNext = { canOpen, mmOpening ->
                    canOpenMouth = canOpen
                    mouthOpeningMm = mmOpening
                    navController.navigate("image_capture_0")
                },
                onBack = { navController.popBackStack() }
            )
        }

        for (i in 0..9) {
            composable("image_capture_$i") {
                ImageCaptureScreen(
                    regionIndex = i,
                    onNext = {
                        if (i < 9) navController.navigate("image_capture_${i + 1}")
                        else navController.navigate("symptoms")
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }

        composable("symptoms") {
            SymptomsScreen(
                onNext = { symptoms ->
                    selectedSymptoms = symptoms
                    // Calculate risk here!
                    val result = RiskCalculator.calculateRisk(
                        tobaccoUse = tobaccoUse,
                        smoking = smoking,
                        alcohol = alcohol,
                        paan = paan,
                        gutkha = gutkha,
                        symptoms = symptoms,
                        canOpenMouth = canOpenMouth,
                        mouthOpeningMm = mouthOpeningMm
                    )
                    riskResult = result.level
                    riskConfidence = result.confidence
                    riskRecommendation = result.recommendation
                    navController.navigate("ai_analysis")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("ai_analysis") {
            AIAnalysisScreen(
                onAnalysisComplete = {
                    navController.navigate("result") {
                        popUpTo("ai_analysis") { inclusive = true }
                    }
                }
            )
        }

        composable("result") {
            ResultScreen(
                riskLevel = riskResult,
                confidence = riskConfidence,
                patientName = "$patientFirstName $patientLastName",
                onViewReport = { navController.navigate("report") },
                onNewScreening = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("report") {
            ReportScreen(
                patientName = "$patientFirstName $patientLastName",
                patientId = patientId,
                age = patientAge,
                gender = patientGender,
                riskLevel = riskResult,
                confidence = riskConfidence,
                recommendation = riskRecommendation,
                tobaccoUse = tobaccoUse,
                smoking = smoking,
                alcohol = alcohol,
                symptoms = selectedSymptoms,
                onBack = { navController.popBackStack() },
                onExport = { navController.navigate("referral") }
            )
        }

        composable("referral") {
            ReferralScreen(onBack = { navController.popBackStack() })
        }

        composable("patient_history") {
            PatientHistoryScreen(onBack = { navController.popBackStack() })
        }

        composable("statistics") {
            StatisticsScreen(onBack = { navController.popBackStack() })
        }

        composable("profile") {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }
    }
}