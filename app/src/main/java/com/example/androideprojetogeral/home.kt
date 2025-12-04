package com.example.androideprojetogeral

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ListarPacientes

class home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Botões principais da home levando para as telas de listagem
        findViewById<Button>(R.id.buttonFuncionarios).setOnClickListener {
            startActivity(Intent(this, ListarFuncionarios::class.java))
        }

        findViewById<Button>(R.id.buttonPacientes).setOnClickListener {
            startActivity(Intent(this, ListarPacientes::class.java))
        }

        findViewById<Button>(R.id.buttonAtendimentos).setOnClickListener {
            startActivity(Intent(this, ListarAtendimentos::class.java))
        }

        findViewById<Button>(R.id.buttonQuartos).setOnClickListener {
            startActivity(Intent(this, listarquartos::class.java))
        }
    }
}