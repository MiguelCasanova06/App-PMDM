package com.example.appentrenamiento.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.appentrenamiento.conexion.AppDatabase
import com.example.appentrenamiento.conexion.EntrenamientoRealizadoRepository
import com.example.appentrenamiento.modelo.EntrenamientoRealizado
import com.example.appentrenamiento.modelo.EntrenamientoConEjercicio
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EntrenamientoRealizadoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EntrenamientoRealizadoRepository
    val data: LiveData<List<EntrenamientoRealizado>>
    val entrenamientosConEjercicio: LiveData<List<EntrenamientoConEjercicio>>

    init {
        val entrenamientoRealizadoDAO = AppDatabase.getDatabase(application).entrenamientoRealizadoDAO()
        repository = EntrenamientoRealizadoRepository(entrenamientoRealizadoDAO)
        data = repository.getAllEntrenamientos()
        entrenamientosConEjercicio = repository.getAllEntrenamientosConEjercicio()
    }

    fun insert(entrenamiento: EntrenamientoRealizado) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(entrenamiento)
        }
    }

    fun insertAll(entrenamientos: List<EntrenamientoRealizado>) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertAll(entrenamientos)
        }
    }

    fun update(entrenamiento: EntrenamientoRealizado) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.update(entrenamiento)
        }
    }

    fun delete(entrenamiento: EntrenamientoRealizado) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(entrenamiento)
        }
    }

    fun getEntrenamientosPorSesion(sesionId: Int): LiveData<List<EntrenamientoRealizado>> {
        return repository.getEntrenamientosPorSesion(sesionId)
    }

    fun getEntrenamientosPorEjercicio(ejercicioId: Int): LiveData<List<EntrenamientoRealizado>> {
        return repository.getEntrenamientosPorEjercicio(ejercicioId)
    }

    fun getEntrenamientosConEjercicioPorSesion(sesionId: Int): LiveData<List<EntrenamientoConEjercicio>> {
        return repository.getEntrenamientosConEjercicioPorSesion(sesionId)
    }

    fun getEntrenamientoById(id: Int): LiveData<EntrenamientoRealizado> {
        return repository.getEntrenamientoById(id)
    }

    fun deleteEntrenamientosDeSesion(sesionId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteEntrenamientosDeSesion(sesionId)
        }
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