package com.example.pratica7_pdm

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.net.URLEncoder

class DestinoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_destino)

        val destino = intent.getStringExtra("DESTINO_EXTRA")

        val exibir = findViewById<TextView>(R.id.tvDestino)
        exibir.text = "Destino: $destino"

        val btnMapa = findViewById<Button>(R.id.btnMapa)
        val btnVoo = findViewById<Button>(R.id.btnVoo)
        val btnFotos = findViewById<Button>(R.id.btnFotos)
        val btnPartilha = findViewById<Button>(R.id.btnPartilha)



        btnMapa.setOnClickListener { mostrarMapa(destino ?: "") }

        btnVoo.setOnClickListener {
            val querryVoos = URLEncoder.encode("voos para $destino", "UTF-8")
            val url = "https://www.google.com/search?q=$querryVoos"
            mostrarVoo(url)
        }

        btnFotos.setOnClickListener {
            val querryFotos = URLEncoder.encode("$destino", "UTF-8")
            val url = "https://www.google.com/search?q=${querryFotos}&tbm=isch"
            mostrarFotos(url)
        }

        btnPartilha.setOnClickListener {
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "Estou planejando uma viagem para $destino!")
                type = "text/plain"
            }
            val shareIntent = Intent.createChooser(sendIntent, null)
            startActivity(shareIntent)
        }
    }


    fun mostrarVoo(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }

    fun mostrarFotos(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
    fun mostrarMapa(querry: String){
        val gmmIntentUri = Uri.parse("geo:0,0?q=$querry")

        val mapaIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)

        mapaIntent.setPackage("com.google.android.apps.maps")

        startActivity(mapaIntent)
    }


}