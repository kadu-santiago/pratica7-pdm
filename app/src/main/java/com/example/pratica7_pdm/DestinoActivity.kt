package com.example.pratica7_pdm

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DestinoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_destino)

        val destino = intent.getStringExtra("DESTINO_EXTRA")

        val exibir = findViewById<TextView>(R.id.tvDestino)
        exibir.text = "Destino: $destino"

        val btnMapa = findViewById<Button>(R.id.btnMapa)

        btnMapa.setOnClickListener { mostrarMapa("$destino") }
    }

    fun mostrarMapa(querry: String){
        val gmmIntentUri = Uri.parse("geo:0,0?q=$querry")

        val mapaIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)

        mapaIntent.setPackage("com.google.android.apps.maps")

        startActivity(mapaIntent)
    }
}