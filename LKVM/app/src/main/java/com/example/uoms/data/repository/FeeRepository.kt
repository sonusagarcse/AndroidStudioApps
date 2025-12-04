package com.example.uoms.data.repository

import com.example.uoms.data.model.Fee
import kotlinx.coroutines.flow.Flow

interface FeeRepository {
    suspend fun collectFee(fee: Fee): Result<Unit>
    fun getFeesByStudent(studentId: String): Flow<List<Fee>>
    fun getAllFees(): Flow<List<Fee>>
}
