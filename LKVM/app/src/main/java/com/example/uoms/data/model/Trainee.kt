package com.example.uoms.data.model

data class Trainee(
    val id: String = "",
    val bsdmId: String = "", // KYP specific
    val kypId: String = "", // New KYP ID
    val aadhaarNumber: String = "", // New Aadhaar
    val name: String = "",
    val fatherName: String = "",
    val kypCourseModule: String = "KYP", // Renamed from course
    val batchTime: String = "",
    val contactNumber: String = "",
    val address: String = "",
    val email: String = "",
    val imageUrl: String = "",
    val securityDepositPaid: Boolean = false,
    val securityDepositAmount: Double = 0.0,
    val attendancePercentage: Double = 0.0,
    val enrollmentDate: String = "", // New
    val examDate: String = "", // New
    val examStatus: String = "Not Eligible", // Eligible, Not Eligible, Passed, Failed
    val certificationStatus: String = "Pending" // Certified, Pending
)
