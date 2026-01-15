package com.example.appentrenamiento.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appentrenamiento.databinding.ItemEntrenamientoEjercicioBinding
import com.example.appentrenamiento.modelo.Ejercicios

class EntrenamientoAdapter : RecyclerView.Adapter<EntrenamientoAdapter.EntrenamientoViewHolder>() {

    private var listaEjercicios = emptyList<Ejercicios>()

    inner class EntrenamientoViewHolder(private val binding: ItemEntrenamientoEjercicioBinding) : RecyclerView.ViewHolder(binding.root) {
        val nombreEjercicio = binding.textExerciseName
        val seriesEditText = binding.editTextSets
        val repsEditText = binding.editTextReps
        val pesoEditText = binding.editTextWeight
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntrenamientoViewHolder {
        val binding = ItemEntrenamientoEjercicioBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EntrenamientoViewHolder(binding)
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