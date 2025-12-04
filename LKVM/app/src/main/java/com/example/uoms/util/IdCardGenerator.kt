package com.example.uoms.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.widget.Toast
import com.example.uoms.data.model.Trainee
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class IdCardGenerator(private val context: Context) {

    fun generateKypIdCard(trainee: Trainee) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(320, 200, 1).create() // ID Card size
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint()

        // Background
        paint.color = Color.WHITE
        canvas.drawRect(0f, 0f, 320f, 200f, paint)

        // Header Background
        paint.color = Color.parseColor("#4CAF50") // BSDM Green
        canvas.drawRect(0f, 0f, 320f, 50f, paint)

        // Header Text
        paint.color = Color.WHITE
        paint.textSize = 16f
        paint.isFakeBoldText = true
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("KYP ID CARD", 160f, 30f, paint)

        // Border
        paint.color = Color.BLACK
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 2f
        canvas.drawRect(2f, 2f, 318f, 198f, paint)

        // Content
        paint.style = Paint.Style.FILL
        paint.color = Color.BLACK
        paint.textSize = 12f
        paint.textAlign = Paint.Align.LEFT
        paint.isFakeBoldText = false

        val startX = 20f
        var startY = 70f
        val lineHeight = 20f

        canvas.drawText("Name: ${trainee.name}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("BSDM ID: ${trainee.bsdmId}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("KYP ID: ${trainee.kypId}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Course: ${trainee.kypCourseModule}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Batch: ${trainee.batchTime}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Center Code: KYP-PAT-001", startX, startY, paint) // Dummy Center Code
        startY += lineHeight
        canvas.drawText("Valid Upto: ${trainee.examDate.ifEmpty { "Dec 2025" }}", startX, startY, paint)

        // Signature
        paint.textSize = 10f
        canvas.drawText("________________", 220f, 170f, paint)
        canvas.drawText("Coordinator Sign", 220f, 185f, paint)

        // QR Code (Small)
        // In a real app, generate a small QR bitmap here
        paint.style = Paint.Style.STROKE
        canvas.drawRect(240f, 60f, 300f, 120f, paint)
        paint.style = Paint.Style.FILL
        paint.textSize = 8f
        canvas.drawText("QR Code", 250f, 95f, paint)

        pdfDocument.finishPage(page)

        val file = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "KYP_ID_${trainee.bsdmId}.pdf")

        try {
            pdfDocument.writeTo(FileOutputStream(file))
            Toast.makeText(context, "ID Card saved to Downloads", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(context, "Error saving ID Card: ${e.message}", Toast.LENGTH_SHORT).show()
        }

        pdfDocument.close()
    }
}
