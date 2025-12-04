package com.example.uoms.data.repository

import com.example.uoms.data.model.Trainee
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class TraineeRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : TraineeRepository {

    private val traineeCollection = firestore.collection("trainees")

    override fun getTrainees(): Flow<List<Trainee>> = callbackFlow {
        val listener = traineeCollection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val trainees = snapshot?.toObjects(Trainee::class.java) ?: emptyList()
            trySend(trainees)
        }
        awaitClose { listener.remove() }
    }

    override suspend fun addTrainee(trainee: Trainee): Result<Unit> {
        return try {
            val id = traineeCollection.document().id
            val newTrainee = trainee.copy(id = id)
            traineeCollection.document(id).set(newTrainee).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateTrainee(trainee: Trainee): Result<Unit> {
        return try {
            traineeCollection.document(trainee.id).set(trainee).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTrainee(traineeId: String): Result<Unit> {
        return try {
            traineeCollection.document(traineeId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTraineeByBsdmId(bsdmId: String): Trainee? {
        return try {
            val snapshot = traineeCollection.whereEqualTo("bsdmId", bsdmId).get().await()
            if (!snapshot.isEmpty) {
                snapshot.documents[0].toObject(Trainee::class.java)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}
