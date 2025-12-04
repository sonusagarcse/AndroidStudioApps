package com.example.uoms.ui.trainee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Trainee
import com.example.uoms.data.repository.TraineeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TraineeViewModel @Inject constructor(
    private val traineeRepository: TraineeRepository
) : ViewModel() {

    private val _trainees = MutableStateFlow<List<Trainee>>(emptyList())
    val trainees: StateFlow<List<Trainee>> = _trainees.asStateFlow()

    private val _operationState = MutableStateFlow<TraineeOperationState>(TraineeOperationState.Idle)
    val operationState: StateFlow<TraineeOperationState> = _operationState.asStateFlow()

    init {
        fetchTrainees()
    }

    private fun fetchTrainees() {
        viewModelScope.launch {
            traineeRepository.getTrainees().collect {
                _trainees.value = it
            }
        }
    }

    fun addTrainee(trainee: Trainee) {
        viewModelScope.launch {
            _operationState.value = TraineeOperationState.Loading
            val result = traineeRepository.addTrainee(trainee)
            if (result.isSuccess) {
                _operationState.value = TraineeOperationState.Success("Trainee added successfully")
            } else {
                _operationState.value = TraineeOperationState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun resetOperationState() {
        _operationState.value = TraineeOperationState.Idle
    }
}

sealed class TraineeOperationState {
    object Idle : TraineeOperationState()
    object Loading : TraineeOperationState()
    data class Success(val message: String) : TraineeOperationState()
    data class Error(val message: String) : TraineeOperationState()
}
