package com.example.uoms.ui.exam

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Exam
import com.example.uoms.data.repository.ExamRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExamViewModel @Inject constructor(
    private val examRepository: ExamRepository
) : ViewModel() {

    private val _exams = MutableStateFlow<List<Exam>>(emptyList())
    val exams: StateFlow<List<Exam>> = _exams.asStateFlow()

    private val _currentExam = MutableStateFlow<Exam?>(null)
    val currentExam: StateFlow<Exam?> = _currentExam.asStateFlow()

    private val _operationState = MutableStateFlow<ExamOperationState>(ExamOperationState.Idle)
    val operationState: StateFlow<ExamOperationState> = _operationState.asStateFlow()

    fun createExam(exam: Exam) {
        viewModelScope.launch {
            _operationState.value = ExamOperationState.Loading
            val result = examRepository.createExam(exam)
            if (result.isSuccess) {
                _operationState.value = ExamOperationState.Success("Exam created successfully")
                loadExams("ADMIN") // Refresh list
            } else {
                _operationState.value = ExamOperationState.Error(result.exceptionOrNull()?.message ?: "Error creating exam")
            }
        }
    }

    fun loadExams(role: String) {
        viewModelScope.launch {
            val result = examRepository.getExamsForRole(role)
            if (result.isSuccess) {
                _exams.value = result.getOrDefault(emptyList())
            }
        }
    }

    fun loadExam(examId: String) {
        viewModelScope.launch {
            val result = examRepository.getExamById(examId)
            if (result.isSuccess) {
                _currentExam.value = result.getOrNull()
            }
        }
    }

    fun resetOperationState() {
        _operationState.value = ExamOperationState.Idle
    }
}

sealed class ExamOperationState {
    object Idle : ExamOperationState()
    object Loading : ExamOperationState()
    data class Success(val message: String) : ExamOperationState()
    data class Error(val message: String) : ExamOperationState()
}
