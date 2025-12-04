package com.example.uoms.data.model

data class Trainer(
    val id: String = "",
    val trainerId: String = "", // New Trainer ID
    val name: String = "",
    val designation: String = "",
    val department: String = "",
    val skillDomain: String = "", // New: IT, Soft Skills, etc.
    val contactNumber: String = "",
    val email: String = "",
    val salary: Double = 0.0,
    val joiningDate: String = "",
    val bsdmId: String = "",
    val dailyClassHours: Int = 0, // New
    val kypCenterAllocation: String = "" // New
)
