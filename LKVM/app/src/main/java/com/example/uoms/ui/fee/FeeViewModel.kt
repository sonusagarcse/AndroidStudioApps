package com.example.uoms.ui.fee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Fee
import com.example.uoms.data.repository.FeeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeeViewModel @Inject constructor(
    private val feeRepository: FeeRepository
) : ViewModel() {

    private val _feeList = MutableStateFlow<List<Fee>>(emptyList())
    val feeList: StateFlow<List<Fee>> = _feeList.asStateFlow()

    private val _operationState = MutableStateFlow<FeeOperationState>(FeeOperationState.Idle)
    val operationState: StateFlow<FeeOperationState> = _operationState.asStateFlow()

    init {
        fetchAllFees()
    }

    private fun fetchAllFees() {
        viewModelScope.launch {
            feeRepository.getAllFees().collect {
                _feeList.value = it
            }
        }
    }

    fun collectFee(fee: Fee) {
        viewModelScope.launch {
            _operationState.value = FeeOperationState.Loading
            val result = feeRepository.collectFee(fee)
            if (result.isSuccess) {
                _operationState.value = FeeOperationState.Success("Fee collected successfully")
            } else {
                _operationState.value = FeeOperationState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun resetOperationState() {
        _operationState.value = FeeOperationState.Idle
    }
}

sealed class FeeOperationState {
    object Idle : FeeOperationState()
    object Loading : FeeOperationState()
    data class Success(val message: String) : FeeOperationState()
    data class Error(val message: String) : FeeOperationState()
}
