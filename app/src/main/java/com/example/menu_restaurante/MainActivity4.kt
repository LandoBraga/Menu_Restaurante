package com.example.menu_restaurante

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.menu_restaurante.databinding.ActivityMain4Binding

class MainActivity4 : AppCompatActivity() {

    private lateinit var binding: ActivityMain4Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflar o layout com View Binding
        binding = ActivityMain4Binding.inflate(layoutInflater)
        setContentView(binding.root)

        //Recuperar os dados que vieram do ecrã anterior (Intent)
        val total = intent.getDoubleExtra("TOTAL_CONTA", 0.0)
        val resumo = intent.getStringExtra("RESUMO_PEDIDO")

        //Atribuir os valores diretamente aos componentes usando o binding
        binding.textResumo.text = resumo
        binding.textTotal.text = "Total a Pagar: %.2f€".format(total)
    }
}