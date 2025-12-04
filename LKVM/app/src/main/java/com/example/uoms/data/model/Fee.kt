package com.example.uoms.data.model

data class Fee(
    val id: String = "",
    val studentId: String = "",
    val studentName: String = "",
    val amount: Double = 0.0,
    val month: String = "",
    val year: String = "",
    val status: String = "Paid", // Paid, Pending
    val date: String = "",
    val receiptNumber: String = ""
)
