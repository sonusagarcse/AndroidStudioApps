package com.example.uoms.util

import com.example.uoms.data.model.Attendance
import com.example.uoms.data.model.AttendanceStatus
import com.example.uoms.data.model.Trainee

class AttendanceManager {

    fun calculateAttendancePercentage(attendanceList: List<Attendance>): Double {
        if (attendanceList.isEmpty()) return 0.0
        
        val presentCount = attendanceList.count { it.status == AttendanceStatus.Present.name }
        val totalDays = attendanceList.size
        
        return (presentCount.toDouble() / totalDays.toDouble()) * 100
    }

    fun isEligibleForExam(attendancePercentage: Double): Boolean {
        return attendancePercentage >= 70.0
    }

    fun shouldAutoLock(attendancePercentage: Double, totalDays: Int): Boolean {
        // Auto-lock if attendance is below 60% after at least 10 days of classes
        return totalDays >= 10 && attendancePercentage < 60.0
    }

    fun getAttendanceStatusSummary(attendanceList: List<Attendance>): Map<String, Int> {
        val summary = mutableMapOf<String, Int>()
        AttendanceStatus.values().forEach { status ->
            summary[status.name] = attendanceList.count { it.status == status.name }
        }
        return summary
    }
}
