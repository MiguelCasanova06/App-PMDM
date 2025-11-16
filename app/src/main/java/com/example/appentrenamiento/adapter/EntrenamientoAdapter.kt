package com.example.appentrenamiento.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appentrenamiento.R
import com.example.appentrenamiento.modelo.Ejercicios

class EntrenamientoAdapter : RecyclerView.Adapter<EntrenamientoAdapter.EntrenamientoViewHolder>() {

    private var listaEjercicios = emptyList<Ejercicios>()

    inner class EntrenamientoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombreEjercicio: TextView = itemView.findViewById(R.id.text_exercise_name)
        val seriesEditText: EditText = itemView.findViewById(R.id.edit_text_sets)
        val repsEditText: EditText = itemView.findViewById(R.id.edit_text_reps)
        val pesoEditText: EditText = itemView.findViewById(R.id.edit_text_weight)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntrenamientoViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_entrenamiento_ejercicio, parent, false)
        return EntrenamientoViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: EntrenamientoViewHolder, position: Int) {
        val ejercicioActual = listaEjercicios[position]
        holder.nombreEjercicio.text = ejercicioActual.nombre
        // Los EditText se dejan vacíos para que el usuario los rellene
        holder.seriesEditText.text.clear()
        holder.repsEditText.text.clear()
        holder.pesoEditText.text.clear()
    }

    override fun getItemCount() = listaEjercicios.size

    fun setData(ejercicios: List<Ejercicios>) {
        this.listaEjercicios = ejercicios
        notifyDataSetChanged()
    }

    // Función auxiliar para obtener el ejercicio en una posición específica.
    fun getEjercicioAt(position: Int): Ejercicios {
        return listaEjercicios[position]
    }
}