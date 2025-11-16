package com.example.appentrenamiento.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.appentrenamiento.conexion.EjerciciosRepository
import com.example.appentrenamiento.conexion.AppDatabase
import com.example.appentrenamiento.modelo.Ejercicios
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel que actúa como intermediario entre el Modelo y la Vista
 * Se encarga de recuperar/persistir los datos y hacerlos accesibles a la interfaz de usuario
 */
class EjerciciosViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EjerciciosRepository
    val data: LiveData<List<Ejercicios>>
    val gruposMusculares: LiveData<List<String>>

    init {
        val ejerciciosDao = AppDatabase.getDatabase(application.applicationContext).ejerciciosDao()
        data = ejerciciosDao.getAllEjercicios()
        repository = EjerciciosRepository(ejerciciosDao)
        gruposMusculares = repository.getTodosLosGruposMusculares()
    }

    fun getEjercicioById(id: Int): LiveData<Ejercicios> {
        return repository.getEjercicioById(id)
    }

    fun getEjerciciosPorMusculo(musculo: String): LiveData<List<Ejercicios>> {
        return repository.getEjerciciosPorMusculo(musculo)
    }

    fun buscarEjerciciosPorNombre(busqueda: String): LiveData<List<Ejercicios>> {
        return repository.buscarEjerciciosPorNombre(busqueda)
    }

    fun insert(ejercicios: Ejercicios) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(ejercicios)
    }

    fun insertAll(ejercicios: List<Ejercicios>) = viewModelScope.launch(Dispatchers.IO) {
        repository.insertAll(ejercicios)
    }

    fun update(ejercicios: Ejercicios) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(ejercicios)
    }

    fun delete(ejercicios: Ejercicios) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(ejercicios)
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