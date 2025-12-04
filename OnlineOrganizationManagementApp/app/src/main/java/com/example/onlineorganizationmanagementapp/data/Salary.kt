package com.example.onlineorganizationmanagementapp.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "salaries",
    foreignKeys = [ForeignKey(entity = Employee::class,
        parentColumns = ["id"],
        childColumns = ["employeeId"],
        onDelete = ForeignKey.CASCADE)])
data class Salary(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val employeeId: Int,
    val amount: Double,
    val paymentDate: Date,
    val deductions: Double
)