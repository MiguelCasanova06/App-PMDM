package com.example.appentrenamiento.modelo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.sql.Date

/**
 * Representa la tabla de peso corporal de la base de datos
 */
@Entity(tableName = "pesoCorporal")
data class PesoCorporal(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id") var id: Int = 0,
    @ColumnInfo(name = "valor_kg") var valor: Double,
    @ColumnInfo(name = "fecha") var fecha: Date
) : java.io.Serializable

