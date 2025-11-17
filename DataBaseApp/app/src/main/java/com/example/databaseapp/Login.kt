package com.example.databaseapp

import android.content.Intent
import android.health.connect.datatypes.units.Length
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Login : AppCompatActivity() {

    lateinit var database : DatabaseReference

    companion object{
        const val KEY1 = "com.example.databaseapp.Login.name"
        const val KEY2 = "com.example.databaseapp.Login.email"

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val userEmail = findViewById<TextInputEditText>(R.id.email)
        val userPass = findViewById<TextInputEditText>(R.id.password)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val registerText = findViewById<TextView>(R.id.registerText)

        registerText.setOnClickListener {
            intent = Intent(applicationContext, MainActivity::class.java)
            startActivity(intent)
        }

        btnLogin.setOnClickListener {
            val email = userEmail.text.toString()
            val pass = userPass.text.toString()

            if (email != "" && pass != ""){
                readData(email,pass)
            } else {
                Toast.makeText(this, "Enter Yout Login Details...", Toast.LENGTH_SHORT).show()
            }

        }


    }

    private fun readData(email: String,pass : String){
        database = FirebaseDatabase.getInstance().getReference("Users")
        database.child(email).get().addOnSuccessListener {
            if (it.exists()){
                val password = it.child("password").value
                if (password == pass){
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()

                    val name = it.child("name").value
                    val dbEmail = it.child("email").value

                    intent = Intent(applicationContext,Home::class.java)

                    intent.putExtra(KEY1,name.toString())
                    intent.putExtra(KEY2,dbEmail.toString())

                    startActivity(intent)
                    finish()

                } else {
                    Toast.makeText(this, "Wrong Password", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "User DoesNot Exist..",Toast.LENGTH_SHORT).show()
            }
        }
    }
}
