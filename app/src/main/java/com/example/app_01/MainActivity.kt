package com.example.app_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spn_Sexo = findViewById<Spinner>(R.id.spn_Sexo)
        val edt_Idade = findViewById<EditText>(R.id.txt_Idade)
        val btn_Calcular = findViewById<Button>(R.id.btn_Calcular)
        val txt_Resultado = findViewById<TextView>(R.id.txt_Resultado)


        val opcoesSexo = listOf("Selecione", "Masculino", "Feminino")
        spn_Sexo.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            opcoesSexo
        )


        btn_Calcular.setOnClickListener {
            val idadeStr = edt_Idade.text.toString().trim()
            val sexo = spn_Sexo.selectedItem as String


            if (sexo == "Selecione") {
                Toast.makeText(this, "Por favor, selecione o sexo.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            if (idadeStr.isEmpty()) {
                Toast.makeText(this, "Por favor, informe sua idade.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val idade = try {
                idadeStr.toInt()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Idade inválida! Digite apenas números.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            if (idade <= 0) {
                Toast.makeText(this, "A idade deve ser maior que zero.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val idadeAposentadoria = if (sexo == "Masculino") 65 else 62

            val anosRestantes = idadeAposentadoria - idade

            val mensagem = when {
                anosRestantes > 0 -> "Faltam $anosRestantes anos para você se aposentar."
                anosRestantes == 0 -> "Você atinge a idade de aposentadoria este ano!"
                else -> "Você já atingiu a idade para se aposentar!"
            }

            txt_Resultado.text = mensagem
        }
    }
}
