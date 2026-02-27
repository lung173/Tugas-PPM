package com.example.volumeapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etSisi = findViewById<EditText>(R.id.etSisi)
        val btnKubus = findViewById<Button>(R.id.btnKubus)
        val tvHasilKubus = findViewById<TextView>(R.id.tvHasilKubus)

        val etJariTabung = findViewById<EditText>(R.id.etJariTabung)
        val etTinggiTabung = findViewById<EditText>(R.id.etTinggiTabung)
        val btnTabung = findViewById<Button>(R.id.btnTabung)
        val tvHasilTabung = findViewById<TextView>(R.id.tvHasilTabung)

        val etJariBola = findViewById<EditText>(R.id.etJariBola)
        val btnBola = findViewById<Button>(R.id.btnBola)
        val tvHasilBola = findViewById<TextView>(R.id.tvHasilBola)

        btnKubus.setOnClickListener {
            val sisi = etSisi.text.toString().toDoubleOrNull()
            if (sisi != null) {
                val volume = sisi.pow(3)
                tvHasilKubus.text = "Volume Kubus = $volume"
            } else {
                tvHasilKubus.text = "Input tidak valid"
            }
        }

        btnTabung.setOnClickListener {
            val r = etJariTabung.text.toString().toDoubleOrNull()
            val t = etTinggiTabung.text.toString().toDoubleOrNull()

            if (r != null && t != null) {
                val volume = Math.PI * r.pow(2) * t
                tvHasilTabung.text = "Volume Tabung = %.2f".format(volume)
            } else {
                tvHasilTabung.text = "Input tidak valid"
            }
        }

        btnBola.setOnClickListener {
            val r = etJariBola.text.toString().toDoubleOrNull()
            if (r != null) {
                val volume = (4.0/3.0) * Math.PI * r.pow(3)
                tvHasilBola.text = "Volume Bola = %.2f".format(volume)
            } else {
                tvHasilBola.text = "Input tidak valid"
            }
        }
    }
}