package com.example.uoms.data.repository

import com.example.uoms.data.model.Batch
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

interface BatchRepository {
    suspend fun createBatch(batch: Batch): Result<Unit>
    suspend fun getBatchesByTrainer(trainerId: String): Result<List<Batch>>
    suspend fun getAllBatches(): Result<List<Batch>>
}

class BatchRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : BatchRepository {

    override suspend fun createBatch(batch: Batch): Result<Unit> {
        return try {
            val id = if (batch.id.isEmpty()) firestore.collection("batches").document().id else batch.id
            firestore.collection("batches").document(id).set(batch.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getBatchesByTrainer(trainerId: String): Result<List<Batch>> {
        return try {
            val snapshot = firestore.collection("batches")
                .whereEqualTo("trainerId", trainerId)
                .get().await()
            val batches = snapshot.toObjects(Batch::class.java)
            Result.success(batches)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getAllBatches(): Result<List<Batch>> {
        return try {
            val snapshot = firestore.collection("batches").get().await()
            val batches = snapshot.toObjects(Batch::class.java)
            Result.success(batches)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
