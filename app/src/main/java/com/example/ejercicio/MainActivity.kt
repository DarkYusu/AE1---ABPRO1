package com.example.ejercicio

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejercicio.databinding.ActivityMainBinding
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val listaEventos = mutableListOf<Evento>()

    companion object {
        private var contadorId: Int? = 0

        fun sumarId(): Int {
            contadorId = (contadorId ?: 0) + 1
            return contadorId!!
        }

        fun ultimoId(): Int? = contadorId
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnGuardar.setOnClickListener {


            val titulo = binding.titulo.text.toString().trim()
            val descripcion = binding.descripcion.text.toString().trim()
            val datePicker =
                MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select date")
                    .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    .build()

            val calendar = Calendar.getInstance()


            val fecha = calendar.time

            if (titulo.isEmpty()) {
                Toast.makeText(this, "Completa el título", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val id = sumarId()
            val evento = Evento(id, titulo, fecha, descripcion)
            listaEventos.add(evento)
            Toast.makeText(this, "Evento guardado", Toast.LENGTH_SHORT).show()
            binding.titulo.text.clear()
            binding.descripcion.text.clear()

        }


        binding.botonOrdenarPorFecha.setOnClickListener {
            val eventosOrdenados: List<Evento> = listaEventos.sortedBy { it.fecha }
            for (evento in eventosOrdenados) {
                println(evento)
            }
        }
        binding.botonUltimoRegistro.setOnClickListener {
            val eventosOrdenados: List<Evento> = listaEventos.sortedBy { it.fecha }
            val eventosFiltrados: List<Evento> = eventosOrdenados.filter { it.id == ultimoId() }
            for (evento in eventosFiltrados) {
                println(evento)
            }
        }
        binding.botonFecha.setOnClickListener {
            // Crear el date picker
            val datePicker =
                MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Selecciona una fecha")
                    .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    .build()

            // Mostrar el date picker
            datePicker.show(supportFragmentManager, "DATE_PICKER")

            // Escuchar cuando seleccionan una fecha
            datePicker.addOnPositiveButtonClickListener { selection ->
                val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val date = Date(selection)
                binding.txtFecha.setText(formatter.format(date))
            }
        }
    }

}