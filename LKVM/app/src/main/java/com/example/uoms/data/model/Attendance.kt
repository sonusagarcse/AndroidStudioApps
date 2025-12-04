package com.example.uoms.data.model

data class Attendance(
    val id: String = "",
    val date: String = "",
    val personId: String = "",
    val personName: String = "",
    val type: String = "Trainee", // Trainee or Trainer
    val status: String = "Present", // Present, Absent, Leave, Holiday, Training Completed
    val timestamp: Long = System.currentTimeMillis()
)

enum class AttendanceStatus {
    Present,
    Absent,
    Leave,
    Holiday,
    TrainingCompleted
}
