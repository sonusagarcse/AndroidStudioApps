package com.example.uoms.data.repository

import com.example.uoms.data.model.Exam
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

interface ExamRepository {
    suspend fun createExam(exam: Exam): Result<Unit>
    suspend fun getExamsForRole(role: String): Result<List<Exam>>
    suspend fun getExamById(examId: String): Result<Exam>
}

class ExamRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : ExamRepository {

    override suspend fun createExam(exam: Exam): Result<Unit> {
        return try {
            val id = if (exam.id.isEmpty()) firestore.collection("exams").document().id else exam.id
            firestore.collection("exams").document(id).set(exam.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getExamsForRole(role: String): Result<List<Exam>> {
        return try {
            // In a real app, we might filter by targetAudience. For now, fetch all active.
            val snapshot = firestore.collection("exams")
                .whereEqualTo("isActive", true)
                .get().await()
            val exams = snapshot.toObjects(Exam::class.java)
            // Client side filter if needed
            val filtered = exams.filter { it.targetAudience == role || role == "ADMIN" }
            Result.success(filtered)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getExamById(examId: String): Result<Exam> {
        return try {
            val snapshot = firestore.collection("exams").document(examId).get().await()
            val exam = snapshot.toObject(Exam::class.java)
            if (exam != null) {
                Result.success(exam)
            } else {
                Result.failure(Exception("Exam not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
