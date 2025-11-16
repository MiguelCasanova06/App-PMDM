package com.example.appentrenamiento.modelo

import androidx.room.Embedded
import androidx.room.Relation

/**
 * Clase para obtener un entrenamiento realizado con el ejercicio completo
 */
data class EntrenamientoConEjercicio(
    @Embedded val entrenamiento: EntrenamientoRealizado,
    @Relation(
        parentColumn = "ejercicio_id",
        entityColumn = "id_ejercicio"
    )
    val ejercicio: Ejercicios
)

