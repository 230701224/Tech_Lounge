package com.parvathraj.techlounge

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var studentCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val countText = findViewById<TextView>(R.id.studentCountText)
        val checkInBtn = findViewById<Button>(R.id.checkInButton)
        val checkOutBtn = findViewById<Button>(R.id.checkOutButton)

        checkInBtn.setOnClickListener {
            studentCount++
            countText.text = studentCount.toString()
        }

        checkOutBtn.setOnClickListener {
            if (studentCount > 0) {
                studentCount--
                countText.text = studentCount.toString()
            }
        }
    }
}