package com.example.appentrenamiento.modelo

import androidx.room.Embedded
import androidx.room.Relation

/**
 * Clase para obtener una sesión con todos sus entrenamientos realizados
 */
data class SesionConEntrenamientos(
    @Embedded val sesion: SesionEntrenamiento,
    @Relation(
        parentColumn = "id",
        entityColumn = "sesion_id"
    )
    val entrenamientos: List<EntrenamientoRealizado>
)

