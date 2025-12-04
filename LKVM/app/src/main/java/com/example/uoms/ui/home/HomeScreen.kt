package com.example.uoms.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.uoms.ui.navigation.Screen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    onLogout: () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                Text("UOMS Menu", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Dashboard") },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(imageVector = Icons.Default.Home, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Trainees") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.TraineeList.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.Person, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Trainers") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.TrainerList.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.Face, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Attendance") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Attendance.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.DateRange, contentDescription = null) }
                )
                 NavigationDrawerItem(
                    label = { Text("Fees") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Fees.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.AttachMoney, contentDescription = null) }
                )
                 NavigationDrawerItem(
                    label = { Text("Notices") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Notices.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.Notifications, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Reports") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Reports.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.Info, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("LMS") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Lms.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.School, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Exams") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        navController.navigate(Screen.Exam.route)
                    },
                    icon = { Icon(imageVector = Icons.Default.Quiz, contentDescription = null) }
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Logout") },
                    selected = false,
                    onClick = { 
                        scope.launch { drawerState.close() }
                        onLogout()
                    },
                    icon = { Icon(imageVector = Icons.Default.ExitToApp, contentDescription = null) }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("UOMS Dashboard") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) { contentPadding ->
            Column(
                modifier = Modifier
                    .padding(contentPadding)
                    .padding(16.dp)
            ) {
                Text("Welcome to UOMS", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(16.dp))
                // Dashboard content (stats, quick links) can go here
                DashboardGrid(navController)
            }
        }
    }
}

@Composable
fun DashboardGrid(navController: NavController) {
    // KYP Dashboard Grid
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("KYP Center Overview", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(8.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            DashboardCard("Total Trainees", Icons.Default.Person, "120") { navController.navigate(Screen.TraineeList.route) }
            DashboardCard("Trainers", Icons.Default.Face, "8") { navController.navigate(Screen.TrainerList.route) }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            DashboardCard("Active Batches", Icons.Default.DateRange, "4") { }
            DashboardCard("Exam Eligible", Icons.Default.CheckCircle, "45") { }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            DashboardCard("Pending Certs", Icons.Default.Description, "12") { navController.navigate(Screen.Reports.route) }
            DashboardCard("Refunds Pending", Icons.Default.AttachMoney, "5") { navController.navigate(Screen.Reports.route) }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            DashboardCard("Attendance", Icons.Default.EventAvailable, "85%") { navController.navigate(Screen.Attendance.route) }
            DashboardCard("Notices", Icons.Default.Notifications, "3") { navController.navigate(Screen.Notices.route) }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            DashboardCard("LMS", Icons.Default.School) { navController.navigate(Screen.Lms.route) }
            DashboardCard("Exams", Icons.Default.Quiz) { navController.navigate(Screen.Exam.route) }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, count: String = "", onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .size(160.dp)
            .padding(4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(40.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            if (count.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = count, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}
