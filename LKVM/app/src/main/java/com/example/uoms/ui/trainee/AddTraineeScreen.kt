package com.example.uoms.ui.trainee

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
import com.example.uoms.data.model.Trainee
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTraineeScreen(
    navController: NavController,
    viewModel: TraineeViewModel = hiltViewModel()
) {
    var bsdmId by remember { mutableStateOf("") }
    var kypId by remember { mutableStateOf("") }
    var aadhaarNumber by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var fatherName by remember { mutableStateOf("") }
    var kypCourseModule by remember { mutableStateOf("KYP") }
    var batchTime by remember { mutableStateOf("") }
    var contactNumber by remember { mutableStateOf("") }
    var securityDepositAmount by remember { mutableStateOf("1000") } // Default 1000
    var isSecurityDepositPaid by remember { mutableStateOf(false) }
    var enrollmentDate by remember { mutableStateOf(SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())) }

    val operationState by viewModel.operationState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(operationState) {
        when (operationState) {
            is TraineeOperationState.Success -> {
                Toast.makeText(context, (operationState as TraineeOperationState.Success).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
                navController.popBackStack()
            }
            is TraineeOperationState.Error -> {
                Toast.makeText(context, (operationState as TraineeOperationState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Add New Trainee") })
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
            OutlinedTextField(value = fatherName, onValueChange = { fatherName = it }, label = { Text("Father's Name") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = contactNumber, 
                onValueChange = { if (it.all { char -> char.isDigit() }) contactNumber = it }, 
                label = { Text("Contact Number") }, 
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = aadhaarNumber, 
                onValueChange = { if (it.all { char -> char.isDigit() }) aadhaarNumber = it }, 
                label = { Text("Aadhaar Number") }, 
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            Text("KYP Details", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = bsdmId, onValueChange = { bsdmId = it }, label = { Text("BSDM Registration ID") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = kypId, onValueChange = { kypId = it }, label = { Text("KYP ID") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = kypCourseModule, onValueChange = { kypCourseModule = it }, label = { Text("Course Module (KYP/BS-CIT)") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = batchTime, onValueChange = { batchTime = it }, label = { Text("Batch Time (e.g. 6-8 AM)") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = enrollmentDate, onValueChange = { enrollmentDate = it }, label = { Text("Enrollment Date (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())

            Spacer(modifier = Modifier.height(16.dp))
            Text("Fees & Security Deposit", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = securityDepositAmount, 
                onValueChange = { }, // Read only as per KYP rules usually fixed
                label = { Text("Security Deposit (Fixed)") }, 
                modifier = Modifier.fillMaxWidth(),
                enabled = false
            )
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = isSecurityDepositPaid, onCheckedChange = { isSecurityDepositPaid = it })
                Text("Security Deposit Paid (₹1000)")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (name.isBlank() || bsdmId.isBlank() || kypId.isBlank()) {
                        Toast.makeText(context, "Name, BSDM ID and KYP ID are required", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    
                    val trainee = Trainee(
                        bsdmId = bsdmId,
                        kypId = kypId,
                        aadhaarNumber = aadhaarNumber,
                        name = name,
                        fatherName = fatherName,
                        kypCourseModule = kypCourseModule,
                        batchTime = batchTime,
                        contactNumber = contactNumber,
                        enrollmentDate = enrollmentDate,
                        securityDepositAmount = 1000.0,
                        securityDepositPaid = isSecurityDepositPaid
                    )
                    viewModel.addTrainee(trainee)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = operationState !is TraineeOperationState.Loading
            ) {
                if (operationState is TraineeOperationState.Loading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text("Register Trainee")
                }
            }
        }
    }
}
