package com.example.databaseapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val name = intent.getStringExtra(Login.KEY1)
        val email = intent.getStringExtra(Login.KEY2)

        val welcomeName = findViewById<TextView>(R.id.welcomeName)
        val userEmail = findViewById<TextView>(R.id.userEmail)
        val Username = findViewById<TextView>(R.id.name)

        welcomeName.text = "Welcome " + name
        userEmail.text = "Email  " + email
        Username.text = name
    }
}