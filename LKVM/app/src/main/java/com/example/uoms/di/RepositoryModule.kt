package com.example.uoms.di

import com.example.uoms.data.repository.AuthRepository
import com.example.uoms.data.repository.AuthRepositoryImpl
import com.example.uoms.data.repository.TraineeRepository
import com.example.uoms.data.repository.TraineeRepositoryImpl
import com.example.uoms.data.repository.TrainerRepository
import com.example.uoms.data.repository.TrainerRepositoryImpl
import com.example.uoms.data.repository.AttendanceRepository
import com.example.uoms.data.repository.AttendanceRepositoryImpl
import com.example.uoms.data.repository.FeeRepository
import com.example.uoms.data.repository.FeeRepositoryImpl
import com.example.uoms.data.repository.NoticeRepository
import com.example.uoms.data.repository.NoticeRepositoryImpl
import com.example.uoms.data.repository.BatchRepository
import com.example.uoms.data.repository.BatchRepositoryImpl
import com.example.uoms.data.repository.ResourceRepository
import com.example.uoms.data.repository.ResourceRepositoryImpl
import com.example.uoms.data.repository.ExamRepository
import com.example.uoms.data.repository.ExamRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    abstract fun bindTraineeRepository(
        traineeRepositoryImpl: TraineeRepositoryImpl
    ): TraineeRepository

    @Binds
    abstract fun bindTrainerRepository(
        trainerRepositoryImpl: TrainerRepositoryImpl
    ): TrainerRepository

    @Binds
    abstract fun bindAttendanceRepository(
        attendanceRepositoryImpl: AttendanceRepositoryImpl
    ): AttendanceRepository

    @Binds
    abstract fun bindFeeRepository(
        feeRepositoryImpl: FeeRepositoryImpl
    ): FeeRepository

    @Binds
    @Singleton
    abstract fun bindNoticeRepository(
        noticeRepositoryImpl: NoticeRepositoryImpl
    ): NoticeRepository

    @Binds
    @Singleton
    abstract fun bindBatchRepository(
        batchRepositoryImpl: BatchRepositoryImpl
    ): BatchRepository

    @Binds
    @Singleton
    abstract fun bindResourceRepository(
        resourceRepositoryImpl: ResourceRepositoryImpl
    ): ResourceRepository

    @Binds
    @Singleton
    abstract fun bindExamRepository(
        examRepositoryImpl: ExamRepositoryImpl
    ): ExamRepository
}
