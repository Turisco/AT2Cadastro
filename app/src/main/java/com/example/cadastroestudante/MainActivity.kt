package com.example.cadastroestudante

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNome = findViewById<EditText>(R.id.etNome)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etIdade = findViewById<EditText>(R.id.etIdade)
        val etCurso = findViewById<EditText>(R.id.etCurso)
        val etEndereco = findViewById<EditText>(R.id.etEndereco)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val nome = etNome.text.toString()
            val email = etEmail.text.toString()
            val idade = etIdade.text.toString()
            val curso = etCurso.text.toString()
            val endereco = etEndereco.text.toString()

            if (nome.isEmpty() || email.isEmpty() || idade.isEmpty() || curso.isEmpty() || endereco.isEmpty()) {
                Toast.makeText(this, "Todos os campos são obrigatórios!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ConfirmActivity::class.java)
                intent.putExtra("nome", nome)
                intent.putExtra("email", email)
                intent.putExtra("idade", idade)
                intent.putExtra("curso", curso)
                intent.putExtra("endereco", endereco)
                startActivity(intent)
            }
        }
    }
}