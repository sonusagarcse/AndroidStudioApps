package com.example.onlineorganizationmanagementapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SalaryDao {
    @Insert
    suspend fun insert(salary: Salary)

    @Query("SELECT * FROM salaries WHERE employeeId = :employeeId ORDER BY paymentDate DESC")
    fun getSalariesForEmployee(employeeId: Int): Flow<List<Salary>>
}