package com.example.appentrenamiento.conexion.provider

import com.example.appentrenamiento.modelo.Ejercicios

object RutinaProvider {

    fun obtenerRutinaAleatoria(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        if (todosLosEjercicios.size <= 7) {
            return todosLosEjercicios
        }
        return todosLosEjercicios.shuffled().take(7)
    }

    fun obtenerRutinaFullBody(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        val ejerciciosSeleccionados = mutableListOf<Ejercicios>()
        val gruposMusculares = listOf("Pecho", "Espalda", "Piernas", "Hombros", "Bíceps", "Tríceps", "Abdominales")

        gruposMusculares.forEach { grupo ->
            val ejercicio = todosLosEjercicios.firstOrNull { it.musculo == grupo }
            if (ejercicio != null && ejerciciosSeleccionados.size < 7) {
                ejerciciosSeleccionados.add(ejercicio)
            }
        }

        return ejerciciosSeleccionados
    }

    fun obtenerRutinaPechoTriceps(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        val ejerciciosPecho = todosLosEjercicios.filter { it.musculo == "Pecho" }.take(4)
        val ejerciciosTriceps = todosLosEjercicios.filter { it.musculo == "Tríceps" }.take(3)

        return (ejerciciosPecho + ejerciciosTriceps).take(7)
    }

    fun obtenerRutinaEspaldaBiceps(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        val ejerciciosEspalda = todosLosEjercicios.filter { it.musculo == "Espalda" }.take(4)
        val ejerciciosBiceps = todosLosEjercicios.filter { it.musculo == "Bíceps" }.take(3)

        return (ejerciciosEspalda + ejerciciosBiceps).take(7)
    }

    fun obtenerRutinaPiernas(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        return todosLosEjercicios.filter { it.musculo == "Piernas" }.take(7)
    }

    fun obtenerRutinaHombrosAbdominales(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        val ejerciciosHombros = todosLosEjercicios.filter { it.musculo == "Hombros" }.take(4)
        val ejerciciosAbdominales = todosLosEjercicios.filter { it.musculo == "Abdominales" }.take(3)

        return (ejerciciosHombros + ejerciciosAbdominales).take(7)
    }

    fun obtenerRutinaPorDia(todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        val diaSemana = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK)

        return when (diaSemana) {
            java.util.Calendar.MONDAY -> obtenerRutinaPechoTriceps(todosLosEjercicios)
            java.util.Calendar.TUESDAY -> obtenerRutinaEspaldaBiceps(todosLosEjercicios)
            java.util.Calendar.WEDNESDAY -> obtenerRutinaPiernas(todosLosEjercicios)
            java.util.Calendar.THURSDAY -> obtenerRutinaHombrosAbdominales(todosLosEjercicios)
            java.util.Calendar.FRIDAY -> obtenerRutinaFullBody(todosLosEjercicios)
            else -> obtenerRutinaAleatoria(todosLosEjercicios)
        }
    }

    fun obtenerNombresRutinas(): List<String> {
        return listOf(
            "Full Body",
            "Pecho y Tríceps",
            "Espalda y Bíceps",
            "Piernas",
            "Hombros y Abdominales",
            "Rutina del Día",
            "Aleatoria"
        )
    }

    fun obtenerRutinaPorNombre(nombre: String, todosLosEjercicios: List<Ejercicios>): List<Ejercicios> {
        return when (nombre) {
            "Full Body" -> obtenerRutinaFullBody(todosLosEjercicios)
            "Pecho y Tríceps" -> obtenerRutinaPechoTriceps(todosLosEjercicios)
            "Espalda y Bíceps" -> obtenerRutinaEspaldaBiceps(todosLosEjercicios)
            "Piernas" -> obtenerRutinaPiernas(todosLosEjercicios)
            "Hombros y Abdominales" -> obtenerRutinaHombrosAbdominales(todosLosEjercicios)
            "Rutina del Día" -> obtenerRutinaPorDia(todosLosEjercicios)
            else -> obtenerRutinaAleatoria(todosLosEjercicios)
        }
    }
}

