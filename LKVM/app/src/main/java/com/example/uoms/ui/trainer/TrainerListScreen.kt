package com.example.uoms.ui.trainer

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
fun TrainerListScreen(
    navController: NavController,
    viewModel: TrainerViewModel = hiltViewModel()
) {
    val trainers by viewModel.trainers.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Trainers List") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.AddTrainer.route) }) {
                Icon(Icons.Default.Add, contentDescription = "Add Trainer")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(trainers) { trainer ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = trainer.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = "Designation: ${trainer.designation}", style = MaterialTheme.typography.bodyMedium)
                        if (trainer.bsdmId.isNotEmpty()) {
                            Text(text = "BSDM ID: ${trainer.bsdmId}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
