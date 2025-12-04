package com.example.uoms.data.model

data class Exam(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val durationMinutes: Int = 60,
    val totalMarks: Int = 100,
    val passingMarks: Int = 40,
    val questions: List<Question> = emptyList(),
    val targetAudience: String = "TRAINEE", // TRAINEE or TRAINER
    val createdBy: String = "", // Admin or Trainer ID
    val isActive: Boolean = true
)

data class Question(
    val id: String = "",
    val text: String = "",
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int = 0,
    val marks: Int = 1
)
