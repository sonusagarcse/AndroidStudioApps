package com.example.uoms.data.repository

import com.example.uoms.data.model.Notice
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class NoticeRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : NoticeRepository {

    private val noticesCollection = firestore.collection("notices")

    override fun getNotices(): Flow<List<Notice>> = callbackFlow {
        val listener = noticesCollection.orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val notices = snapshot?.toObjects(Notice::class.java) ?: emptyList()
                trySend(notices)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addNotice(notice: Notice): Result<Unit> {
        return try {
            val id = noticesCollection.document().id
            val newNotice = notice.copy(id = id)
            noticesCollection.document(id).set(newNotice).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteNotice(noticeId: String): Result<Unit> {
        return try {
            noticesCollection.document(noticeId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
