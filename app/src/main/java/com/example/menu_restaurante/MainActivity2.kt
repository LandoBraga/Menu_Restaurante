package com.example.menu_restaurante

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.menu_restaurante.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configuração do View Binding
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSeguinte.setOnClickListener {
            var totalConta = 0.0
            val resumoPedido = StringBuilder()

            // Usando o binding para verificar cada CheckBox
            if (binding.checkFrancesinha.isChecked) {
                totalConta += 12.00
                resumoPedido.append("- Francesinha\n")
            }
            if (binding.checkHamburguer.isChecked) {
                totalConta += 9.50
                resumoPedido.append("- Hambúrguer\n")
            }
            if (binding.checkBatatas.isChecked) {
                totalConta += 3.00
                resumoPedido.append("- Batatas Fritas\n")
            }
            if (binding.checkBebida.isChecked) {
                totalConta += 2.00
                resumoPedido.append("- Bebida\n")
            }

            if (resumoPedido.isEmpty()) {
                resumoPedido.append("Nenhum item selecionado.")
            }

            val intent = Intent(this, MainActivity3::class.java)
            intent.putExtra("TOTAL_CONTA", totalConta)
            intent.putExtra("RESUMO_PEDIDO", resumoPedido.toString())
            startActivity(intent)
        }
    }
}