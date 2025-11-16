package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.appentrenamiento.modelo.Ejercicios

/**
 * Define las operaciones de base de datos para los ejercicios
 */
@Dao
interface EjerciciosDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(ejercicios: Ejercicios)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(ejercicios: List<Ejercicios>)

    @Update
    suspend fun update(ejercicios: Ejercicios)

    @Delete
    suspend fun delete(ejercicios: Ejercicios)

    @Query("SELECT * FROM ejercicios ORDER BY nombre ASC")
    fun getAllEjercicios(): LiveData<List<Ejercicios>>

    @Query("SELECT * FROM ejercicios WHERE id_ejercicio = :id")
    fun getEjercicioById(id: Int): LiveData<Ejercicios>

    @Query("SELECT * FROM ejercicios WHERE musculo = :musculo ORDER BY nombre ASC")
    fun getEjerciciosPorMusculo(musculo: String): LiveData<List<Ejercicios>>

    @Query("SELECT DISTINCT musculo FROM ejercicios ORDER BY musculo ASC")
    fun getTodosLosGruposMusculares(): LiveData<List<String>>

    @Query("SELECT * FROM ejercicios WHERE nombre LIKE '%' || :busqueda || '%' ORDER BY nombre ASC")
    fun buscarEjerciciosPorNombre(busqueda: String): LiveData<List<Ejercicios>>

    @Query("SELECT COUNT(*) FROM ejercicios")
    suspend fun getCount(): Int

    @Query("DELETE FROM ejercicios")
    suspend fun deleteAll()
}