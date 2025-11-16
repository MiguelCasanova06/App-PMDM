package com.example.appentrenamiento

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appentrenamiento.conexion.provider.DatabaseProvider
import com.example.appentrenamiento.databinding.ActivityMenuBinding
import com.example.appentrenamiento.modelo.PesoCorporal
import com.example.appentrenamiento.viewmodel.PesoCorporalViewModel

class MenuActivity : AppCompatActivity() {

    // ViewModels para acceder a la base de datos
    private val pesoViewModel: PesoCorporalViewModel by viewModels()
    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar la base de datos con el DatabaseProvider (50 ejercicios)
        DatabaseProvider.initializeDatabaseIfNeeded(this)

        // Botón para guardar el peso
        binding.btnGuardarPeso.setOnClickListener {
            val pesoStr = binding.editTextWeight.text.toString()
            if (pesoStr.isNotBlank()) {
                try {
                    val pesoKg = pesoStr.toDouble()
                    val nuevoPeso = PesoCorporal(
                        valor = pesoKg,
                        fecha = System.currentTimeMillis()
                    )
                    pesoViewModel.insert(nuevoPeso)
                    Toast.makeText(this, getString(R.string.PesoRegistrado, pesoKg.toString()), Toast.LENGTH_SHORT).show()
                    binding.editTextWeight.text?.clear()
                } catch (_: NumberFormatException) {
                    Toast.makeText(this, getString(R.string.ErrorNumeroInvalido), Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, getString(R.string.ErrorPesoVacio), Toast.LENGTH_SHORT).show()
            }
        }

        // Botón para iniciar entrenamiento
        binding.btnEmpezarEntrenamiento.setOnClickListener {
            val intent = Intent(this, EntrenamientoActivity::class.java)
            startActivity(intent)
        }

        // Barra de Navegación
        binding.bottomNavigation.setOnItemSelectedListener{ item ->
            when(item.itemId) {
                R.id.nav_home -> {
                    true
                }
                R.id.nav_calendar -> {
                    val intent = Intent(this, CalendarActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_about -> {
                    val intent = Intent(this, AcercaDeActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_results -> {
                    val intent = Intent(this, ResultsActivity::class.java)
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
}