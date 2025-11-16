package com.example.appentrenamiento.modelo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index

/**
 * Representa un ejercicio realizado en una sesión de entrenamiento de la base de datos
 * Incluye relaciones con Ejercicios y SesionEntrenamiento mediante claves foráneas
 */
@Entity(
    tableName = "EntrenamientoRealizado",
    foreignKeys = [
        ForeignKey(
            entity = Ejercicios::class,
            parentColumns = ["id_ejercicio"],
            childColumns = ["ejercicio_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = SesionEntrenamiento::class,
            parentColumns = ["id"],
            childColumns = ["sesion_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["ejercicio_id"]), Index(value = ["sesion_id"])]
)
data class EntrenamientoRealizado(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "sesion_id")
    val sesionId: Int,

    @ColumnInfo(name = "ejercicio_id")
    val ejercicioId: Int,

    @ColumnInfo(name = "series")
    val series: Int,

    @ColumnInfo(name = "repeticiones")
    val repeticiones: Int,

    @ColumnInfo(name = "peso_kg")
    val peso: Double,

    @ColumnInfo(name = "fecha")
    val fecha: Long, // Timestamp

    @ColumnInfo(name = "notas")
    val notas: String? = null
) : java.io.Serializable
