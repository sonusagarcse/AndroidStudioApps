package com.example.demoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val login = findViewById<Button>(R.id.loginBtn)
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)

        login.setOnClickListener {
            val emailText = email.text.toString()
            val passwordText = password.text.toString()
            if (emailText == "sonusagarpoly@gmail.com" && passwordText == "12345") {
                Toast.makeText(applicationContext, "Login Success.....", Toast.LENGTH_SHORT).show()

                intent = Intent(applicationContext, HomeActivity::class.java)
                startActivity(intent)

            } else {
                Toast.makeText(applicationContext, "Login Failed..", Toast.LENGTH_SHORT).show()
            }
        }

//        val buttonDownload = findViewById<Button>(R.id.btnDownload)
//        val darkBtn = findViewById<Button>(R.id.dark)
//        val lightBtn = findViewById<Button>(R.id.light)
//        val layout = findViewById<LinearLayout>(R.id.layout)
//
//        buttonDownload.setOnClickListener {
//            Toast.makeText(applicationContext, "Downloading....", Toast.LENGTH_SHORT).show()
//        }
//
//        darkBtn.setOnClickListener {
//            layout.setBackgroundResource(R.color.black)
//        }
//
//        lightBtn.setOnClickListener {
//            layout.setBackgroundResource(R.color.white)
//        }

    }
}