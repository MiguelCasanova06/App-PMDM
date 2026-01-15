package com.example.appentrenamiento

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.appentrenamiento.databinding.ActivityCalendarBinding
import com.example.appentrenamiento.modelo.SesionEntrenamiento
import com.example.appentrenamiento.viewmodel.SesionEntrenamientoViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CalendarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalendarBinding
    private lateinit var sesionViewModel: SesionEntrenamientoViewModel

    // Mapa para guardar las sesiones por fecha
    private val sesionesPorFecha = mutableMapOf<String, SesionEntrenamiento>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar ViewModel
        sesionViewModel = ViewModelProvider(this).get(SesionEntrenamientoViewModel::class.java)

        // Resaltar el ítem correcto en el menú
        binding.bottomNavigation.selectedItemId = R.id.nav_calendar

        // Observar las sesiones de entrenamiento desde la base de datos
        sesionViewModel.data.observe(this) { sesiones ->
            cargarSesionesCompletadas(sesiones)
        }

        // Listener del CalendarView para cuando el usuario selecciona una fecha
        binding.calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val fechaSeleccionada = String.format(Locale.getDefault(), "%02d/%02d/%04d", dayOfMonth, month + 1, year)

            // Buscar si hay entrenamiento en esa fecha
            val sesion = sesionesPorFecha[fechaSeleccionada]

            if (sesion != null) {
                Toast.makeText(this, "Entrenamiento realizado: $fechaSeleccionada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Sin entrenamiento: $fechaSeleccionada", Toast.LENGTH_SHORT).show()
            }
        }

        //Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener{ item ->
            when(item.itemId) {
                R.id.nav_home -> {
                    var intent : Intent = Intent(this, MenuActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_calendar -> {
                    //Ya estamos en calendario, no hace falta volver a él
                    true
                }
                R.id.nav_about -> {
                    var intent : Intent = Intent(this, AcercaDeActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_results -> {
                    val intent = Intent(this, ResultsActivity::class.java)
                    intent.putExtra("MOSTRAR_PESOS", true)
                    intent.putExtra("MOSTRAR_ENTRENAMIENTOS", true)
                    val bundle = Bundle()
                    bundle.putInt("FILTRO_TIPO", 0)
                    intent.putExtras(bundle)
                    startActivity(intent)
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

    /**
     * Carga las sesiones completadas desde la base de datos
     */
    private fun cargarSesionesCompletadas(sesiones: List<SesionEntrenamiento>) {
        sesionesPorFecha.clear()
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        // Filtrar solo sesiones completadas
        val sesionesCompletadas = sesiones.filter { it.completada }

        for (sesion in sesionesCompletadas) {
            val fecha = dateFormat.format(Date(sesion.fecha))
            sesionesPorFecha[fecha] = sesion
        }

        // Mostrar las fechas en el TextView
        if (sesionesPorFecha.isNotEmpty()) {
            val listaFechas = sesionesPorFecha.keys.sorted().joinToString("\n") { "● $it" }
            binding.tvTrainingDates.text = listaFechas
        } else {
            binding.tvTrainingDates.text = getString(R.string.sinEntrenamientos)
        }
    }
}