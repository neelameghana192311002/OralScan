package com.example.oralscan.network

object RiskCalculator {

    data class RiskResult(
        val level: String,
        val confidence: Float,
        val recommendation: String
    )

    fun calculateRisk(
        tobaccoUse: String,
        smoking: String,
        alcohol: String,
        paan: String,
        gutkha: String,
        symptoms: List<String>,
        canOpenMouth: Boolean,
        mouthOpeningMm: Int = 40
    ): RiskResult {
        var score = 0

        // Habit scoring
        if (tobaccoUse == "Current") score += 25
        else if (tobaccoUse == "Past") score += 10

        if (smoking == "Current") score += 20
        else if (smoking == "Past") score += 8

        if (alcohol == "Current") score += 15
        else if (alcohol == "Past") score += 5

        if (paan == "Current") score += 20
        else if (paan == "Past") score += 8

        if (gutkha == "Current") score += 25
        else if (gutkha == "Past") score += 10

        // Symptom scoring
        val highRiskSymptoms = listOf(
            "White patches in mouth",
            "Red patches in mouth",
            "Non-healing ulcer",
            "Lump or swelling",
            "Neck swelling"
        )
        val mediumRiskSymptoms = listOf(
            "Burning sensation",
            "Difficulty swallowing",
            "Numbness in mouth",
            "Bleeding gums",
            "Change in voice",
            "Ear pain"
        )

        symptoms.forEach { symptom ->
            when {
                highRiskSymptoms.contains(symptom) -> score += 20
                mediumRiskSymptoms.contains(symptom) -> score += 10
            }
        }

        // Trismus scoring
        if (!canOpenMouth) score += 30
        if (mouthOpeningMm < 35) score += 20
        else if (mouthOpeningMm < 40) score += 10

        // Calculate risk level
        return when {
            score >= 80 -> RiskResult(
                level = "High",
                confidence = minOf(0.95f, 0.75f + (score - 80) * 0.001f),
                recommendation = "Immediate referral to dental oncologist required. Schedule biopsy. Advise complete cessation of all habits."
            )
            score >= 40 -> RiskResult(
                level = "Medium",
                confidence = minOf(0.85f, 0.65f + (score - 40) * 0.001f),
                recommendation = "Schedule follow-up within 2 weeks. Advise reduction of tobacco and alcohol use. Monitor lesion changes."
            )
            else -> RiskResult(
                level = "Low",
                confidence = minOf(0.92f, 0.80f + (100 - score) * 0.001f),
                recommendation = "Continue regular monitoring every 3 months. Educate on risk factors and oral hygiene."
            )
        }
    }
}