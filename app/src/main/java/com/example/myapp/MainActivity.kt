package com.example.myapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvTitle = findViewById<TextView>(R.id.tvTitleMain)
        val edtName = findViewById<EditText>(R.id.edtName)
        val btnAccept = findViewById<Button>(R.id.btnAccept)

        tvTitle.text = "Pantalla Principal"

        btnAccept.setOnClickListener {
            val nombre = edtName.text.toString().trim()
            // Si quieres validar nombre obligatorio:
            if (nombre.isEmpty()) {
                edtName.error = "Ingresa tu nombre"
                return@setOnClickListener
            }

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("EXTRA_NAME", nombre)
            startActivity(intent)
        }
    }
}
