package com.example.sehatyuk

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etBerat: EditText
    private lateinit var etTinggi: EditText
    private lateinit var etUmur: EditText
    private lateinit var btnBMI: Button
    private lateinit var btnBMR: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etBerat = findViewById(R.id.etBerat)
        etTinggi = findViewById(R.id.etTinggi)
        etUmur = findViewById(R.id.etUmur)
        btnBMI = findViewById(R.id.btnBMI)
        btnBMR = findViewById(R.id.btnBMR)
        tvHasil = findViewById(R.id.tvHasil)

        btnBMI.setOnClickListener {
            if (validateInput()) {
                val berat = etBerat.text.toString().toDouble()
                val tinggi = etTinggi.text.toString().toDouble()

                tvHasil.text = calculateBMI(berat, tinggi)
            }
        }

        btnBMR.setOnClickListener {
            if (validateInput()) {
                val berat = etBerat.text.toString().toDouble()
                val tinggi = etTinggi.text.toString().toDouble()
                val umur = etUmur.text.toString().toInt()

                val hasil = calculateBMR(berat, tinggi, umur)

                tvHasil.text = "BMR Anda : %.2f Kalori".format(hasil)
            }
        }
    }

    private fun validateInput(): Boolean {

        if (etNama.text.isEmpty() ||
            etBerat.text.isEmpty() ||
            etTinggi.text.isEmpty() ||
            etUmur.text.isEmpty()
        ) {
            Toast.makeText(
                this,
                "Lengkapi semua data terlebih dahulu",
                Toast.LENGTH_SHORT
            ).show()

            return false
        }

        return true
    }

    private fun calculateBMI(weight: Double, height: Double): String {

        val tinggiMeter = height / 100

        val bmi = weight / (tinggiMeter * tinggiMeter)

        val kategori = when {
            bmi < 18.5 -> "Kurus"
            bmi < 25 -> "Normal"
            else -> "Kelebihan Berat Badan"
        }

        return "BMI Anda : %.2f\nKategori : %s".format(bmi, kategori)
    }

    private fun calculateBMR(
        weight: Double,
        height: Double,
        age: Int
    ): Double {

        return (10 * weight) + (6.25 * height) - (5 * age) + 5
    }
}