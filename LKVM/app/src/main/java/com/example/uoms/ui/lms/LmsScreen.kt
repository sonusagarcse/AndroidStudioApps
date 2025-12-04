package com.example.uoms.ui.lms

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
import com.example.uoms.data.model.Batch
import com.example.uoms.data.model.Resource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LmsScreen(
    navController: NavController,
    viewModel: LmsViewModel = hiltViewModel()
) {
    var showAddBatchDialog by remember { mutableStateOf(false) }
    var showAddResourceDialog by remember { mutableStateOf(false) }
    val batches by viewModel.batches.collectAsState()
    val resources by viewModel.resources.collectAsState()
    val operationState by viewModel.operationState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadBatches()
    }

    LaunchedEffect(operationState) {
        when (operationState) {
            is LmsOperationState.Success -> {
                Toast.makeText(context, (operationState as LmsOperationState.Success).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
                showAddBatchDialog = false
                showAddResourceDialog = false
            }
            is LmsOperationState.Error -> {
                Toast.makeText(context, (operationState as LmsOperationState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetOperationState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("LMS - Batches & Resources") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddBatchDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Batch")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Active Batches", style = MaterialTheme.typography.titleMedium)
            LazyColumn {
                items(batches) { batch ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        onClick = { viewModel.loadResources(batch.id) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(batch.name, style = MaterialTheme.typography.titleMedium)
                            Text("Schedule: ${batch.schedule}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Text("Resources (Tap a batch to view)", style = MaterialTheme.typography.titleMedium)
             LazyColumn {
                items(resources) { resource ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(resource.title, style = MaterialTheme.typography.titleMedium)
                            Text(resource.description, style = MaterialTheme.typography.bodyMedium)
                            Text("Link: ${resource.url}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }

    if (showAddBatchDialog) {
        AddBatchDialog(
            onDismiss = { showAddBatchDialog = false },
            onConfirm = { name, schedule ->
                viewModel.createBatch(Batch(name = name, schedule = schedule))
            }
        )
    }
}

@Composable
fun AddBatchDialog(onDismiss: () -> Unit, onConfirm: (String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var schedule by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create New Batch") },
        text = {
            Column {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Batch Name") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = schedule, onValueChange = { schedule = it }, label = { Text("Schedule") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(name, schedule) }) { Text("Create") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
