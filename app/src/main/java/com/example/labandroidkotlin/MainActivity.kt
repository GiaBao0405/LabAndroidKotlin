package com.example.labandroidkotlin

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Example: Set text to a TextView
        val textView = findViewById<TextView>(R.id.textView)
        textView.text = "Welcome to Lab Android Kotlin!"
        
        // Add button to navigate to SecondActivity
        val navigateButton = findViewById<Button>(R.id.navigateButton)
        navigateButton.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("MESSAGE", "Hello from MainActivity!")
            startActivity(intent)
        }
    }
}
