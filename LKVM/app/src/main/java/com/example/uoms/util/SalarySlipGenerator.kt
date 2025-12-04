package com.example.uoms.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.widget.Toast
import com.example.uoms.data.model.Trainer
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

class SalarySlipGenerator(private val context: Context) {

    fun generateSalarySlip(trainer: Trainer) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 Portrait
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint()

        // Header
        paint.color = Color.BLACK
        paint.textSize = 24f
        paint.isFakeBoldText = true
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("KYP Center Salary Slip", 297f, 50f, paint)

        paint.textSize = 16f
        paint.isFakeBoldText = false
        val currentMonth = SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(Date())
        canvas.drawText("For the Month of: $currentMonth", 297f, 80f, paint)

        // Trainer Details
        paint.textAlign = Paint.Align.LEFT
        val startX = 50f
        var startY = 150f
        val lineHeight = 30f

        canvas.drawText("Trainer Name: ${trainer.name}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Trainer ID: ${trainer.trainerId}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Designation: ${trainer.designation}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Department: ${trainer.department}", startX, startY, paint)

        // Salary Details Table
        startY += 50f
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 2f
        canvas.drawRect(50f, startY, 545f, startY + 200f, paint)
        
        paint.style = Paint.Style.FILL
        paint.textSize = 18f
        canvas.drawText("Earnings", 70f, startY + 30f, paint)
        canvas.drawText("Amount", 400f, startY + 30f, paint)
        
        canvas.drawLine(50f, startY + 40f, 545f, startY + 40f, paint)

        startY += 70f
        canvas.drawText("Basic Salary", 70f, startY, paint)
        canvas.drawText("₹ ${trainer.salary}", 400f, startY, paint)

        // Net Pay
        startY += 100f
        paint.isFakeBoldText = true
        canvas.drawText("Net Payable: ₹ ${trainer.salary}", 70f, startY, paint)

        // Footer
        paint.textSize = 12f
        paint.isFakeBoldText = false
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("This is a computer generated slip.", 297f, 800f, paint)

        pdfDocument.finishPage(page)

        val file = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Salary_Slip_${trainer.trainerId}.pdf")

        try {
            pdfDocument.writeTo(FileOutputStream(file))
            Toast.makeText(context, "Salary Slip saved to Downloads", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(context, "Error saving Salary Slip: ${e.message}", Toast.LENGTH_SHORT).show()
        }

        pdfDocument.close()
    }
}
