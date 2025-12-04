package com.example.photo_frame_project

import android.media.Image
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.photo_frame_project.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    var currentImage = 0
    lateinit var image : Image
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.previous.setOnClickListener {
            val idCurrentImage = "pic$currentImage"
            val idCurrentImageInt = this.resources.getIdentifier(idCurrentImage, "id", packageName)
            image = findViewById(idCurrentImageInt)
            image.alpha = 0f

        }

    }
}