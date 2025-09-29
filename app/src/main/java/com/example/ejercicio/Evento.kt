package com.example.ejercicio

import java.io.Serializable

// Clase Evento para almacenar los datos de cada evento
data class EventoKotlin(
    val id: Int,
    val titulo: String,
    val fecha: Long, // Usar Long para timestamp
    val descripcion: String
) : Serializable {
    override fun toString(): String {
        return "EventoKotlin(id=$id, titulo='$titulo', fecha=$fecha, descripcion='$descripcion')"
    }
}
