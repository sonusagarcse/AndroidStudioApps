package com.example.uoms.data.model

data class Notice(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val date: String = "",
    val author: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
