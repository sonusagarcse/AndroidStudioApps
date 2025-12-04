package com.example.uoms.ui.lms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Batch
import com.example.uoms.data.model.Resource
import com.example.uoms.data.repository.BatchRepository
import com.example.uoms.data.repository.ResourceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LmsViewModel @Inject constructor(
    private val batchRepository: BatchRepository,
    private val resourceRepository: ResourceRepository
) : ViewModel() {

    private val _batches = MutableStateFlow<List<Batch>>(emptyList())
    val batches: StateFlow<List<Batch>> = _batches.asStateFlow()

    private val _resources = MutableStateFlow<List<Resource>>(emptyList())
    val resources: StateFlow<List<Resource>> = _resources.asStateFlow()

    private val _operationState = MutableStateFlow<LmsOperationState>(LmsOperationState.Idle)
    val operationState: StateFlow<LmsOperationState> = _operationState.asStateFlow()

    fun createBatch(batch: Batch) {
        viewModelScope.launch {
            _operationState.value = LmsOperationState.Loading
            val result = batchRepository.createBatch(batch)
            if (result.isSuccess) {
                _operationState.value = LmsOperationState.Success("Batch created successfully")
                loadBatches()
            } else {
                _operationState.value = LmsOperationState.Error(result.exceptionOrNull()?.message ?: "Error creating batch")
            }
        }
    }

    fun uploadResource(resource: Resource) {
        viewModelScope.launch {
            _operationState.value = LmsOperationState.Loading
            val result = resourceRepository.uploadResource(resource)
            if (result.isSuccess) {
                _operationState.value = LmsOperationState.Success("Resource uploaded successfully")
                loadResources(resource.batchId)
            } else {
                _operationState.value = LmsOperationState.Error(result.exceptionOrNull()?.message ?: "Error uploading resource")
            }
        }
    }

    fun loadBatches() {
        viewModelScope.launch {
            val result = batchRepository.getAllBatches() // In real app, filter by trainer/trainee
            if (result.isSuccess) {
                _batches.value = result.getOrDefault(emptyList())
            }
        }
    }

    fun loadResources(batchId: String) {
        viewModelScope.launch {
            val result = resourceRepository.getResourcesByBatch(batchId)
            if (result.isSuccess) {
                _resources.value = result.getOrDefault(emptyList())
            }
        }
    }

    fun resetOperationState() {
        _operationState.value = LmsOperationState.Idle
    }
}

sealed class LmsOperationState {
    object Idle : LmsOperationState()
    object Loading : LmsOperationState()
    data class Success(val message: String) : LmsOperationState()
    data class Error(val message: String) : LmsOperationState()
}
