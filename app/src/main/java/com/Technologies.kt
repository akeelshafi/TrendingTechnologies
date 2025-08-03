package com

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.akeel.assignment.R

class Technologies : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_technologies)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val appDevBtn = findViewById<androidx.cardview.widget.CardView>(R.id.appDevBtn)
        val webDevBtn = findViewById<androidx.cardview.widget.CardView>(R.id.webDevBtn)
        val iosAppDevBtn = findViewById<androidx.cardview.widget.CardView>(R.id.iosAppDevBtn)
        val mlBtn = findViewById<androidx.cardview.widget.CardView>(R.id.mlBtn)
        val aiBtn = findViewById<androidx.cardview.widget.CardView>(R.id.aiBtn)
        val cyberBtn = findViewById<androidx.cardview.widget.CardView>(R.id.cyberBtn)


    }
}