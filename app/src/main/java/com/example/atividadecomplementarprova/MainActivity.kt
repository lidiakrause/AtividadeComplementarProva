package com.example.atividadecomplementarprova

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val largura = findViewById<EditText>(R.id.largura)
        val altura = findViewById<EditText>(R.id.altura)

        val txtArea = findViewById<TextView>(R.id.txtArea)
        val txtPerimetro = findViewById<TextView>(R.id.txtPerimetro)
        val btnArea = findViewById<Button>(R.id.btnArea)

        val tempo = findViewById<EditText>(R.id.tempo)
        val velocidade = findViewById<EditText>(R.id.velocidade)
        val media = findViewById<EditText>(R.id.media)

        val txtCombustivel = findViewById<TextView>(R.id.txtCombustivel)
        val btnCombustivel = findViewById<Button>(R.id.btnCombustivel)

        btnArea.setOnClickListener {
            val b = largura.text.toString().toDoubleOrNull() ?: 0.0
            val a = altura.text.toString().toDoubleOrNull() ?: 0.0

            txtArea.text = (b * a).toString()
            txtPerimetro.text = (2 * (b + a)).toString()
        }

        btnCombustivel.setOnClickListener {
            val t = tempo.text.toString().toDoubleOrNull() ?: 0.0
            val v = velocidade.text.toString().toDoubleOrNull() ?: 0.0
            val m = media.text.toString().toDoubleOrNull() ?: 1.0

            txtCombustivel.text = ((t * v) / m).toString()
        }
    }
}