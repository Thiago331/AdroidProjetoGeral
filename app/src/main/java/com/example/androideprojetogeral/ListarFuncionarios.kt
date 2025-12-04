package com.example.androideprojetogeral

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListarFuncionarios : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_listar_funcionarios)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Abrir tela de criação de funcionário
        findViewById<Button>(R.id.buttonNovoFuncionario).setOnClickListener {
            startActivity(Intent(this, CriarFuncionarios::class.java))
        }

        // Abrir tela de detalhes (info) do funcionário
        findViewById<TextView>(R.id.textVerFuncionario).setOnClickListener {
            startActivity(Intent(this, infoFuncionario::class.java))
        }

        // Abrir tela de edição do funcionário
        findViewById<TextView>(R.id.textEditarFuncionario).setOnClickListener {
            startActivity(Intent(this, EditarFuncionarios::class.java))
        }
    }
}