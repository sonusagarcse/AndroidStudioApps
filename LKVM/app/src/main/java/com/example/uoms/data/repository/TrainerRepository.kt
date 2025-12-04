package com.example.uoms.data.repository

import com.example.uoms.data.model.Trainer
import kotlinx.coroutines.flow.Flow

interface TrainerRepository {
    fun getTrainers(): Flow<List<Trainer>>
    suspend fun addTrainer(trainer: Trainer): Result<Unit>
    suspend fun deleteTrainer(trainerId: String): Result<Unit>
}
