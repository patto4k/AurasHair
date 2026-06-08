
package com.aurashair

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CalendarView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class Tela2 : AppCompatActivity() {

    private var dataSelecionada = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    ).format(Date())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tela2)

    //VARIAVEIS PARA A TELA 2.
        val calendario = findViewById<CalendarView>(R.id.calendarView)
        val btnContinuar = findViewById<Button>(R.id.btnContinuar)
        val btnConsultar = findViewById<Button>(R.id.btnConsultar)

    //VINCULO DO EMAIL PARA A DATA SELECIONADA.
        val email = intent.getStringExtra("email") ?: ""
        val nome = intent.getStringExtra("nome") ?: ""
        calendario.setOnDateChangeListener { _, year, month, day ->
            dataSelecionada = "$day/${month + 1}/$year"
        }

    //BOTAO PARA CONTINUAR E ENVIAR OS DADOS NECESSARIOS PARA A PROXIMA PAGINA.
        btnContinuar.setOnClickListener {

            val intent = Intent(this, Tela3::class.java)

            intent.putExtra("data", dataSelecionada)
            intent.putExtra("email", email)
            intent.putExtra("nome", nome)

            startActivity(intent)
        }

    //BOTAO DE CONSULTA, VINCULADO AO EMAIL FEITO NO PRIMEIRO CADASTRO/AGENDAMENTO.
        btnConsultar.setOnClickListener {

            val arquivo = File(filesDir, "agendamentos.txt")

            if (!arquivo.exists()) {
                AlertDialog.Builder(this)
                    .setTitle("Consulta")
                    .setMessage("Nenhum agendamento encontrado.")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            val emailUsuario = intent.getStringExtra("email") ?: ""

        //ESSE AQUI FOI O GEMINI DO ANDROID STUDIO QUE FEZ "CORRIGINDO", NUMTINDI DIREITO...
            val blocos = arquivo.readText().split("\n\n")

            val resultados = blocos.filter {
                it.contains("Email: $emailUsuario", ignoreCase = true)
            }

        //RETORNO PARA CASO TENHA OU NAO AGENDAMENTO.
            AlertDialog.Builder(this)
                .setTitle("Seus Agendamentos")
                .setMessage(
                    if (resultados.isNotEmpty())
                        resultados.joinToString("\n\n")
                    else
                        "Nenhum agendamento encontrado para este email."
                )
                .setPositiveButton("OK", null)
                .show()
        }
    }
}
