package com.example.dialougboxepisode

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.dialougboxepisode.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding
    lateinit var dialog : Dialog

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

        binding.button1.setOnClickListener {
            val builder1 = AlertDialog.Builder(this)
            builder1.setIcon(R.drawable.exit)
            builder1.setTitle("Are You Sure")
            builder1.setMessage("Do you want to exit")

            builder1.setPositiveButton("Yes", DialogInterface.OnClickListener { DialogInterface, int ->
                finish()
            })

            builder1.setNegativeButton("No", DialogInterface.OnClickListener { DialogInterface, i ->
                // Code that executed after Clik on no
            })
            builder1.show()
        }

        binding.button2.setOnClickListener {
            val options = arrayOf("C","C++","Java","Python")
            val builder2 = AlertDialog.Builder(this)

            builder2.setTitle("Subjects")
            builder2.setSingleChoiceItems(options, 0, DialogInterface.OnClickListener { dialog, which ->
                // What action should be performed when user click on any items
                Toast.makeText(this, "You Clicked On ${options[which]}", Toast.LENGTH_SHORT).show()
            })

            builder2.setPositiveButton("Accept", DialogInterface.OnClickListener { DialogInterface, i ->
                Toast.makeText(this, "You Successfully Selected", Toast.LENGTH_SHORT).show()
            })
            builder2.setNegativeButton("Decline", DialogInterface.OnClickListener { DialogInterface, i ->
                Toast.makeText(this, "You Ended Dialoug", Toast.LENGTH_SHORT).show()
            })

            builder2.show()

        }

        binding.button3.setOnClickListener {
            val options = arrayOf("C","C++","Java","Python")
            val builder3 = AlertDialog.Builder(this)
            builder3.setTitle("Multi Subjects")
            builder3.setMultiChoiceItems(options, null, DialogInterface.OnMultiChoiceClickListener { dialog, which, isChecked ->
                Toast.makeText(this, "You Clicked On ${options[which]}", Toast.LENGTH_SHORT).show()
            })

            builder3.setPositiveButton("Accept", DialogInterface.OnClickListener { DialogInterface, i ->
                Toast.makeText(this, "You Successfully Selected", Toast.LENGTH_SHORT).show()
            })
            builder3.setNegativeButton("Decline", DialogInterface.OnClickListener { DialogInterface, i ->
                Toast.makeText(this, "You Ended Dialoug", Toast.LENGTH_SHORT).show()
            })

            builder3.show()

        }

        // Custom Dialoug Box Program

        dialog = Dialog(this)
        dialog.setContentView(R.layout.custom_dialog_box)
        dialog.window?.setBackgroundDrawable(getDrawable(R.drawable.bg_custom_dialoug_box))

        val nextExam = dialog.findViewById<Button>(R.id.nextExam)
        val feedback = dialog.findViewById<Button>(R.id.feedback)

        binding.customBtn.setOnClickListener {
            dialog.show()
        }

    }
}