package com.example.myapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvTitle = findViewById<TextView>(R.id.tvTitleSecond)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val cardTitle = findViewById<TextView>(R.id.cardTitle)
        val cardSubtitle = findViewById<TextView>(R.id.cardSubtitle)
        val cardImage = findViewById<ImageView>(R.id.cardImage)
        val extraImage = findViewById<ImageView>(R.id.extraImage)
        val btnGoHome = findViewById<Button>(R.id.btnGoHome)
        val btnOpenCuvalles = findViewById<Button>(R.id.btnOpenCuvalles)

        tvTitle.text = "Segunda Pantalla"
        cardTitle.text = "Título de la Card"
        cardSubtitle.text = "Subtítulo de la Card"

        // Cargar imagen desde drawable (sample_image.png)
        cardImage.setImageResource(R.drawable.sample_image)
        extraImage.setImageResource(R.drawable.sample_image)

        // Mostrar el nombre pasado desde MainActivity
        val nombre = intent.getStringExtra("EXTRA_NAME")
        tvWelcome.text = "Bienvenido, ${nombre ?: "invitado"}"

        btnGoHome.setOnClickListener {
            // Regresa a la pantalla anterior (inicio)
            finish()
        }

        btnOpenCuvalles.setOnClickListener {
            // Intent para abrir una página web de "Cuvalles".
            // Cambia la URL por la real si la tienes.
            val url = "https://example.com/cuvalles"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            // Verifica que exista app para manejar el intent
            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            }
        }
    }
}
