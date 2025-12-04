package com.example.uoms.data.repository

import com.example.uoms.data.model.Trainer
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class TrainerRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : TrainerRepository {

    private val trainerCollection = firestore.collection("trainers")

    override fun getTrainers(): Flow<List<Trainer>> = callbackFlow {
        val listener = trainerCollection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val trainers = snapshot?.toObjects(Trainer::class.java) ?: emptyList()
            trySend(trainers)
        }
        awaitClose { listener.remove() }
    }

    override suspend fun addTrainer(trainer: Trainer): Result<Unit> {
        return try {
            val id = trainerCollection.document().id
            val newTrainer = trainer.copy(id = id)
            trainerCollection.document(id).set(newTrainer).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTrainer(trainerId: String): Result<Unit> {
        return try {
            trainerCollection.document(trainerId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
