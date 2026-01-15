package com.example.appentrenamiento

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appentrenamiento.databinding.ActivityAcercaDeBinding

class AcercaDeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAcercaDeBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        binding = ActivityAcercaDeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Resaltar el ítem correcto en el menú
        binding.bottomNavigation.selectedItemId = R.id.nav_about

        //Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener{ item ->
            when(item.itemId) {
                R.id.nav_home -> {
                    var intent : Intent = Intent(this, MenuActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_calendar -> {
                    var intent : Intent = Intent(this, CalendarActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_about -> {
                    // Ya estamos en Acerca de, no hace falta volver a él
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
}