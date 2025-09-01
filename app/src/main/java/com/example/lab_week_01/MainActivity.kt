package com.example.lab_week_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Komponen
        val etName = findViewById<EditText>(R.id.etName)
        val etNim = findViewById<EditText>(R.id.etNim)
        val btnSubmitName = findViewById<Button>(R.id.btnSubmitName)
        val btnSubmitNim = findViewById<Button>(R.id.btnSubmitNim)
        val tvResultName = findViewById<TextView>(R.id.tvResultName)
        val tvResultNim = findViewById<TextView>(R.id.tvResultNim)
        val tvErrorNim = findViewById<TextView>(R.id.tvErrorNim)

        // Submit Nama
        btnSubmitName.setOnClickListener {
            val name = etName.text.toString()
            if (name.isNotEmpty()) {
                tvResultName.text = "My name is: $name"
            } else {
                tvResultName.text = "My name is: -"
            }
        }

        // Submit NIM
        btnSubmitNim.setOnClickListener {
            val nim = etNim.text.toString()
            if (nim.length == 11) {
                tvResultNim.text = "My NIM is: $nim"
                tvErrorNim.text = "" // hapus error
            } else {
                tvResultNim.text = "My NIM is: -"
                tvErrorNim.text = getString(R.string.error_nim)
            }
        }
    }
}
