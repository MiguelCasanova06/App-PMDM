package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import com.example.appentrenamiento.modelo.SesionEntrenamiento
import com.example.appentrenamiento.modelo.SesionConEntrenamientos

class SesionEntrenamientoRepository(private val sesionEntrenamientoDAO: SesionEntrenamientoDAO) {

    fun getAllSesiones(): LiveData<List<SesionEntrenamiento>> {
        return sesionEntrenamientoDAO.getAllSesiones()
    }

    fun getSesionById(sesionId: Int): LiveData<SesionEntrenamiento> {
        return sesionEntrenamientoDAO.getSesionById(sesionId)
    }

    fun getAllSesionesConEntrenamientos(): LiveData<List<SesionConEntrenamientos>> {
        return sesionEntrenamientoDAO.getAllSesionesConEntrenamientos()
    }

    fun getSesionConEntrenamientos(sesionId: Int): LiveData<SesionConEntrenamientos> {
        return sesionEntrenamientoDAO.getSesionConEntrenamientos(sesionId)
    }

    fun getSesionActiva(): LiveData<SesionEntrenamiento?> {
        return sesionEntrenamientoDAO.getSesionActiva()
    }

    suspend fun insert(sesion: SesionEntrenamiento): Long {
        return sesionEntrenamientoDAO.insert(sesion)
    }

    suspend fun update(sesion: SesionEntrenamiento) {
        sesionEntrenamientoDAO.update(sesion)
    }

    suspend fun delete(sesion: SesionEntrenamiento) {
        sesionEntrenamientoDAO.delete(sesion)
    }

    suspend fun getCount(): Int {
        return sesionEntrenamientoDAO.getCount()
    }

    // Método para filtrado por fecha específica
    fun getSesionesPorFecha(fechaInicio: Long, fechaFin: Long): LiveData<List<SesionConEntrenamientos>> {
        return sesionEntrenamientoDAO.getSesionesPorFecha(fechaInicio, fechaFin)
    }
}
