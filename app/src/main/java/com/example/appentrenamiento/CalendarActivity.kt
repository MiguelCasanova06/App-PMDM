package com.example.appentrenamiento

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.CalendarView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appentrenamiento.databinding.ActivityCalendarBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.*

class CalendarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalendarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Resaltar el ítem correcto en el menú
        binding.bottomNavigation.selectedItemId = R.id.nav_calendar

        // Cargar las fechas de entrenamiento
        loadTrainingDates()

        // --- Lógica del Calendario ---
        binding.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
            // El mes se devuelve de 0 a 11, por lo que sumamos 1 para mostrarlo correctamente.
            val selectedDate = "$dayOfMonth/${month + 1}/$year"

            // Verificar si esa fecha tiene entrenamiento
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            val formattedDate = dateFormat.format(calendar.time)

            val sharedPref = getSharedPreferences("training_data", Context.MODE_PRIVATE)
            val trainingsJson = sharedPref.getString("training_dates", "[]")
            val gson = Gson()
            val type = object : TypeToken<Set<String>>() {}.type
            val trainingDates: Set<String> = gson.fromJson(trainingsJson, type) ?: emptySet()

            if (trainingDates.contains(formattedDate)) {
                Toast.makeText(this, "Fecha seleccionada: $selectedDate ✓ Entrenamiento realizado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Fecha seleccionada: $selectedDate", Toast.LENGTH_SHORT).show()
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
                    var intent : Intent = Intent(this, ResultsActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * Carga las fechas de entrenamiento guardadas y las muestra en el calendario
     */
    private fun loadTrainingDates() {
        val sharedPref = getSharedPreferences("training_data", Context.MODE_PRIVATE)
        val trainingsJson = sharedPref.getString("training_dates", "[]")
        val gson = Gson()
        val type = object : TypeToken<Set<String>>() {}.type
        val trainingDates: Set<String> = gson.fromJson(trainingsJson, type) ?: emptySet()

        // Mostrar las fechas en el TextView
        if (trainingDates.isNotEmpty()) {
            // Ordenar las fechas
            val sortedDates = trainingDates.sorted()

            // Formatear las fechas para mostrarlas de forma amigable
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val displayFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

            val displayDates = sortedDates.mapNotNull { dateString ->
                try {
                    val date = dateFormat.parse(dateString)
                    date?.let { "🔵 " + displayFormat.format(it) }
                } catch (e: Exception) {
                    null
                }
            }

            binding.tvTrainingDates.text = displayDates.joinToString("\n")

            Toast.makeText(
                this,
                "Tienes ${trainingDates.size} día(s) de entrenamiento registrado(s)",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            binding.tvTrainingDates.text = "No hay entrenamientos registrados"
        }
    }

    override fun onResume() {
        super.onResume()
        // Recargar las fechas cuando volvemos a esta actividad
        loadTrainingDates()
    }
}