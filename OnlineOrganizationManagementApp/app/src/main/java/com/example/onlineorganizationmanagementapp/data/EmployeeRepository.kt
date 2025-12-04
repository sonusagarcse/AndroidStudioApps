package com.example.onlineorganizationmanagementapp.data

import kotlinx.coroutines.flow.Flow

class EmployeeRepository(private val employeeDao: EmployeeDao) {

    val allEmployees: Flow<List<Employee>> = employeeDao.getAllEmployees()

    suspend fun insert(employee: Employee) {
        employeeDao.insert(employee)
    }
}