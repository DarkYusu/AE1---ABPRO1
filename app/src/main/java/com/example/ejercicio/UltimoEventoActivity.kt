package com.example.ejercicio

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class UltimoEventoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ultimo_evento)

        val evento = intent.getSerializableExtra("evento") as? Evento
        val textTitulo = findViewById<TextView>(R.id.textTituloUltimo)
        val textFecha = findViewById<TextView>(R.id.textFechaUltimo)
        val textDescripcion = findViewById<TextView>(R.id.textDescripcionUltimo)
        val btnVolver = findViewById<Button>(R.id.btnVolverUltimo)

        evento?.let {
            textTitulo.text = it.titulo
            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            textFecha.text = formatter.format(it.fecha) // Usar directamente el Date
            textDescripcion.text = it.descripcion
        }

        btnVolver.setOnClickListener { finish() }
    }
}
