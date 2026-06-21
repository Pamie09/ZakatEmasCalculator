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
            // Semak input kosong (Error Handling)
            val weightStr = etWeight.text.toString()
            val priceStr = etPrice.text.toString()

            if (weightStr.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Sila isi semua ruangan input!", Toast.LENGTH_SHORT).show()
                if (weightStr.isEmpty()) etWeight.error = "Berat diperlukan"
                if (priceStr.isEmpty()) etPrice.error = "Harga diperlukan"
                return@setOnClickListener
            }

            // Tukar input kepada jenis data Double secara selamat
            val weight = weightStr.toDoubleOrNull()
            val price = priceStr.toDoubleOrNull()

            if (weight == null || price == null) {
                Toast.makeText(this, "Sila masukkan nilai nombor yang sah!", Toast.LENGTH_SHORT).show()
                if (weight == null) etWeight.error = "Format berat tidak sah"
                if (price == null) etPrice.error = "Format harga tidak sah"
                return@setOnClickListener
            }

            if (weight <= 0.0 || price <= 0.0) {
                Toast.makeText(this, "Nilai mestilah lebih besar dari 0!", Toast.LENGTH_SHORT).show()
                if (weight <= 0.0) etWeight.error = "Berat mestilah melebihi 0"
                if (price <= 0.0) etPrice.error = "Harga mestilah melebihi 0"
                return@setOnClickListener
            }

            // Logik Pengiraan Zakat
            val totalValue = weight * price
            val zakatPayableValue: Double
            val totalZakat: Double

            if (rbKeep.isChecked) {
                // Emas Disimpan: Nisab = 85.0g
                // Pengiraan mengikut dokumen tugasan: (weight - 85) * price jika weight > 85
                if (weight > 85.0) {
                    val weightMinusX = weight - 85.0
                    zakatPayableValue = weightMinusX * price
                    totalZakat = zakatPayableValue * 0.025
                } else {
                    zakatPayableValue = 0.0
                    totalZakat = 0.0
                }
            } else {
                // Emas Dipakai: Uruf = 200.0g
                // Pengiraan mengikut dokumen tugasan: (weight - 200) * price jika weight > 200
                if (weight > 200.0) {
                    val weightMinusX = weight - 200.0
                    zakatPayableValue = weightMinusX * price
                    totalZakat = zakatPayableValue * 0.025
                } else {
                    zakatPayableValue = 0.0
                    totalZakat = 0.0
                }
            }

            // Paparkan Output kepada pengguna
            tvTotalValue.text = String.format(Locale.getDefault(), "Jumlah Nilai Emas: RM %.2f", totalValue)
            tvZakatPayable.text = String.format(Locale.getDefault(), "Nilai Emas Wajib Zakat: RM %.2f", zakatPayableValue)
            tvTotalZakat.text = String.format(Locale.getDefault(), "Jumlah Zakat Wajib Dibayar: RM %.2f", totalZakat)
        }
    }
    // Fungsi untuk memaparkan menu di bahagian atas skrin
    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Fungsi tindakan apabila butang Share atau About ditekan
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_share -> {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    // Tukar link di bawah ini dengan link GitHub anda yang betul
                    putExtra(Intent.EXTRA_TEXT, "Jom guna Aplikasi Kalkulator Zakat Emas ini di: https://github.com/Pamie09/ZakatEmasCalculator")
                }
                startActivity(Intent.createChooser(shareIntent, "Kongsi melalui"))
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