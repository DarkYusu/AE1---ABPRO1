package com.example.ejercicio;

import java.io.Serializable;
import java.util.Date;

public class Evento implements Serializable {
    private int id;
    private String titulo;
    private Date fecha;
    private String descripcion;

    public Evento(int id, String titulo, Date fecha, String descripcion) {
        this.id = id;
        this.titulo = titulo;
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Evento{" + "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", fecha=" + fecha +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
