package com.example.yourappname

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val ageInput = findViewById<EditText>(R.id.edtAge)
        val calculateButton = findViewById<Button>(R.id.btnCalculate)
        val resultText = findViewById<TextView>(R.id.txtResult)

        calculateButton.setOnClickListener {

            val ageText = ageInput.text.toString()

            if (ageText != "") {

                val age = ageText.toInt()

                val yearsTo100 = 100 - age
                val ageMonths = age * 12
                val ageDays = age * 365
                val remainder = age % 5

                val output =
                    "Years until 100: " + yearsTo100 + "\n" +
                            "Age in months: " + ageMonths + "\n" +
                            "Age in days: " + ageDays + "\n" +
                            "Remainder when divided by 5: " + remainder

                resultText.text = output

            } else {
                resultText.text = "Please enter your age"
            }
        }
    }
}