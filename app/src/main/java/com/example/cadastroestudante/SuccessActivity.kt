package com.example.cadastroestudante

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val tvDados = findViewById<TextView>(R.id.tvDados)

        val nome = intent.getStringExtra("nome") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val idade = intent.getStringExtra("idade") ?: ""
        val curso = intent.getStringExtra("curso") ?: ""
        val endereco = intent.getStringExtra("endereco") ?: ""

        tvDados.text = """
            Dados confirmados com sucesso!
            Nome: $nome
            Email: $email
            Idade: $idade
            Curso: $curso
            Endereço: $endereco
        """.trimIndent()
    }
}