package com.example.ejercicio

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class EventoAdapter(private val eventos: List<Evento>) : RecyclerView.Adapter<EventoAdapter.EventoViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_evento, parent, false)
        return EventoViewHolder(view)
    }

    override fun onBindViewHolder(holder: EventoViewHolder, position: Int) {
        holder.bind(eventos[position])
    }

    override fun getItemCount(): Int = eventos.size

    class EventoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titulo: TextView = itemView.findViewById(R.id.textTitulo)
        private val fecha: TextView = itemView.findViewById(R.id.textFecha)
        private val descripcion: TextView = itemView.findViewById(R.id.textDescripcion)

        fun bind(evento: Evento) {
            titulo.text = evento.titulo
            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            fecha.text = formatter.format(evento.fecha) // Usar directamente el Date
            descripcion.text = evento.descripcion
        }
    }
}
