package com.example.appentrenamiento

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appentrenamiento.adapter.ResultadosAdapter
import com.example.appentrenamiento.databinding.ActivityResultsBinding
import com.example.appentrenamiento.modelo.EntrenamientoConEjercicio
import com.example.appentrenamiento.modelo.ItemResultado
import com.example.appentrenamiento.viewmodel.EjerciciosViewModel
import com.example.appentrenamiento.viewmodel.EntrenamientoRealizadoViewModel
import com.example.appentrenamiento.viewmodel.PesoCorporalViewModel
import com.example.appentrenamiento.viewmodel.SesionEntrenamientoViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


class ResultsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultsBinding

    private val entrenamientoRealizadoViewModel: EntrenamientoRealizadoViewModel by viewModels()
    private val ejerciciosViewModel: EjerciciosViewModel by viewModels()
    private val pesoCorporalViewModel: PesoCorporalViewModel by viewModels()
    private val sesionEntrenamientoViewModel: SesionEntrenamientoViewModel by viewModels()

    private var fechaSeleccionada: Long? = null
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    // Variables para recibir parámetros
    private var mostrarPesos: Boolean = true
    private var mostrarEntrenamientos: Boolean = true
    private var filtroTipo: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recibir parámetros del Intent con getExtra
        mostrarPesos = intent.getBooleanExtra("MOSTRAR_PESOS", true)
        mostrarEntrenamientos = intent.getBooleanExtra("MOSTRAR_ENTRENAMIENTOS", true)

        // Recibir parámetros del Bundle
        intent.extras?.let { bundle ->
            filtroTipo = bundle.getInt("FILTRO_TIPO", 0)
        }

        binding.bottomNavigation.selectedItemId = R.id.nav_results

        val adapter = ResultadosAdapter()
        val recyclerView = binding.recyclerviewResults
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Observamos los entrenamientos con sus ejercicios
        entrenamientoRealizadoViewModel.entrenamientosConEjercicio.observe(this) { entrenamientosConEjercicio ->
            // Si no hay filtro activo, combinamos con los pesos
            if (!sesionEntrenamientoViewModel.isFiltroActivo()) {
                combinarYMostrarResultados(entrenamientosConEjercicio, pesoCorporalViewModel.data.value ?: emptyList())
            }
        }

        // Observamos los pesos corporales
        pesoCorporalViewModel.data.observe(this) { pesos ->
            // Si no hay filtro activo, combinamos con los entrenamientos
            if (!sesionEntrenamientoViewModel.isFiltroActivo()) {
                combinarYMostrarResultados(entrenamientoRealizadoViewModel.entrenamientosConEjercicio.value ?: emptyList(), pesos)
            }
        }

        // Observamos las sesiones filtradas
        sesionEntrenamientoViewModel.sesionesFiltradas.observe(this) { sesionesFiltradas ->
            if (sesionEntrenamientoViewModel.isFiltroActivo() && fechaSeleccionada != null) {
                // Extraemos los entrenamientos realizados de las sesiones filtradas
                val entrenamientosFiltrados = mutableListOf<EntrenamientoConEjercicio>()
                sesionesFiltradas.forEach { sesion ->
                    // Aquí filtramos los entrenamientos que pertenecen a las sesiones filtradas
                    entrenamientoRealizadoViewModel.entrenamientosConEjercicio.value?.let { todos ->
                        val entrenamientosDeSesion = todos.filter {
                            it.entrenamiento.sesionId == sesion.sesion.id
                        }
                        entrenamientosFiltrados.addAll(entrenamientosDeSesion)
                    }
                }

                // Filtrar pesos por la misma fecha
                val pesosFiltrados = filtrarPesosPorFecha(fechaSeleccionada!!)

                // Combinar y mostrar
                combinarYMostrarResultados(entrenamientosFiltrados, pesosFiltrados)
            }
        }

        // Configurar botones de filtrado
        configurarFiltrado()

        //Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener{ item ->
            when(item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MenuActivity::class.java))
                    true
                }
                R.id.nav_calendar -> {
                    startActivity(Intent(this, CalendarActivity::class.java))
                    true
                }
                R.id.nav_about -> {
                    startActivity(Intent(this, AcercaDeActivity::class.java))
                    true
                }
                R.id.nav_results -> {
                    true
                }
                else -> false
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun configurarFiltrado() {
        // Botón para seleccionar fecha
        binding.btnSeleccionarFecha.setOnClickListener {
            mostrarDatePicker { fecha ->
                fechaSeleccionada = fecha
                binding.btnSeleccionarFecha.text = dateFormat.format(Date(fecha))
                aplicarFiltro()
            }
        }

        // Botón para limpiar el filtro
        binding.btnLimpiarFiltro.setOnClickListener {
            limpiarFiltro()
        }
    }

    private fun mostrarDatePicker(onDateSelected: (Long) -> Unit) {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, day ->
                calendar.set(year, month, day, 0, 0, 0)
                calendar.set(Calendar.MILLISECOND, 0)
                onDateSelected(calendar.timeInMillis)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun aplicarFiltro() {
        sesionEntrenamientoViewModel.filtrarPorFecha(fechaSeleccionada)
    }

    private fun limpiarFiltro() {
        fechaSeleccionada = null
        binding.btnSeleccionarFecha.text = "Seleccionar fecha"
        sesionEntrenamientoViewModel.limpiarFiltro()

        // Volver a mostrar todos los entrenamientos y pesos
        combinarYMostrarResultados(
            entrenamientoRealizadoViewModel.entrenamientosConEjercicio.value ?: emptyList(),
            pesoCorporalViewModel.data.value ?: emptyList()
        )
    }

    private fun combinarYMostrarResultados(
        entrenamientos: List<EntrenamientoConEjercicio>,
        pesos: List<com.example.appentrenamiento.modelo.PesoCorporal>
    ) {
        val items = mutableListOf<ItemResultado>()

        // Añadir entrenamientos solo si el parámetro lo permite
        if (mostrarEntrenamientos) {
            entrenamientos.forEach { entrenamiento ->
                items.add(ItemResultado.ItemEntrenamiento(entrenamiento))
            }
        }

        // Añadir pesos solo si el parámetro lo permite
        if (mostrarPesos) {
            pesos.forEach { peso ->
                items.add(ItemResultado.ItemPeso(peso))
            }
        }

        // Mostrar en el adapter
        (binding.recyclerviewResults.adapter as? ResultadosAdapter)?.setDataMixta(items)
    }

    private fun filtrarPesosPorFecha(fecha: Long): List<com.example.appentrenamiento.modelo.PesoCorporal> {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = fecha
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        val inicioDia = calendar.timeInMillis

        calendar.add(Calendar.DAY_OF_MONTH, 1)
        val finDia = calendar.timeInMillis

        return pesoCorporalViewModel.data.value?.filter { peso ->
            val pesoTime = peso.fecha.time
            pesoTime >= inicioDia && pesoTime < finDia
        } ?: emptyList()
    }
}