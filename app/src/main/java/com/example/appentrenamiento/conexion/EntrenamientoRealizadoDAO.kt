package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.appentrenamiento.modelo.EntrenamientoRealizado
import com.example.appentrenamiento.modelo.EntrenamientoConEjercicio

@Dao
interface EntrenamientoRealizadoDAO {

    @Insert
    suspend fun insert(entrenamiento: EntrenamientoRealizado)

    @Insert
    suspend fun insertAll(entrenamientos: List<EntrenamientoRealizado>)

    @Update
    suspend fun update(entrenamiento: EntrenamientoRealizado)

    @Delete
    suspend fun delete(entrenamiento: EntrenamientoRealizado)

    @Query("SELECT * FROM EntrenamientoRealizado ORDER BY fecha DESC")
    fun getAllEntrenamientos(): LiveData<List<EntrenamientoRealizado>>

    @Query("SELECT * FROM EntrenamientoRealizado WHERE sesion_id = :sesionId ORDER BY id ASC")
    fun getEntrenamientosPorSesion(sesionId: Int): LiveData<List<EntrenamientoRealizado>>

    @Query("SELECT * FROM EntrenamientoRealizado WHERE ejercicio_id = :ejercicioId ORDER BY fecha DESC")
    fun getEntrenamientosPorEjercicio(ejercicioId: Int): LiveData<List<EntrenamientoRealizado>>

    @Transaction
    @Query("SELECT * FROM EntrenamientoRealizado ORDER BY fecha DESC")
    fun getAllEntrenamientosConEjercicio(): LiveData<List<EntrenamientoConEjercicio>>

    @Transaction
    @Query("SELECT * FROM EntrenamientoRealizado WHERE sesion_id = :sesionId ORDER BY id ASC")
    fun getEntrenamientosConEjercicioPorSesion(sesionId: Int): LiveData<List<EntrenamientoConEjercicio>>

    @Query("SELECT * FROM EntrenamientoRealizado WHERE id = :id")
    fun getEntrenamientoById(id: Int): LiveData<EntrenamientoRealizado>

    @Query("DELETE FROM EntrenamientoRealizado WHERE sesion_id = :sesionId")
    suspend fun deleteEntrenamientosDeSesion(sesionId: Int)

    @Query("DELETE FROM EntrenamientoRealizado")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM EntrenamientoRealizado")
    suspend fun getCount(): Int
}
