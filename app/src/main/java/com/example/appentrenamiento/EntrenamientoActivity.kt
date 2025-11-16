package com.example.appentrenamiento

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appentrenamiento.adapter.EntrenamientoAdapter
import com.example.appentrenamiento.conexion.provider.RutinaProvider
import com.example.appentrenamiento.databinding.ActivityEntrenamientoBinding
import com.example.appentrenamiento.modelo.Ejercicios
import com.example.appentrenamiento.modelo.EntrenamientoRealizado
import com.example.appentrenamiento.modelo.SesionEntrenamiento
import com.example.appentrenamiento.viewmodel.EjerciciosViewModel
import com.example.appentrenamiento.viewmodel.EntrenamientoRealizadoViewModel
import com.example.appentrenamiento.viewmodel.SesionEntrenamientoViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.*

class EntrenamientoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEntrenamientoBinding
    private val entrenamientoRealizadoViewModel: EntrenamientoRealizadoViewModel by viewModels()
    private val ejerciciosViewModel: EjerciciosViewModel by viewModels()
    private val sesionViewModel: SesionEntrenamientoViewModel by viewModels()

    private val ejerciciosDeLaSesion = mutableListOf<Ejercicios>()
    private lateinit var adapter: EntrenamientoAdapter
    private var todosLosEjercicios: List<Ejercicios> = emptyList()
    private var sesionActualId: Int = 0
    private var fechaInicioSesion: Long = 0
    private var rutinaYaCargada = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEntrenamientoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = EntrenamientoAdapter()
        val recyclerView = binding.recyclerviewWorkout
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Crear una nueva sesión al iniciar el entrenamiento
        fechaInicioSesion = System.currentTimeMillis()
        crearNuevaSesion()

        // Observar ejercicios y cargar rutina automáticamente
        ejerciciosViewModel.data.observe(this) { listaCompleta ->
            todosLosEjercicios = listaCompleta

            // Cargar rutina automáticamente solo una vez
            if (!rutinaYaCargada && listaCompleta.isNotEmpty()) {
                cargarRutinaAutomatica()
                rutinaYaCargada = true
            }
        }


        binding.btnFinishWorkout.setOnClickListener {
            finalizarEntrenamiento()
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * Carga automáticamente una rutina de 7 ejercicios desde el RutinaProvider
     */
    private fun cargarRutinaAutomatica() {
        if (todosLosEjercicios.isEmpty()) {
            Toast.makeText(this, "No hay ejercicios disponibles en la base de datos", Toast.LENGTH_SHORT).show()
            return
        }

        // Obtener rutina según el día de la semana (o puedes usar otra estrategia)
        val rutinaSeleccionada = RutinaProvider.obtenerRutinaPorDia(todosLosEjercicios)

        // Limpiar ejercicios actuales y añadir la rutina
        ejerciciosDeLaSesion.clear()
        ejerciciosDeLaSesion.addAll(rutinaSeleccionada)
        adapter.setData(ejerciciosDeLaSesion)

        // Mostrar mensaje con el tipo de rutina
        val nombreRutina = obtenerNombreRutinaPorDia()
        Toast.makeText(this, "Rutina cargada: $nombreRutina (${ejerciciosDeLaSesion.size} ejercicios)", Toast.LENGTH_LONG).show()
    }

    /**
     * Obtiene el nombre de la rutina según el día
     */
    private fun obtenerNombreRutinaPorDia(): String {
        val diaSemana = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK)
        return when (diaSemana) {
            java.util.Calendar.MONDAY -> "Pecho y Tríceps"
            java.util.Calendar.TUESDAY -> "Espalda y Bíceps"
            java.util.Calendar.WEDNESDAY -> "Piernas"
            java.util.Calendar.THURSDAY -> "Hombros y Abdominales"
            java.util.Calendar.FRIDAY -> "Full Body"
            else -> "Rutina Variada"
        }
    }

    private fun crearNuevaSesion() {
        val nuevaSesion = SesionEntrenamiento(
            fecha = fechaInicioSesion,
            nombre = "Entrenamiento",
            completada = false
        )
        sesionViewModel.insert(nuevaSesion) { sesionId ->
            sesionActualId = sesionId.toInt()
        }
    }

    private fun finalizarEntrenamiento() {
        if (sesionActualId == 0) {
            Toast.makeText(this, "Error: no se ha creado una sesión", Toast.LENGTH_SHORT).show()
            return
        }

        val entrenamientosRealizados = mutableListOf<EntrenamientoRealizado>()
        val recyclerView = binding.recyclerviewWorkout

        for (i in 0 until adapter.itemCount) {
            val viewHolder = recyclerView.findViewHolderForAdapterPosition(i) as? EntrenamientoAdapter.EntrenamientoViewHolder
            viewHolder?.let {
                val seriesStr = it.seriesEditText.text.toString()
                val repsStr = it.repsEditText.text.toString()
                val pesoStr = it.pesoEditText.text.toString()

                if (seriesStr.isNotBlank() || repsStr.isNotBlank() || pesoStr.isNotBlank()) {
                    try {
                        val ejercicioInfo = adapter.getEjercicioAt(i)
                        val entrenamiento = EntrenamientoRealizado(
                            sesionId = sesionActualId,
                            ejercicioId = ejercicioInfo.idEjercicio,
                            series = seriesStr.toIntOrNull() ?: 0,
                            repeticiones = repsStr.toIntOrNull() ?: 0,
                            peso = pesoStr.toDoubleOrNull() ?: 0.0,
                            fecha = System.currentTimeMillis()
                        )
                        entrenamientosRealizados.add(entrenamiento)
                    } catch (e: Exception) {
                        // Manejar posible error
                    }
                }
            }
        }

        // Guardar todos los entrenamientos de la sesión
        if (entrenamientosRealizados.isNotEmpty()) {
            entrenamientoRealizadoViewModel.insertAll(entrenamientosRealizados)

            // Actualizar la sesión como completada
            val duracionMinutos = ((System.currentTimeMillis() - fechaInicioSesion) / 1000 / 60).toInt()
            sesionViewModel.getSesionById(sesionActualId).observe(this) { sesion ->
                sesion?.let {
                    val sesionActualizada = it.copy(
                        completada = true,
                        duracionMinutos = duracionMinutos
                    )
                    sesionViewModel.update(sesionActualizada)
                }
            }

            // Guardar la fecha del entrenamiento para marcarla en el calendario
            saveTrainingDate()

            Toast.makeText(this, "Entrenamiento guardado con éxito", Toast.LENGTH_LONG).show()
            finish()
        } else {
            Toast.makeText(this, "No hay ejercicios completados para guardar", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Guarda la fecha actual del entrenamiento en SharedPreferences
     * para mostrarla marcada en el calendario
     */
    private fun saveTrainingDate() {
        val sharedPref = getSharedPreferences("training_data", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()

        // Obtener fecha actual en formato yyyy-MM-dd
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val currentDate = dateFormat.format(Date())

        // Obtener entrenamientos existentes
        val trainingsJson = sharedPref.getString("training_dates", "[]")
        val gson = Gson()
        val type = object : TypeToken<MutableSet<String>>() {}.type
        val trainingDates: MutableSet<String> = gson.fromJson(trainingsJson, type) ?: mutableSetOf()

        // Añadir fecha actual
        trainingDates.add(currentDate)

        // Guardar
        editor.putString("training_dates", gson.toJson(trainingDates))
        editor.apply()
    }
}
