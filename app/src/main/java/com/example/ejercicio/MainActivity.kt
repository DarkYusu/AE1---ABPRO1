package com.example.ejercicio

import android.content.Intent
import android.os.Bundle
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
    // Uso de lateinit para inicializar el binding de forma segura (Null Safety)
    private lateinit var binding: ActivityMainBinding
    // Uso de List para almacenar los eventos
    private val listaEventos = mutableListOf<Evento>()
    // Variable para almacenar la fecha seleccionada, demostrando Null Safety
    private var fechaSeleccionada: Long? = null

    companion object {
        // Uso de Companion Object para manejo de ids únicos
        private var contadorId: Int? = 0

        // Función para incrementar el id (función de extensión posible)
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

        // Uso de apply para configurar el listener de ventana
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Listener con lambda para guardar evento
        binding.btnGuardar.setOnClickListener {
            val titulo = binding.titulo.text.toString().trim()
            val descripcion = binding.descripcion.text.toString().trim()
            val fecha = Date(fechaSeleccionada ?: Calendar.getInstance().timeInMillis)
            if (titulo.isEmpty()) {
                Toast.makeText(this, "Completa el título", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val id = sumarId()
            // Uso de also para depuración
            val evento = Evento(id, titulo, fecha, descripcion).also {
                // Se podría agregar lógica extra aquí
            }
            listaEventos.add(evento)
            Toast.makeText(this, "Evento guardado", Toast.LENGTH_SHORT).show()
            binding.titulo.text.clear()
            binding.descripcion.text.clear()
        }

        // Listener con lambda para listar eventos
        binding.botonOrdenarPorFecha.setOnClickListener {
            // Uso de sortedBy para ordenar y filter para filtrar
            val eventosOrdenados: List<Evento> = listaEventos.sortedBy { it.fecha }
            if (eventosOrdenados.isEmpty()) {
                Toast.makeText(this, "No hay eventos registrados", Toast.LENGTH_SHORT).show()
            } else {
                eventosOrdenados.forEach { println(it) }
                val intent = Intent(this, ListaEventosActivity::class.java)
                intent.putExtra("eventos", ArrayList(eventosOrdenados))
                startActivity(intent)
            }
        }
        // Listener para mostrar el último evento por id
        binding.botonUltimaActividad.setOnClickListener {
            val ultimoId = ultimoId()
            val ultimoEvento = listaEventos.find { it.id == ultimoId }
            if (ultimoEvento != null) {
                println(ultimoEvento)
                val intent = Intent(this, UltimoEventoActivity::class.java)
                intent.putExtra("evento", ultimoEvento)
                startActivity(intent)
            } else {
                Toast.makeText(this, "No hay eventos registrados", Toast.LENGTH_SHORT).show()
            }
        }
        // Listener para seleccionar fecha usando lambda
        binding.botonFecha.setOnClickListener {
            val datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Selecciona una fecha")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build()
            datePicker.show(supportFragmentManager, "DATE_PICKER")
            datePicker.addOnPositiveButtonClickListener { selection ->
                fechaSeleccionada = selection
                val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val date = Date(selection)
                binding.txtFecha.setText(formatter.format(date))
            }
        }
    }

}