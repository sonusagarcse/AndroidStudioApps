package com.example.uoms.ui.trainer

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.uoms.data.model.Trainer
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTrainerScreen(
    navController: NavController,
    viewModel: TrainerViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var trainerId by remember { mutableStateOf("") }
    var designation by remember { mutableStateOf("LF") } // Learning Facilitator
    var skillDomain by remember { mutableStateOf("IT Skills") } // IT, Soft Skills, etc
    var kypCenterAllocation by remember { mutableStateOf("") }
    var contactNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var dailyClassHours by remember { mutableStateOf("") }
    var salary by remember { mutableStateOf("") }

    val operationState by viewModel.operationState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(operationState) {
        when (operationState) {
            is TrainerOperationState.Success -> {
                Toast.makeText(context, (operationState as TrainerOperationState.Success).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
                navController.popBackStack()
            }
            is TrainerOperationState.Error -> {
                Toast.makeText(context, (operationState as TrainerOperationState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Add New Trainer") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Personal Details", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = contactNumber, 
                onValueChange = { if (it.all { char -> char.isDigit() }) contactNumber = it }, 
                label = { Text("Contact Number") }, 
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
            
            Spacer(modifier = Modifier.height(16.dp))
            Text("Professional Details", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = trainerId, onValueChange = { trainerId = it }, label = { Text("Trainer ID") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = designation, onValueChange = { designation = it }, label = { Text("Designation (LF/Center Manager)") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = skillDomain, onValueChange = { skillDomain = it }, label = { Text("Skill Domain (IT/Soft Skills)") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = kypCenterAllocation, onValueChange = { kypCenterAllocation = it }, label = { Text("KYP Center Allocation") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = dailyClassHours, 
                onValueChange = { if (it.all { char -> char.isDigit() }) dailyClassHours = it }, 
                label = { Text("Daily Class Hours") }, 
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = salary, 
                onValueChange = { if (it.all { char -> char.isDigit() || char == '.' }) salary = it }, 
                label = { Text("Salary") }, 
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (name.isBlank() || trainerId.isBlank()) {
                        Toast.makeText(context, "Name and Trainer ID are required", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    
                    val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                    val trainer = Trainer(
                        trainerId = trainerId,
                        name = name,
                        designation = designation,
                        skillDomain = skillDomain,
                        kypCenterAllocation = kypCenterAllocation,
                        contactNumber = contactNumber,
                        email = email,
                        dailyClassHours = dailyClassHours.toIntOrNull() ?: 0,
                        salary = salary.toDoubleOrNull() ?: 0.0,
                        joiningDate = currentDate
                    )
                    viewModel.addTrainer(trainer)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = operationState !is TrainerOperationState.Loading
            ) {
                if (operationState is TrainerOperationState.Loading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text("Register Trainer")
                }
            }
        }
    }
}
