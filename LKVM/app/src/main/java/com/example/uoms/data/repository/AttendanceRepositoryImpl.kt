package com.example.uoms.data.repository

import com.example.uoms.data.model.Attendance
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AttendanceRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : AttendanceRepository {

    private val attendanceCollection = firestore.collection("attendance")

    override suspend fun markAttendance(attendance: Attendance): Result<Unit> {
        return try {
            val id = attendanceCollection.document().id
            val newAttendance = attendance.copy(id = id)
            attendanceCollection.document(id).set(newAttendance).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getAttendanceByDate(date: String): Flow<List<Attendance>> = callbackFlow {
        val listener = attendanceCollection.whereEqualTo("date", date)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val attendanceList = snapshot?.toObjects(Attendance::class.java) ?: emptyList()
                trySend(attendanceList)
            }
        awaitClose { listener.remove() }
    }

    override fun getAttendanceByPerson(personId: String): Flow<List<Attendance>> = callbackFlow {
        val listener = attendanceCollection.whereEqualTo("personId", personId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val attendanceList = snapshot?.toObjects(Attendance::class.java) ?: emptyList()
                trySend(attendanceList)
            }
        awaitClose { listener.remove() }
    }
}
