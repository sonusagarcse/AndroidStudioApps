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
import java.text.SimpleDateFormat
import java.util.*

class RefundSlipGenerator(private val context: Context) {

    fun generateRefundSlip(trainee: Trainee) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 400, 1).create() // Half A4 roughly
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint()

        // Header
        paint.color = Color.BLACK
        paint.textSize = 20f
        paint.isFakeBoldText = true
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("KYP Security Deposit Refund Slip", 297f, 40f, paint)

        // Date
        paint.textSize = 14f
        paint.isFakeBoldText = false
        paint.textAlign = Paint.Align.RIGHT
        val currentDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
        canvas.drawText("Date: $currentDate", 550f, 70f, paint)

        // Content
        paint.textAlign = Paint.Align.LEFT
        val startX = 50f
        var startY = 120f
        val lineHeight = 25f

        canvas.drawText("Received with thanks from KYP Center,", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("the sum of Rupees One Thousand Only (₹ 1000/-)", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("towards refund of Security Deposit.", startX, startY, paint)

        startY += 40f
        canvas.drawText("Trainee Name: ${trainee.name}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("BSDM ID: ${trainee.bsdmId}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("KYP ID: ${trainee.kypId}", startX, startY, paint)

        // Signatures
        startY += 80f
        canvas.drawText("____________________", 50f, startY, paint)
        canvas.drawText("Trainee Signature", 50f, startY + 20f, paint)

        canvas.drawText("____________________", 350f, startY, paint)
        canvas.drawText("Center Coordinator", 350f, startY + 20f, paint)

        pdfDocument.finishPage(page)

        val file = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Refund_Slip_${trainee.bsdmId}.pdf")

        try {
            pdfDocument.writeTo(FileOutputStream(file))
            Toast.makeText(context, "Refund Slip saved to Downloads", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(context, "Error saving Refund Slip: ${e.message}", Toast.LENGTH_SHORT).show()
        }

        pdfDocument.close()
    }
}
