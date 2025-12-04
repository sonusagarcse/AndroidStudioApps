package com.example.uoms.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object TraineeList : Screen("trainee_list")
    object AddTrainee : Screen("add_trainee")
    object TrainerList : Screen("trainer_list")
    object AddTrainer : Screen("add_trainer")
    object Attendance : Screen("attendance")
    object Fees : Screen("fees")
    object Notices : Screen("notices")
    object Reports : Screen("reports")
    object Lms : Screen("lms")
    object Exam : Screen("exam")
}
