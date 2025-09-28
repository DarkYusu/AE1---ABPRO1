package com.example.ejercicio

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaEventosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_eventos)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewEventos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val eventos = intent.getSerializableExtra("eventos") as? ArrayList<Evento> ?: arrayListOf()
        recyclerView.adapter = EventoAdapter(eventos)

        val btnVolver = findViewById<Button>(R.id.btnVolverLista)
        btnVolver.setOnClickListener { finish() }
    }
}
