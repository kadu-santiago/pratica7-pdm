package com.example.pratica7_pdm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etDestino : EditText
    private lateinit var btnProximo : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnProximo = findViewById<Button>(R.id.btn_proximo)
        etDestino = findViewById<EditText>(R.id.et_destino)

        btnProximo.setOnClickListener {
            val intent = Intent(this, DestinoActivity::class.java).apply {
                putExtra("DESTINO_EXTRA", etDestino.text.toString())
            }
            startActivity(intent)
        }

    }
}