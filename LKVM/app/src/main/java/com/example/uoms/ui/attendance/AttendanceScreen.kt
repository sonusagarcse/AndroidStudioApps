package com.example.uoms.ui.attendance

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.uoms.data.model.Attendance
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceScreen(
    navController: NavController,
    viewModel: AttendanceViewModel = hiltViewModel()
) {
    var personId by remember { mutableStateOf("") }
    var personName by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("Student") } // Student or Staff
    var status by remember { mutableStateOf("Present") } // Present, Absent, Leave

    val operationState by viewModel.operationState.collectAsState()
    val context = LocalContext.current
    val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    LaunchedEffect(operationState) {
        when (operationState) {
            is AttendanceOperationState.Success -> {
                Toast.makeText(context, (operationState as AttendanceOperationState.Success).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            is AttendanceOperationState.Error -> {
                Toast.makeText(context, (operationState as AttendanceOperationState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Attendance") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Mark Attendance for $currentDate", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(value = personId, onValueChange = { personId = it }, label = { Text("Person ID") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = personName, onValueChange = { personName = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            
            // Simple Dropdown or Radio for Type (Student/Staff) - Simplified as TextFields for now or RadioButtons
            Row {
                RadioButton(selected = type == "Student", onClick = { type = "Student" })
                Text("Student", modifier = Modifier.align(androidx.compose.ui.Alignment.CenterVertically))
                Spacer(modifier = Modifier.width(16.dp))
                RadioButton(selected = type == "Staff", onClick = { type = "Staff" })
                Text("Staff", modifier = Modifier.align(androidx.compose.ui.Alignment.CenterVertically))
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            // Status
            Row {
                RadioButton(selected = status == "Present", onClick = { status = "Present" })
                Text("Present", modifier = Modifier.align(androidx.compose.ui.Alignment.CenterVertically))
                Spacer(modifier = Modifier.width(16.dp))
                RadioButton(selected = status == "Absent", onClick = { status = "Absent" })
                Text("Absent", modifier = Modifier.align(androidx.compose.ui.Alignment.CenterVertically))
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val attendance = Attendance(
                        date = currentDate,
                        personId = personId,
                        personName = personName,
                        type = type,
                        status = status
                    )
                    viewModel.markAttendance(attendance)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = operationState !is AttendanceOperationState.Loading
            ) {
                if (operationState is AttendanceOperationState.Loading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text("Mark Attendance")
                }
            }
        }
    }
}
