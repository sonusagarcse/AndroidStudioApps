package com.example.uoms.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.widget.Toast
import com.example.uoms.data.model.Trainee
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class PdfGenerator(private val context: Context) {

    fun generateBsdmCertificate(trainee: Trainee) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(842, 595, 1).create() // A4 Landscape
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint()

        // Background (Light Yellowish for BSDM feel)
        paint.color = Color.parseColor("#FFFDE7")
        canvas.drawRect(0f, 0f, 842f, 595f, paint)

        // Border
        paint.color = Color.parseColor("#FF9800") // BSDM Orange
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 10f
        canvas.drawRect(20f, 20f, 822f, 575f, paint)

        // Header
        paint.style = Paint.Style.FILL
        paint.color = Color.BLACK
        paint.textSize = 30f
        paint.textAlign = Paint.Align.CENTER
        paint.isFakeBoldText = true
        canvas.drawText("Bihar Skill Development Mission", 421f, 80f, paint)
        
        paint.textSize = 24f
        paint.isFakeBoldText = false
        canvas.drawText("Kushal Yuva Program", 421f, 120f, paint)

        // Certificate Title
        paint.textSize = 36f
        paint.isFakeBoldText = true
        paint.color = Color.parseColor("#4CAF50") // BSDM Green
        canvas.drawText("Certificate of Completion", 421f, 180f, paint)

        // Content
        paint.color = Color.BLACK
        paint.textSize = 18f
        paint.textAlign = Paint.Align.LEFT
        paint.isFakeBoldText = false
        
        val startX = 100f
        var startY = 250f
        val lineHeight = 30f

        canvas.drawText("Certificate No: KYP/${trainee.kypId}/${System.currentTimeMillis() % 10000}", startX, startY, paint)
        startY += lineHeight + 10f

        canvas.drawText("This is to certify that Mr./Ms. ${trainee.name}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Son/Daughter of ${trainee.fatherName}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("having BSDM ID: ${trainee.bsdmId} and KYP ID: ${trainee.kypId}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("has successfully completed the course: ${trainee.kypCourseModule}", startX, startY, paint)
        startY += lineHeight
        canvas.drawText("Batch: ${trainee.batchTime}", startX, startY, paint)
        
        startY += lineHeight + 10f
        paint.isFakeBoldText = true
        canvas.drawText("Skills Trained: IT Literacy | English Language | Soft Skills", startX, startY, paint)

        // QR Code
        val qrCodeBitmap = generateQRCode(trainee.bsdmId)
        if (qrCodeBitmap != null) {
            canvas.drawBitmap(qrCodeBitmap, 650f, 400f, null)
        }
        
        // Signatures
        paint.textSize = 14f
        paint.isFakeBoldText = false
        canvas.drawText("____________________", 100f, 500f, paint)
        canvas.drawText("Center Coordinator", 100f, 520f, paint)

        // Footer
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("This is a computer generated certificate.", 421f, 550f, paint)

        pdfDocument.finishPage(page)

        val file = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "BSDM_Certificate_${trainee.bsdmId}.pdf")

        try {
            pdfDocument.writeTo(FileOutputStream(file))
            Toast.makeText(context, "Certificate saved to Downloads", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(context, "Error saving Certificate: ${e.message}", Toast.LENGTH_SHORT).show()
        }

        pdfDocument.close()
    }

    private fun generateQRCode(text: String): Bitmap? {
        val width = 150
        val height = 150
        return try {
            val bitMatrix: BitMatrix = MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height)
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
            for (x in 0 until width) {
                for (y in 0 until height) {
                    bitmap.setPixel(x, y, if (bitMatrix[x, y]) Color.BLACK else Color.WHITE)
                }
            }
            bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
