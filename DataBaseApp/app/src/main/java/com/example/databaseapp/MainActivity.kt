package com.example.databaseapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    lateinit var database : DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val Username = findViewById<TextInputEditText>(R.id.name)
        val uniqueName = findViewById<TextInputEditText>(R.id.uniqueName)
        val Useremail = findViewById<TextInputEditText>(R.id.email)
        val Userpassword = findViewById<TextInputEditText>(R.id.password)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val loginBtn = findViewById<TextView>(R.id.loginText)

        loginBtn.setOnClickListener {
            intent = Intent(applicationContext, Login::class.java)
            startActivity(intent)
        }

        btnRegister.setOnClickListener {
            val name = Username.text.toString()
            val uname = uniqueName.text.toString()
            val email = Useremail.text.toString()
            val password = Userpassword.text.toString()

            val user = User(name, uname, email, password)
            database = FirebaseDatabase.getInstance().getReference("Users")
            database.child(uname).setValue(user).addOnSuccessListener {
                Username.text?.clear()
                uniqueName.text?.clear()
                Useremail.text?.clear()
                Userpassword.text?.clear()

                Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show()

                intent = Intent(applicationContext, Login::class.java)
                startActivity(intent)
                finish()

            }.addOnFailureListener {
                Toast.makeText(this, "Failed..", Toast.LENGTH_SHORT).show()
            }

        }

    }
}