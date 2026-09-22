package com.yourname.and101_project4_starter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yourname.and101_project4_starter.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.calculateButton.setOnClickListener {
            val billAmount = binding.billInput.text.toString().toDoubleOrNull() ?: 0.0
            val numPeople = binding.peopleInput.text.toString().toIntOrNull() ?: 1

            val tipPercentage = when (binding.tipRadioGroup.checkedRadioButtonId) {
                R.id.tip15 -> 0.15
                R.id.tip18 -> 0.18
                R.id.tip20 -> 0.20
                else -> 0.15
            }

            val totalTip = billAmount * tipPercentage
            val tipPerPerson = totalTip / numPeople
            binding.resultText.text = String.format(Locale.US, "$%.2f", tipPerPerson)
        }
    }
}