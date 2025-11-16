package com.example.appentrenamiento.modelo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa la tabla de ejercicios de la base de datos
 */
@Entity(tableName = "ejercicios")
data class Ejercicios(
    @PrimaryKey @ColumnInfo(name = "id_ejercicio") var idEjercicio: Int,
    @ColumnInfo(name = "nombre") var nombre: String,
    @ColumnInfo(name = "musculo") var musculo: String,
    @ColumnInfo(name = "ejecucion") var ejecucion: String
) : java.io.Serializable
