package com.example.uoms.ui.fee

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.uoms.data.model.Fee
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeeScreen(
    navController: NavController,
    viewModel: FeeViewModel = hiltViewModel()
) {
    var studentId by remember { mutableStateOf("") }
    var studentName by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var month by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }

    val feeList by viewModel.feeList.collectAsState()
    val operationState by viewModel.operationState.collectAsState()
    val context = LocalContext.current
    val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    LaunchedEffect(operationState) {
        when (operationState) {
            is FeeOperationState.Success -> {
                Toast.makeText(context, (operationState as FeeOperationState.Success).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            is FeeOperationState.Error -> {
                Toast.makeText(context, (operationState as FeeOperationState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Fees Management") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Collect Fee", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(value = studentId, onValueChange = { studentId = it }, label = { Text("Student ID") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = studentName, onValueChange = { studentName = it }, label = { Text("Student Name") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = amount, onValueChange = { amount = it }, label = { Text("Amount") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = month, onValueChange = { month = it }, label = { Text("Month") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year") }, modifier = Modifier.fillMaxWidth())
            
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val fee = Fee(
                        studentId = studentId,
                        studentName = studentName,
                        amount = amount.toDoubleOrNull() ?: 0.0,
                        month = month,
                        year = year,
                        date = currentDate
                    )
                    viewModel.collectFee(fee)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = operationState !is FeeOperationState.Loading
            ) {
                if (operationState is FeeOperationState.Loading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text("Collect Fee")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Recent Transactions", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(feeList) { fee ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Student: ${fee.studentName} (${fee.studentId})")
                            Text("Amount: ${fee.amount} - ${fee.month}/${fee.year}")
                            Text("Date: ${fee.date}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
