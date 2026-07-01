package com.example.menu_restaurante

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.menu_restaurante.databinding.ActivityMain3Binding

class MainActivity3 : AppCompatActivity() {

    private lateinit var binding: ActivityMain3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configuração do View Binding
        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val total = intent.getDoubleExtra("TOTAL_CONTA", 0.0)
        val resumo = intent.getStringExtra("RESUMO_PEDIDO")

        Handler(Looper.getMainLooper()).postDelayed({
            val intentFinal = Intent(this, MainActivity4::class.java)
            intentFinal.putExtra("TOTAL_CONTA", total)
            intentFinal.putExtra("RESUMO_PEDIDO", resumo)
            startActivity(intentFinal)
            finish()
        }, 3000)
    }
}