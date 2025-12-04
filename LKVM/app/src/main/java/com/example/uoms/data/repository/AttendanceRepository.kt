package com.example.uoms.data.repository

import com.example.uoms.data.model.Attendance
import kotlinx.coroutines.flow.Flow

interface AttendanceRepository {
    suspend fun markAttendance(attendance: Attendance): Result<Unit>
    fun getAttendanceByDate(date: String): Flow<List<Attendance>>
    fun getAttendanceByPerson(personId: String): Flow<List<Attendance>>
}
