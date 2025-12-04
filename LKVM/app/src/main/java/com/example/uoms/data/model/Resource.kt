package com.example.uoms.data.model

data class Resource(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val url: String = "", // Link to PDF/Video
    val batchId: String = "",
    val uploadedBy: String = "", // Trainer ID
    val timestamp: Long = System.currentTimeMillis()
)
