package com.example.temperature_convertor

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.tempInput)
        val cToF = findViewById<Button>(R.id.cToFBtn)
        val fToC = findViewById<Button>(R.id.fToCBtn)
        val result = findViewById<TextView>(R.id.resultText)

        // Celsius → Fahrenheit
        cToF.setOnClickListener {

            val value = input.text.toString()

            if (value.isEmpty()) {
                Toast.makeText(this, "Enter temperature first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val celsius = value.toDouble()
            val fahrenheit = (celsius * 9/5) + 32

            result.text = "Fahrenheit: %.2f °F".format(fahrenheit)
        }

        // Fahrenheit → Celsius
        fToC.setOnClickListener {

            val value = input.text.toString()

            if (value.isEmpty()) {
                Toast.makeText(this, "Enter temperature first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fahrenheit = value.toDouble()
            val celsius = (fahrenheit - 32) * 5/9

            result.text = "Celsius: %.2f °C".format(celsius)
        }
    }
}