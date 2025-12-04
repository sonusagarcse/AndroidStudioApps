package com.example.uoms.ui.exam

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.uoms.data.model.Exam
import com.example.uoms.data.model.Question

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamScreen(
    navController: NavController,
    viewModel: ExamViewModel = hiltViewModel(),
    userRole: String = "TRAINEE" // "ADMIN", "TRAINER", "TRAINEE"
) {
    var showCreateExamDialog by remember { mutableStateOf(false) }
    val exams by viewModel.exams.collectAsState()
    val operationState by viewModel.operationState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadExams(userRole)
    }

    LaunchedEffect(operationState) {
        when (operationState) {
            is ExamOperationState.Success -> {
                Toast.makeText(context, (operationState as ExamOperationState.Success).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
                showCreateExamDialog = false
            }
            is ExamOperationState.Error -> {
                Toast.makeText(context, (operationState as ExamOperationState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Online Exams") }) },
        floatingActionButton = {
            if (userRole == "ADMIN" || userRole == "TRAINER") {
                FloatingActionButton(onClick = { showCreateExamDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Create Exam")
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Available Exams", style = MaterialTheme.typography.titleMedium)
            LazyColumn {
                items(exams) { exam ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        onClick = { 
                            // Navigate to Take Exam Screen (Not implemented in this snippet)
                            Toast.makeText(context, "Starting Exam: ${exam.title}", Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(exam.title, style = MaterialTheme.typography.titleMedium)
                            Text("Duration: ${exam.durationMinutes} mins | Marks: ${exam.totalMarks}", style = MaterialTheme.typography.bodyMedium)
                            Text(exam.description, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }

    if (showCreateExamDialog) {
        CreateExamDialog(
            onDismiss = { showCreateExamDialog = false },
            onConfirm = { title, desc, duration ->
                // Simplified creation: Creates an exam with 1 dummy question
                val exam = Exam(
                    title = title,
                    description = desc,
                    durationMinutes = duration.toIntOrNull() ?: 60,
                    questions = listOf(
                        Question(id = "q1", text = "Sample Question?", options = listOf("A", "B", "C", "D"), correctOptionIndex = 0)
                    ),
                    targetAudience = "TRAINEE",
                    createdBy = "ADMIN" // Should come from Auth
                )
                viewModel.createExam(exam)
            }
        )
    }
}

@Composable
fun CreateExamDialog(onDismiss: () -> Unit, onConfirm: (String, String, String) -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("60") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create New Exam") },
        text = {
            Column {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Exam Title") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration (mins)") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(title, description, duration) }) { Text("Create") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
