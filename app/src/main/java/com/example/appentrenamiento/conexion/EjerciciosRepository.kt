package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import com.example.appentrenamiento.modelo.Ejercicios

/**
 * Repositorio que actúa como intermediario entre ViewModel y la fuente de datos
 * Abstrae el acceso a los datos de ejercicios y encapsula la lógica de operaciones
 */
class EjerciciosRepository(private val ejerciciosDao: EjerciciosDAO) {

    fun getAllEjercicios(): LiveData<List<Ejercicios>> {
        return ejerciciosDao.getAllEjercicios()
    }

    fun getEjercicioById(id: Int): LiveData<Ejercicios> {
        return ejerciciosDao.getEjercicioById(id)
    }

    fun getEjerciciosPorMusculo(musculo: String): LiveData<List<Ejercicios>> {
        return ejerciciosDao.getEjerciciosPorMusculo(musculo)
    }

    fun getTodosLosGruposMusculares(): LiveData<List<String>> {
        return ejerciciosDao.getTodosLosGruposMusculares()
    }

    fun buscarEjerciciosPorNombre(busqueda: String): LiveData<List<Ejercicios>> {
        return ejerciciosDao.buscarEjerciciosPorNombre(busqueda)
    }

    suspend fun insert(ejercicios: Ejercicios) {
        ejerciciosDao.insert(ejercicios)
    }

    suspend fun insertAll(ejercicios: List<Ejercicios>) {
        ejerciciosDao.insertAll(ejercicios)
    }

    suspend fun update(ejercicios: Ejercicios) {
        ejerciciosDao.update(ejercicios)
    }

    suspend fun delete(ejercicios: Ejercicios) {
        ejerciciosDao.delete(ejercicios)
    }

    suspend fun getCount(): Int {
        return ejerciciosDao.getCount()
    }
}