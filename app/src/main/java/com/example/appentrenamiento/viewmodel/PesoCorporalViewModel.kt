package com.example.appentrenamiento.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.appentrenamiento.conexion.AppDatabase
import com.example.appentrenamiento.conexion.PesoCorporalRepository
import com.example.appentrenamiento.modelo.PesoCorporal
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PesoCorporalViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PesoCorporalRepository
    val data: LiveData<List<PesoCorporal>>
    val ultimoPeso: LiveData<PesoCorporal?>
    val progresoPeso: LiveData<Double?>

    init {
        val pesoCorporalDAO = AppDatabase.getDatabase(application).pesoCorporalDAO()
        repository = PesoCorporalRepository(pesoCorporalDAO)
        data = repository.getAllPesos()
        ultimoPeso = repository.getUltimoPeso()
        progresoPeso = repository.getProgresoPeso()
    }

    fun insert(peso: PesoCorporal) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(peso)
        }
    }

    fun update(peso: PesoCorporal) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.update(peso)
        }
    }

    fun delete(peso: PesoCorporal) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(peso)
        }
    }

    fun getAllPesosAscendente(): LiveData<List<PesoCorporal>> {
        return repository.getAllPesosAscendente()
    }

    fun getPesoById(id: Int): LiveData<PesoCorporal> {
        return repository.getPesoById(id)
    }

    fun getPesosPorRangoFechas(fechaInicio: Long, fechaFin: Long): LiveData<List<PesoCorporal>> {
        return repository.getPesosPorRangoFechas(fechaInicio, fechaFin)
    }

    fun getCount(onResult: (Int) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val count = repository.getCount()
            withContext(Dispatchers.Main) {
                onResult(count)
            }
        }
    }
}