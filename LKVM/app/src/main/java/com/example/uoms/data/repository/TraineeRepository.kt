package com.example.uoms.data.repository

import com.example.uoms.data.model.Trainee
import kotlinx.coroutines.flow.Flow

interface TraineeRepository {
    fun getTrainees(): Flow<List<Trainee>>
    suspend fun addTrainee(trainee: Trainee): Result<Unit>
    suspend fun updateTrainee(trainee: Trainee): Result<Unit>
    suspend fun deleteTrainee(traineeId: String): Result<Unit>
    suspend fun getTraineeByBsdmId(bsdmId: String): Trainee?
}
