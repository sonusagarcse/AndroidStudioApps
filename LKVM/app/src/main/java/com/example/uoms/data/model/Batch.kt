package com.example.uoms.data.model

data class Batch(
    val id: String = "",
    val name: String = "", // e.g., "KYP-DEC-2025-B1"
    val trainerId: String = "",
    val traineeIds: List<String> = emptyList(),
    val schedule: String = "", // e.g., "Mon-Fri, 10 AM - 12 PM"
    val courseModule: String = "KYP"
)
