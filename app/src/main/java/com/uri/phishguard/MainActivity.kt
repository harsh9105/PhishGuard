package com.uri.phishguard

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        val etInput = findViewById<EditText>(R.id.etSuspiciousText)
        val btnScan = findViewById<Button>(R.id.btnScan)

        btnScan.setOnClickListener {
            val text = etInput.text.toString().trim()

            if (text.isEmpty()) {
                Toast.makeText(this, "Please paste a message first", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "AI Analysis Started...", Toast.LENGTH_SHORT).show()
                // Yaha hum baad me Gemini AI ka code daalenge
            }
        }
    }
}