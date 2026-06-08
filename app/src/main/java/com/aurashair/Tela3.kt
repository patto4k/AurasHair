package com.aurashair

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class Tela3 : AppCompatActivity() {


    //CRIACAO DAS HORAS DISPONIVEIS PARA AGENDAMENTO
    private val horarios = listOf(
        "08:00","09:00","10:00","11:00",
        "12:00","13:00","14:00","15:00","16:00"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tela3)

        val lista = findViewById<ListView>(R.id.listaHorarios)

        val dataSelecionada = intent.getStringExtra("data") ?: "Data não informada"
        val email = intent.getStringExtra("email") ?: ""
        val nome = intent.getStringExtra("nome") ?: ""

        val ocupados = carregarHorarios(dataSelecionada)
        val livres = horarios.filter { !ocupados.contains(it) }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, livres)
        lista.adapter = adapter

    //BOTAO SEGUIR PARA ENVIAR/MANTER OS DADOS ATE A PROXIMA PAGINA.
        lista.setOnItemClickListener { _, _, position, _ ->

            val horarioSelecionado = livres[position]

            val intent = Intent(this, Tela4::class.java)

            intent.putExtra("horario", horarioSelecionado)
            intent.putExtra("data", dataSelecionada)
            intent.putExtra("email", email)
            intent.putExtra("nome", nome)
            startActivity(intent)
        }
    }

    //SALVAR O HORARIO NO ARQUIVO TXT DO AGENDAMENTO
        private fun carregarHorarios(data: String): List<String> {

            val arquivo = File(filesDir, "agendamentos.txt")

            if (!arquivo.exists()) return emptyList()

            val blocos = arquivo.readText().split("\n\n")

            val horariosOcupados = mutableListOf<String>()

            for (bloco in blocos) {

                if (bloco.contains("Data: $data")) {

                    bloco.lines().forEach { linha ->

                        if (linha.startsWith("Horário:")) {
                            horariosOcupados.add(
                                linha.replace("Horário:", "").trim()
                            )
                        }
                    }
                }
            }

            return horariosOcupados
        }
}