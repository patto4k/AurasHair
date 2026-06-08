package com.aurashair

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Tela4 : AppCompatActivity() {

    //TELA ONDE MOSTRA OS 'CABELEIREIROS' PARA SER ESCOLHIDO
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tela4)

        findViewById<Button>(R.id.btn1).setOnClickListener {
            abrir("SON GOKU")
        }

        findViewById<Button>(R.id.btn2).setOnClickListener {
            abrir("MR. BURRO")
        }

        findViewById<Button>(R.id.btn3).setOnClickListener {
            abrir("MASTER BOB")
        }
    }

    //BOTAO SEGUIR PARA ENVIAR/MANTER OS DADOS ATE A PROXIMA PAGINA.
    private fun abrir(nome: String) {
        val i = Intent(this, Tela5::class.java)
        i.putExtra("cabeleireiro", nome)
        i.putExtra("horario", intent.getStringExtra("horario"))
        i.putExtra("data", intent.getStringExtra("data"))
        i.putExtra("email", intent.getStringExtra("email"))
        i.putExtra("nome", intent.getStringExtra("nome"))
        startActivity(i)
    }
}