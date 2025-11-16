package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.appentrenamiento.modelo.SesionEntrenamiento
import com.example.appentrenamiento.modelo.SesionConEntrenamientos

@Dao
interface SesionEntrenamientoDAO {

    @Insert
    suspend fun insert(sesion: SesionEntrenamiento): Long // Retorna el ID de la sesión creada

    @Update
    suspend fun update(sesion: SesionEntrenamiento)

    @Delete
    suspend fun delete(sesion: SesionEntrenamiento)

    @Query("SELECT * FROM SesionEntrenamiento ORDER BY fecha DESC")
    fun getAllSesiones(): LiveData<List<SesionEntrenamiento>>

    @Query("SELECT * FROM SesionEntrenamiento WHERE id = :sesionId")
    fun getSesionById(sesionId: Int): LiveData<SesionEntrenamiento>

    @Transaction
    @Query("SELECT * FROM SesionEntrenamiento ORDER BY fecha DESC")
    fun getAllSesionesConEntrenamientos(): LiveData<List<SesionConEntrenamientos>>

    @Transaction
    @Query("SELECT * FROM SesionEntrenamiento WHERE id = :sesionId")
    fun getSesionConEntrenamientos(sesionId: Int): LiveData<SesionConEntrenamientos>

    @Query("SELECT * FROM SesionEntrenamiento WHERE completada = 0 ORDER BY fecha DESC LIMIT 1")
    fun getSesionActiva(): LiveData<SesionEntrenamiento?>

    @Query("SELECT COUNT(*) FROM SesionEntrenamiento")
    suspend fun getCount(): Int

    @Query("DELETE FROM SesionEntrenamiento")
    suspend fun deleteAll()

    // Consulta para filtrado por fecha específica
    @Transaction
    @Query("SELECT * FROM SesionEntrenamiento WHERE fecha >= :fechaInicio AND fecha < :fechaFin ORDER BY fecha DESC")
    fun getSesionesPorFecha(fechaInicio: Long, fechaFin: Long): LiveData<List<SesionConEntrenamientos>>
}

