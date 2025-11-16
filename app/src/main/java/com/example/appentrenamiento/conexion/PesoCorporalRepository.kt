package com.example.appentrenamiento.conexion

import androidx.lifecycle.LiveData
import com.example.appentrenamiento.modelo.PesoCorporal

class PesoCorporalRepository(private val pesoCorporalDAO: PesoCorporalDAO) {

    fun getAllPesos(): LiveData<List<PesoCorporal>> {
        return pesoCorporalDAO.getAllPesos()
    }

    fun getAllPesosAscendente(): LiveData<List<PesoCorporal>> {
        return pesoCorporalDAO.getAllPesosAscendente()
    }

    fun getPesoById(id: Int): LiveData<PesoCorporal> {
        return pesoCorporalDAO.getPesoById(id)
    }

    fun getUltimoPeso(): LiveData<PesoCorporal?> {
        return pesoCorporalDAO.getUltimoPeso()
    }

    fun getPesosPorRangoFechas(fechaInicio: Long, fechaFin: Long): LiveData<List<PesoCorporal>> {
        return pesoCorporalDAO.getPesosPorRangoFechas(fechaInicio, fechaFin)
    }

    fun getProgresoPeso(): LiveData<Double?> {
        return pesoCorporalDAO.getProgresoPeso()
    }

    suspend fun insert(peso: PesoCorporal) {
        pesoCorporalDAO.insert(peso)
    }

    suspend fun update(peso: PesoCorporal) {
        pesoCorporalDAO.update(peso)
    }

    suspend fun delete(peso: PesoCorporal) {
        pesoCorporalDAO.delete(peso)
    }

    suspend fun getCount(): Int {
        return pesoCorporalDAO.getCount()
    }
}
