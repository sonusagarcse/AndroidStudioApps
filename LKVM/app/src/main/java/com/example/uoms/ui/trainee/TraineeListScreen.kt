package com.example.uoms.ui.trainee

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.uoms.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TraineeListScreen(
    navController: NavController,
    viewModel: TraineeViewModel = hiltViewModel()
) {
    val trainees by viewModel.trainees.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Trainees List") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.AddTrainee.route) }) {
                Icon(Icons.Default.Add, contentDescription = "Add Trainee")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(trainees) { trainee ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = trainee.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = "BSDM ID: ${trainee.bsdmId}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = "Course: ${trainee.kypCourseModule} | Batch: ${trainee.batchTime}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
