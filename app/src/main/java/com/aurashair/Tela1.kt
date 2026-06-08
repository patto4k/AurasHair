package com.aurashair

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.util.*

class Tela1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tela1)

    //VARIAVEIS INICIAIS PARA ACESSO.
        val txtSaudacao = findViewById<TextView>(R.id.txtSaudacao)
        val edtNome = findViewById<EditText>(R.id.edtNome)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val btnAcessar = findViewById<Button>(R.id.btnAcessar)

        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

    //MENSAGEM DE BOAS VINDAS.
        txtSaudacao.text = when {
            hora < 12 -> "Bom dia!                      Ó Grandioso farmer"
            hora < 18 -> "Boa tarde!                      Ó Grandioso farmer"
            else -> "Boa noite!                     Ó Grandioso farmer"
        }

    //RECEBER OS DADOS DE LOGIN, NOME E EMAIL.
        btnAcessar.setOnClickListener {

            val nome = edtNome.text.toString().trim()
            val email = edtEmail.text.toString().trim()

            if (nome.isEmpty()) {
                edtNome.error = "Digite seu nome"
                edtNome.requestFocus()
                return@setOnClickListener
            }

            if (email.isEmpty()) {
                edtEmail.error = "Digite seu email"
                edtEmail.requestFocus()
                return@setOnClickListener
            }

    //VALIDACAO SE OS CAMPOS DE NOME E EMAIL FORAM PREENCHIDOS.
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.error = "Email inválido"
                edtEmail.requestFocus()
                return@setOnClickListener
            }

    //CRIACAO DO ARQUIVO TXT PARA SALVAR OS DADOS PARA CONSULTA DO AGENDAMENTO.
            val arquivo = File(filesDir, "login.txt")
            arquivo.appendText("Nome: $nome | Email: $email\n")

    //TRANSMITIR VALORES ENTRE AS TELAS.
            val intent = Intent(this, Tela2::class.java)
            intent.putExtra("nome", nome)
            intent.putExtra("email", email)
            startActivity(intent)
        }
    }
}