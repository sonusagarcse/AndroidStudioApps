package com.example.uoms.ui.notice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uoms.data.model.Notice
import com.example.uoms.data.repository.NoticeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoticeViewModel @Inject constructor(
    private val noticeRepository: NoticeRepository
) : ViewModel() {

    private val _noticeList = MutableStateFlow<List<Notice>>(emptyList())
    val noticeList: StateFlow<List<Notice>> = _noticeList.asStateFlow()

    private val _operationState = MutableStateFlow<NoticeOperationState>(NoticeOperationState.Idle)
    val operationState: StateFlow<NoticeOperationState> = _operationState.asStateFlow()

    init {
        fetchNotices()
    }

    private fun fetchNotices() {
        viewModelScope.launch {
            noticeRepository.getNotices().collect {
                _noticeList.value = it
            }
        }
    }

    fun addNotice(notice: Notice) {
        viewModelScope.launch {
            _operationState.value = NoticeOperationState.Loading
            val result = noticeRepository.addNotice(notice)
            if (result.isSuccess) {
                _operationState.value = NoticeOperationState.Success("Notice added successfully")
            } else {
                _operationState.value = NoticeOperationState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun resetOperationState() {
        _operationState.value = NoticeOperationState.Idle
    }
}

sealed class NoticeOperationState {
    object Idle : NoticeOperationState()
    object Loading : NoticeOperationState()
    data class Success(val message: String) : NoticeOperationState()
    data class Error(val message: String) : NoticeOperationState()
}
