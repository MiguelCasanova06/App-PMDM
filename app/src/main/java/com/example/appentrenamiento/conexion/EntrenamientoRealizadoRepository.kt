package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import com.example.appentrenamiento.modelo.EntrenamientoRealizado
import com.example.appentrenamiento.modelo.EntrenamientoConEjercicio

class EntrenamientoRealizadoRepository(private val entrenamientoRealizadoDAO: EntrenamientoRealizadoDAO) {

    fun getAllEntrenamientos(): LiveData<List<EntrenamientoRealizado>> {
        return entrenamientoRealizadoDAO.getAllEntrenamientos()
    }

    fun getEntrenamientosPorSesion(sesionId: Int): LiveData<List<EntrenamientoRealizado>> {
        return entrenamientoRealizadoDAO.getEntrenamientosPorSesion(sesionId)
    }

    fun getEntrenamientosPorEjercicio(ejercicioId: Int): LiveData<List<EntrenamientoRealizado>> {
        return entrenamientoRealizadoDAO.getEntrenamientosPorEjercicio(ejercicioId)
    }

    fun getAllEntrenamientosConEjercicio(): LiveData<List<EntrenamientoConEjercicio>> {
        return entrenamientoRealizadoDAO.getAllEntrenamientosConEjercicio()
    }

    fun getEntrenamientosConEjercicioPorSesion(sesionId: Int): LiveData<List<EntrenamientoConEjercicio>> {
        return entrenamientoRealizadoDAO.getEntrenamientosConEjercicioPorSesion(sesionId)
    }

    fun getEntrenamientoById(id: Int): LiveData<EntrenamientoRealizado> {
        return entrenamientoRealizadoDAO.getEntrenamientoById(id)
    }

    suspend fun insert(entrenamiento: EntrenamientoRealizado) {
        entrenamientoRealizadoDAO.insert(entrenamiento)
    }

    suspend fun insertAll(entrenamientos: List<EntrenamientoRealizado>) {
        entrenamientoRealizadoDAO.insertAll(entrenamientos)
    }

    suspend fun update(entrenamiento: EntrenamientoRealizado) {
        entrenamientoRealizadoDAO.update(entrenamiento)
    }

    suspend fun delete(entrenamiento: EntrenamientoRealizado) {
        entrenamientoRealizadoDAO.delete(entrenamiento)
    }

    suspend fun deleteEntrenamientosDeSesion(sesionId: Int) {
        entrenamientoRealizadoDAO.deleteEntrenamientosDeSesion(sesionId)
    }

    suspend fun getCount(): Int {
        return entrenamientoRealizadoDAO.getCount()
    }
}
