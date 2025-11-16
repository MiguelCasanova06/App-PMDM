package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.appentrenamiento.modelo.PesoCorporal

@Dao
interface PesoCorporalDAO {

    @Insert
    suspend fun insert(peso: PesoCorporal)

    @Update
    suspend fun update(peso: PesoCorporal)

    @Delete
    suspend fun delete(peso: PesoCorporal)

    @Query("SELECT * FROM pesoCorporal ORDER BY fecha DESC")
    fun getAllPesos(): LiveData<List<PesoCorporal>>

    @Query("SELECT * FROM pesoCorporal ORDER BY fecha ASC")
    fun getAllPesosAscendente(): LiveData<List<PesoCorporal>>

    @Query("SELECT * FROM pesoCorporal WHERE id = :id")
    fun getPesoById(id: Int): LiveData<PesoCorporal>

    @Query("SELECT * FROM pesoCorporal ORDER BY fecha DESC LIMIT 1")
    fun getUltimoPeso(): LiveData<PesoCorporal?>

    @Query("SELECT * FROM pesoCorporal WHERE fecha BETWEEN :fechaInicio AND :fechaFin ORDER BY fecha ASC")
    fun getPesosPorRangoFechas(fechaInicio: Long, fechaFin: Long): LiveData<List<PesoCorporal>>

    @Query("SELECT COUNT(*) FROM pesoCorporal")
    suspend fun getCount(): Int

    @Query("DELETE FROM pesoCorporal")
    suspend fun deleteAll()

    // Consulta para obtener el progreso (diferencia entre primer y último peso)
    @Query("SELECT (SELECT valor_kg FROM pesoCorporal ORDER BY fecha DESC LIMIT 1) - (SELECT valor_kg FROM pesoCorporal ORDER BY fecha ASC LIMIT 1) as progreso")
    fun getProgresoPeso(): LiveData<Double?>
}
