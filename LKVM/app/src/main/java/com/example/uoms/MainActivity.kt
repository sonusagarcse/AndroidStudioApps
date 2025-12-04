package com.example.uoms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.uoms.ui.theme.UomsTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.uoms.ui.navigation.Screen
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UomsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = Screen.Login.route) {
                        composable(Screen.Login.route) {
                            com.example.uoms.ui.auth.LoginScreen(navController = navController)
                        }
                        composable(Screen.Register.route) {
                            com.example.uoms.ui.auth.RegisterScreen(navController = navController)
                        }
                        composable(Screen.Home.route) {
                            val viewModel: com.example.uoms.ui.auth.AuthViewModel = androidx.hilt.navigation.compose.hiltViewModel()
                            com.example.uoms.ui.home.HomeScreen(
                                navController = navController,
                                onLogout = {
                                    // Handle logout
                                    // In a real app, call viewModel.logout()
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.Home.route) { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable(Screen.TraineeList.route) {
                            com.example.uoms.ui.trainee.TraineeListScreen(navController = navController)
                        }
                        composable(Screen.AddTrainee.route) {
                            com.example.uoms.ui.trainee.AddTraineeScreen(navController = navController)
                        }
                        composable(Screen.TrainerList.route) {
                            com.example.uoms.ui.trainer.TrainerListScreen(navController = navController)
                        }
                        composable(Screen.AddTrainer.route) {
                            com.example.uoms.ui.trainer.AddTrainerScreen(navController = navController)
                        }
                        composable(Screen.Attendance.route) {
                            com.example.uoms.ui.attendance.AttendanceScreen(navController = navController)
                        }
                        composable(Screen.Fees.route) {
                            com.example.uoms.ui.fee.FeeScreen(navController = navController)
                        }
                        composable(Screen.Notices.route) {
                            com.example.uoms.ui.notice.NoticeScreen(navController = navController)
                        }
                        composable(Screen.Reports.route) {
                            com.example.uoms.ui.report.ReportScreen(navController = navController)
                        }
                        composable(Screen.Lms.route) {
                            com.example.uoms.ui.lms.LmsScreen(navController = navController)
                        }
                        composable(Screen.Exam.route) {
                            com.example.uoms.ui.exam.ExamScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
