package com.example.onlineorganizationmanagementapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private val employeeViewModel: EmployeeViewModel by viewModels {
        EmployeeViewModelFactory((application as OrganizationApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)
        val adapter = EmployeeListAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        employeeViewModel.allEmployees.observe(this) {
            employees -> employees.let { adapter.submitList(it) }
        }

        val fab = findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener {
            // For now, we'll just add a dummy employee
            val employee = com.example.onlineorganizationmanagementapp.data.Employee(
                name = "John Doe",
                department = "IT",
                position = "Software Engineer",
                salary = 75000.0
            )
            employeeViewModel.insert(employee)
        }
    }
}