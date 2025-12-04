package com.example.onlineorganizationmanagementapp

import android.app.Application
import com.example.onlineorganizationmanagementapp.data.AppDatabase
import com.example.onlineorganizationmanagementapp.data.EmployeeRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class OrganizationApplication : Application() {
    val applicationScope = CoroutineScope(SupervisorJob())

    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { EmployeeRepository(database.employeeDao()) }
}