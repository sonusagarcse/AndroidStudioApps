package com.example.uoms.ui.report

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.uoms.data.model.Trainee
import com.example.uoms.data.model.Trainer
import com.example.uoms.util.IdCardGenerator
import com.example.uoms.util.PdfGenerator
import com.example.uoms.util.RefundSlipGenerator
import com.example.uoms.util.SalarySlipGenerator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(navController: NavController) {
    val context = LocalContext.current
    val pdfGenerator = remember { PdfGenerator(context) }
    val idCardGenerator = remember { IdCardGenerator(context) }
    val salarySlipGenerator = remember { SalarySlipGenerator(context) }
    val refundSlipGenerator = remember { RefundSlipGenerator(context) }

    // Dummy data for demonstration
    val dummyTrainee = Trainee(
        name = "Amit Kumar",
        bsdmId = "BSDM123456",
        kypId = "KYP98765",
        fatherName = "Rajesh Kumar",
        kypCourseModule = "KYP",
        batchTime = "10:00 AM - 12:00 PM",
        contactNumber = "9876543210",
        examDate = "15-12-2025"
    )

    val dummyTrainer = Trainer(
        name = "Suresh Singh",
        trainerId = "TR001",
        designation = "Learning Facilitator",
        department = "IT Skills",
        salary = 15000.0
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("KYP Reports & Generators") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Trainee Documents", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { pdfGenerator.generateBsdmCertificate(dummyTrainee) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate KYP Certificate")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { idCardGenerator.generateKypIdCard(dummyTrainee) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate KYP ID Card")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { refundSlipGenerator.generateRefundSlip(dummyTrainee) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate Security Deposit Refund Slip")
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Trainer Documents", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { salarySlipGenerator.generateSalarySlip(dummyTrainer) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate Salary Slip")
            }
        }
    }
}
