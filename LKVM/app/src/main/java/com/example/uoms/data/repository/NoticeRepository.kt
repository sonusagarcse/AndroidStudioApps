package com.example.uoms.data.repository

import com.example.uoms.data.model.Notice
import kotlinx.coroutines.flow.Flow

interface NoticeRepository {
    fun getNotices(): Flow<List<Notice>>
    suspend fun addNotice(notice: Notice): Result<Unit>
    suspend fun deleteNotice(noticeId: String): Result<Unit>
}
