package com.example.uoms.ui.attendance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Attendance
import com.example.uoms.data.repository.AttendanceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AttendanceViewModel @Inject constructor(
    private val attendanceRepository: AttendanceRepository
) : ViewModel() {

    private val _attendanceList = MutableStateFlow<List<Attendance>>(emptyList())
    val attendanceList: StateFlow<List<Attendance>> = _attendanceList.asStateFlow()

    private val _operationState = MutableStateFlow<AttendanceOperationState>(AttendanceOperationState.Idle)
    val operationState: StateFlow<AttendanceOperationState> = _operationState.asStateFlow()
    
    private val attendanceManager = com.example.uoms.util.AttendanceManager()

    fun markAttendance(attendance: Attendance) {
        viewModelScope.launch {
            _operationState.value = AttendanceOperationState.Loading
            val result = attendanceRepository.markAttendance(attendance)
            if (result.isSuccess) {
                _operationState.value = AttendanceOperationState.Success("Attendance marked successfully")
            } else {
                _operationState.value = AttendanceOperationState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun getAttendanceByDate(date: String) {
        viewModelScope.launch {
            attendanceRepository.getAttendanceByDate(date).collect {
                _attendanceList.value = it
            }
        }
    }
    
    fun checkEligibility(attendanceList: List<Attendance>): Boolean {
        val percentage = attendanceManager.calculateAttendancePercentage(attendanceList)
        return attendanceManager.isEligibleForExam(percentage)
    }

    fun resetOperationState() {
        _operationState.value = AttendanceOperationState.Idle
    }
}

sealed class AttendanceOperationState {
    object Idle : AttendanceOperationState()
    object Loading : AttendanceOperationState()
    data class Success(val message: String) : AttendanceOperationState()
    data class Error(val message: String) : AttendanceOperationState()
}
