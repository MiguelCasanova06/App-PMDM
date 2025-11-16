package com.example.appentrenamiento.modelo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa la tabla de una sesion de entrenamiento de ejercicios de la base de datos
 * Agrupa varios ejercicios realizados en una misma sesión
 */
@Entity(tableName = "SesionEntrenamiento")
data class SesionEntrenamiento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "fecha") val fecha: Long, // Timestamp de cuando se inició la sesión
    @ColumnInfo(name = "nombre") val nombre: String = "Entrenamiento",
    @ColumnInfo(name = "duracion_minutos") val duracionMinutos: Int? = null, // Duración total de la sesión
    @ColumnInfo(name = "completada") val completada: Boolean = false, // Si la sesión fue finalizada o quedó pendiente
    @ColumnInfo(name = "notas") val notas: String? = null
) : java.io.Serializable

