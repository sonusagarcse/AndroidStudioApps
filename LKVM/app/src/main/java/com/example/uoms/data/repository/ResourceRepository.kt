package com.example.uoms.data.repository

import com.example.uoms.data.model.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

interface ResourceRepository {
    suspend fun uploadResource(resource: Resource): Result<Unit>
    suspend fun getResourcesByBatch(batchId: String): Result<List<Resource>>
}

class ResourceRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : ResourceRepository {

    override suspend fun uploadResource(resource: Resource): Result<Unit> {
        return try {
            val id = if (resource.id.isEmpty()) firestore.collection("resources").document().id else resource.id
            firestore.collection("resources").document(id).set(resource.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getResourcesByBatch(batchId: String): Result<List<Resource>> {
        return try {
            val snapshot = firestore.collection("resources")
                .whereEqualTo("batchId", batchId)
                .get().await()
            val resources = snapshot.toObjects(Resource::class.java)
            Result.success(resources)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
