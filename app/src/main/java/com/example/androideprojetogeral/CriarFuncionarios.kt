package com.example.androideprojetogeral

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CriarFuncionarios : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_criar_funcionarios)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Apenas fecha a tela voltando para a lista
        findViewById<Button>(R.id.buttonCancelarCriacaoFuncionario).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.buttonSalvarCriacaoFuncionario).setOnClickListener {
            // Aqui no futuro poderia salvar o novo funcionário
            finish()
        }
    }
}