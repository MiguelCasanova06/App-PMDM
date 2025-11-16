package com.example.appentrenamiento.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appentrenamiento.R
import com.example.appentrenamiento.modelo.Ejercicios
import com.example.appentrenamiento.modelo.EntrenamientoRealizado
import com.example.appentrenamiento.modelo.EntrenamientoConEjercicio
import com.example.appentrenamiento.modelo.ItemResultado
import java.text.SimpleDateFormat
import java.util.Locale

class ResultadosAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_ENTRENAMIENTO = 1
        private const val VIEW_TYPE_PESO = 2
    }

    private var listaResultados = emptyList<EntrenamientoRealizado>()
    private var mapaEjercicios = mapOf<Int, String>()
    private var listaEntrenamientosConEjercicio = emptyList<EntrenamientoConEjercicio>()
    private var listaItems = emptyList<ItemResultado>()
    private var usarRelacion = false
    private var usarItemsMultiples = false

    inner class EntrenamientoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombreEjercicio: TextView = itemView.findViewById(R.id.text_exercise_name)
        val detallesEntrenamiento: TextView = itemView.findViewById(R.id.text_workout_details)
        val fechaEntrenamiento: TextView = itemView.findViewById(R.id.text_workout_date)
    }

    inner class PesoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val pesoValor: TextView = itemView.findViewById(R.id.text_peso_valor)
        val pesoFecha: TextView = itemView.findViewById(R.id.text_peso_fecha)
    }

    override fun getItemViewType(position: Int): Int {
        return if (usarItemsMultiples) {
            when (listaItems[position]) {
                is ItemResultado.ItemEntrenamiento -> VIEW_TYPE_ENTRENAMIENTO
                is ItemResultado.ItemPeso -> VIEW_TYPE_PESO
            }
        } else {
            VIEW_TYPE_ENTRENAMIENTO
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_PESO -> {
                val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_peso_corporal, parent, false)
                PesoViewHolder(itemView)
            }
            else -> {
                val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_resultado_entrenamiento, parent, false)
                EntrenamientoViewHolder(itemView)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (usarItemsMultiples) {
            when (val item = listaItems[position]) {
                is ItemResultado.ItemEntrenamiento -> {
                    val entrenamientoHolder = holder as EntrenamientoViewHolder
                    val entrenamientoConEjercicio = item.entrenamientoConEjercicio
                    val entrenamiento = entrenamientoConEjercicio.entrenamiento
                    val ejercicio = entrenamientoConEjercicio.ejercicio

                    entrenamientoHolder.nombreEjercicio.text = ejercicio.nombre
                    entrenamientoHolder.detallesEntrenamiento.text = "${entrenamiento.series} series x ${entrenamiento.repeticiones} reps con ${entrenamiento.peso}kg"
                    entrenamientoHolder.fechaEntrenamiento.text = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale.getDefault()).format(entrenamiento.fecha)
                }
                is ItemResultado.ItemPeso -> {
                    val pesoHolder = holder as PesoViewHolder
                    val peso = item.pesoCorporal

                    pesoHolder.pesoValor.text = "${peso.valor} kg"
                    pesoHolder.pesoFecha.text = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale.getDefault()).format(peso.fecha)
                }
            }
        } else if (usarRelacion) {
            val entrenamientoHolder = holder as EntrenamientoViewHolder
            // Usamos la relación EntrenamientoConEjercicio
            val entrenamientoConEjercicio = listaEntrenamientosConEjercicio[position]
            val entrenamiento = entrenamientoConEjercicio.entrenamiento
            val ejercicio = entrenamientoConEjercicio.ejercicio

            entrenamientoHolder.nombreEjercicio.text = ejercicio.nombre
            entrenamientoHolder.detallesEntrenamiento.text = "${entrenamiento.series} series x ${entrenamiento.repeticiones} reps con ${entrenamiento.peso}kg"
            entrenamientoHolder.fechaEntrenamiento.text = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale.getDefault()).format(entrenamiento.fecha)
        } else {
            val entrenamientoHolder = holder as EntrenamientoViewHolder
            // Método antiguo usando el mapa
            val resultadoActual = listaResultados[position]
            entrenamientoHolder.nombreEjercicio.text = mapaEjercicios[resultadoActual.ejercicioId] ?: "Ejercicio Desconocido"
            entrenamientoHolder.detallesEntrenamiento.text = "${resultadoActual.series} series x ${resultadoActual.repeticiones} reps con ${resultadoActual.peso}kg"
            entrenamientoHolder.fechaEntrenamiento.text = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale.getDefault()).format(resultadoActual.fecha)
        }
    }

    override fun getItemCount() = when {
        usarItemsMultiples -> listaItems.size
        usarRelacion -> listaEntrenamientosConEjercicio.size
        else -> listaResultados.size
    }

    // Método antiguo - mantiene compatibilidad
    fun setData(resultados: List<EntrenamientoRealizado>, todosLosEjercicios: List<Ejercicios>) {
        this.listaResultados = resultados
        this.mapaEjercicios = todosLosEjercicios.associate { it.idEjercicio to it.nombre }
        this.usarRelacion = false
        this.usarItemsMultiples = false
        notifyDataSetChanged()
    }

    // Nuevo método usando la relación EntrenamientoConEjercicio
    fun setDataConEjercicio(entrenamientosConEjercicio: List<EntrenamientoConEjercicio>) {
        this.listaEntrenamientosConEjercicio = entrenamientosConEjercicio
        this.usarRelacion = true
        this.usarItemsMultiples = false
        notifyDataSetChanged()
    }

    // Nuevo método para mostrar entrenamientos y pesos mezclados
    fun setDataMixta(items: List<ItemResultado>) {
        this.listaItems = items.sortedByDescending { it.fecha }
        this.usarItemsMultiples = true
        this.usarRelacion = false
        notifyDataSetChanged()
    }
}