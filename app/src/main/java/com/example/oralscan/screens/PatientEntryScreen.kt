package com.example.oralscan.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PatientEntryScreen(
    onNext: (String, String, String, String, String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var place by remember { mutableStateOf("") }
    var medicalHistory by remember { mutableStateOf("") }
    var patientId by remember { mutableStateOf("") }
    var contactError by remember { mutableStateOf("") }
    val genderOptions = listOf("Male", "Female", "Other")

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
                Text("Patient Entry", color = WhiteColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        LinearProgressIndicator(
            progress = { 0.15f },
            modifier = Modifier.fillMaxWidth(),
            color = TealGreen,
            trackColor = Color(0xFFE0E0E0)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Patient Information", color = TextDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)

            PatientTextField(value = patientId, onValueChange = { patientId = it }, label = "Patient ID", placeholder = "Enter patient ID")
            PatientTextField(value = firstName, onValueChange = { firstName = it }, label = "First Name", placeholder = "Enter first name")
            PatientTextField(value = lastName, onValueChange = { lastName = it }, label = "Last Name", placeholder = "Enter last name")
            PatientTextField(value = age, onValueChange = { age = it }, label = "Age", placeholder = "Enter age", keyboardType = KeyboardType.Number)

            Text("Gender", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                genderOptions.forEach { option ->
                    val isSelected = gender == option
                    Box(modifier = Modifier.weight(1f)) {
                        OutlinedButton(
                            onClick = { gender = option },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (isSelected) TealGreen else WhiteColor
                            )
                        ) {
                            Text(option, color = if (isSelected) WhiteColor else TextDark, fontSize = 13.sp)
                        }
                    }
                }
            }

            // Contact with validation
            Column {
                Text("Contact Number", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = contact,
                    onValueChange = {
                        contact = it
                        contactError = when {
                            it.length != 10 && it.isNotEmpty() -> "Phone number must be 10 digits"
                            !it.all { c -> c.isDigit() } && it.isNotEmpty() -> "Only numbers allowed"
                            else -> ""
                        }
                    },
                    placeholder = { Text("Enter 10-digit phone number", color = TextGray) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = contactError.isNotEmpty(),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color(0xFFE0E0E0),
                        focusedBorderColor = TealGreen,
                        unfocusedContainerColor = WhiteColor,
                        focusedContainerColor = WhiteColor,
                        errorBorderColor = HighRisk
                    )
                )
                if (contactError.isNotEmpty()) {
                    Text(contactError, color = HighRisk, fontSize = 11.sp)
                }
            }

            PatientTextField(value = place, onValueChange = { place = it }, label = "Place / Village", placeholder = "Enter place or village")

            Text("Medical History", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            OutlinedTextField(
                value = medicalHistory,
                onValueChange = { medicalHistory = it },
                placeholder = { Text("Enter any existing medical conditions", color = TextGray) },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedBorderColor = TealGreen,
                    unfocusedContainerColor = WhiteColor,
                    focusedContainerColor = WhiteColor
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (firstName.isNotEmpty() && lastName.isNotEmpty() &&
                        age.isNotEmpty() && gender.isNotEmpty() &&
                        contact.length == 10 && contactError.isEmpty()
                    ) {
                        onNext(patientId, firstName, lastName, age, gender, contact, place)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealGreen)
            ) {
                Text("Continue", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}