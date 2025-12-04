package com.example.uoms.ui.trainer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Trainer
import com.example.uoms.data.repository.TrainerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TrainerViewModel @Inject constructor(
    private val trainerRepository: TrainerRepository
) : ViewModel() {

    private val _trainers = MutableStateFlow<List<Trainer>>(emptyList())
    val trainers: StateFlow<List<Trainer>> = _trainers.asStateFlow()

    private val _operationState = MutableStateFlow<TrainerOperationState>(TrainerOperationState.Idle)
    val operationState: StateFlow<TrainerOperationState> = _operationState.asStateFlow()

    init {
        fetchTrainers()
    }

    private fun fetchTrainers() {
        viewModelScope.launch {
            trainerRepository.getTrainers().collect {
                _trainers.value = it
            }
        }
    }

    fun addTrainer(trainer: Trainer) {
        viewModelScope.launch {
            _operationState.value = TrainerOperationState.Loading
            val result = trainerRepository.addTrainer(trainer)
            if (result.isSuccess) {
                _operationState.value = TrainerOperationState.Success("Trainer added successfully")
            } else {
                _operationState.value = TrainerOperationState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun resetOperationState() {
        _operationState.value = TrainerOperationState.Idle
    }
}

sealed class TrainerOperationState {
    object Idle : TrainerOperationState()
    object Loading : TrainerOperationState()
    data class Success(val message: String) : TrainerOperationState()
    data class Error(val message: String) : TrainerOperationState()
}
