package com.example.zakatemascalculator // Pastikan nama package ini sama dengan projek anda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Ini akan memaparkan layout activity_main yang kita buat tadi
        setContentView(R.layout.activity_main)

        // Pautan komponen UI dari XML
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val rgGoldType = findViewById<RadioGroup>(R.id.rgGoldType)
        val rbKeep = findViewById<RadioButton>(R.id.rbKeep)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

        val tvTotalValue = findViewById<TextView>(R.id.tvTotalValue)
        val tvZakatPayable = findViewById<TextView>(R.id.tvZakatPayable)
        val tvTotalZakat = findViewById<TextView>(R.id.tvTotalZakat)

        btnCalculate.setOnClickListener {
            // Check empty inputs (Error Handling)
            val weightStr = etWeight.text.toString()
            val priceStr = etPrice.text.toString()

            if (weightStr.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill in all input fields!", Toast.LENGTH_SHORT).show()
                if (weightStr.isEmpty()) etWeight.error = "Weight is required"
                if (priceStr.isEmpty()) etPrice.error = "Price is required"
                return@setOnClickListener
            }

            // Convert input to Double safely
            val weight = weightStr.toDoubleOrNull()
            val price = priceStr.toDoubleOrNull()

            if (weight == null || price == null) {
                Toast.makeText(this, "Please enter valid numeric values!", Toast.LENGTH_SHORT).show()
                if (weight == null) etWeight.error = "Invalid weight format"
                if (price == null) etPrice.error = "Invalid price format"
                return@setOnClickListener
            }

            if (weight <= 0.0 || price <= 0.0) {
                Toast.makeText(this, "Values must be greater than 0!", Toast.LENGTH_SHORT).show()
                if (weight <= 0.0) etWeight.error = "Weight must be greater than 0"
                if (price <= 0.0) etPrice.error = "Price must be greater than 0"
                return@setOnClickListener
            }

            // Zakat Calculation Logic
            val totalValue = weight * price
            val zakatPayableValue: Double
            val totalZakat: Double

            if (rbKeep.isChecked) {
                // Gold Keeping: Nisab = 85.0g
                // Calculation: (weight - 85) * price if weight > 85
                if (weight > 85.0) {
                    val weightMinusX = weight - 85.0
                    zakatPayableValue = weightMinusX * price
                    totalZakat = zakatPayableValue * 0.025
                } else {
                    zakatPayableValue = 0.0
                    totalZakat = 0.0
                }
            } else {
                // Gold Wearing: Uruf = 200.0g
                // Calculation: (weight - 200) * price if weight > 200
                if (weight > 200.0) {
                    val weightMinusX = weight - 200.0
                    zakatPayableValue = weightMinusX * price
                    totalZakat = zakatPayableValue * 0.025
                } else {
                    zakatPayableValue = 0.0
                    totalZakat = 0.0
                }
            }

            // Display output to user
            tvTotalValue.text = String.format(Locale.getDefault(), "Total Gold Value: RM %.2f", totalValue)
            tvZakatPayable.text = String.format(Locale.getDefault(), "Zakat Payable Value: RM %.2f", zakatPayableValue)
            tvTotalZakat.text = String.format(Locale.getDefault(), "Total Zakat: RM %.2f", totalZakat)
        }
    }
    // Function to display the menu at the top of the screen
    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Action when Share or About button is clicked
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_share -> {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Calculate your Gold Zakat using this app at: https://github.com/Pamie09/ZakatEmasCalculator")
                }
                startActivity(Intent.createChooser(shareIntent, "Share via"))
                true
            }
            R.id.action_about -> {
                val intent = Intent(this, AboutActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}