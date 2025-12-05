package com.example.labandroidkotlin

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        
        val textView = findViewById<TextView>(R.id.secondTextView)
        val backButton = findViewById<Button>(R.id.backButton)
        
        // Get data from intent
        val message = intent.getStringExtra("MESSAGE") ?: "No message"
        textView.text = message
        
        backButton.setOnClickListener {
            finish()
        }
    }
}
