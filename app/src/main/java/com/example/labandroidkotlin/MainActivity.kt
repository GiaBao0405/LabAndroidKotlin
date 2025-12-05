package com.example.labandroidkotlin

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Example: Set text to a TextView
        val textView = findViewById<TextView>(R.id.textView)
        textView.text = "Welcome to Lab Android Kotlin!"
    }
}
