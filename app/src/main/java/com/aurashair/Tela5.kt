
package com.aurashair

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class Tela5 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tela5)

    //VARIAVEIS PARA EXIBICAO DO RESULTADO APOS FINALIZACAO DO AGENDAMENTO.
        val txtResumo = findViewById<TextView>(R.id.txtResumo)
        val btnInicio = findViewById<Button>(R.id.btnInicio)
        val nome = intent.getStringExtra("nome")
        val email = intent.getStringExtra("email")
        val data = intent.getStringExtra("data")
        val horario = intent.getStringExtra("horario")
        val cabeleireiro = intent.getStringExtra("cabeleireiro")

    //MENSAGEM DE CONFIRMACAO DO AGENDAMENTO
        val resumo = """
            Agendamento Confirmado!
            
            Nome: $nome
            Email: $email
            Data: $data
            Horário: $horario
            Cabeleireiro: $cabeleireiro
            
            Obrigado pela preferência!
            Aura's Hair
        """.trimIndent()

        txtResumo.text = resumo

    //SALVA TODOS OS DADOS NO ARQUIVO .TXT CRIADO PARA ARMAZENAR OS DADOS.
        val arquivo = File(filesDir, "agendamentos.txt")
        arquivo.appendText(resumo + "\n\n")

    //BOTAO DE RETORNO PARA O INICIO DO APP - RETORNA PARA NOVO LOGIN
        btnInicio.setOnClickListener {
            val intent = Intent(this, Tela1::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }
}

//CASO UTILIZAR O FIREBASE ATIVO, SERIA NECESSARIO RECONFIGURAR O CODIGO E ATIVAR O MESMO.
//import com.google.firebase.firestore.FirebaseFirestore
//
//val db = FirebaseFirestore.getInstance()
//
//val agendamento = hashMapOf(
//    "nome" to nome,
//    "email" to email,
//    "data" to data,
//    "horario" to horario,
//    "barbeiro" to barbeiro,
//    "timestamp" to System.currentTimeMillis()
//)
//
//db.collection("agendamentos")
//    .add(agendamento)
//    .addOnSuccessListener {
//        Toast.makeText(
//            this,
//            "Agendamento realizado!",
//            Toast.LENGTH_LONG
//        ).show()
//    }
//    .addOnFailureListener {
//        Toast.makeText(
//            this,
//            "Erro ao salvar",
//            Toast.LENGTH_LONG
//        ).show()
//    }
