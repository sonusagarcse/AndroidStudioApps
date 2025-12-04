package com.example.uoms.data.repository

import com.example.uoms.data.model.Fee
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FeeRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : FeeRepository {

    private val feesCollection = firestore.collection("fees")

    override suspend fun collectFee(fee: Fee): Result<Unit> {
        return try {
            val id = feesCollection.document().id
            val newFee = fee.copy(id = id)
            feesCollection.document(id).set(newFee).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFeesByStudent(studentId: String): Flow<List<Fee>> = callbackFlow {
        val listener = feesCollection.whereEqualTo("studentId", studentId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val fees = snapshot?.toObjects(Fee::class.java) ?: emptyList()
                trySend(fees)
            }
        awaitClose { listener.remove() }
    }

    override fun getAllFees(): Flow<List<Fee>> = callbackFlow {
        val listener = feesCollection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val fees = snapshot?.toObjects(Fee::class.java) ?: emptyList()
            trySend(fees)
        }
        awaitClose { listener.remove() }
    }
}
