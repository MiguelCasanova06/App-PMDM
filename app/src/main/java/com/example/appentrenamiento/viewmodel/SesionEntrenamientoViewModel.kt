package com.example.appentrenamiento.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.appentrenamiento.conexion.AppDatabase
import com.example.appentrenamiento.conexion.SesionEntrenamientoRepository
import com.example.appentrenamiento.modelo.SesionEntrenamiento
import com.example.appentrenamiento.modelo.SesionConEntrenamientos
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SesionEntrenamientoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SesionEntrenamientoRepository
    val data: LiveData<List<SesionEntrenamiento>>
    val sesionesConEntrenamientos: LiveData<List<SesionConEntrenamientos>>
    val sesionActiva: LiveData<SesionEntrenamiento?>

    // LiveData para sesiones filtradas
    private val _sesionesFiltradas = MutableLiveData<List<SesionConEntrenamientos>>()
    val sesionesFiltradas: LiveData<List<SesionConEntrenamientos>> = _sesionesFiltradas

    private var filtroActivo = false

    init {
        val sesionEntrenamientoDAO = AppDatabase.getDatabase(application).sesionEntrenamientoDAO()
        repository = SesionEntrenamientoRepository(sesionEntrenamientoDAO)
        data = repository.getAllSesiones()
        sesionesConEntrenamientos = repository.getAllSesionesConEntrenamientos()
        sesionActiva = repository.getSesionActiva()
    }

    fun insert(sesion: SesionEntrenamiento, onResult: (Long) -> Unit = {}) {
        viewModelScope.launch(Dispatchers.IO) {
            val sesionId = repository.insert(sesion)
            withContext(Dispatchers.Main) {
                onResult(sesionId)
            }
        }
    }

    fun update(sesion: SesionEntrenamiento) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.update(sesion)
        }
    }

    fun delete(sesion: SesionEntrenamiento) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(sesion)
        }
    }

    fun getSesionById(sesionId: Int): LiveData<SesionEntrenamiento> {
        return repository.getSesionById(sesionId)
    }

    fun getSesionConEntrenamientos(sesionId: Int): LiveData<SesionConEntrenamientos> {
        return repository.getSesionConEntrenamientos(sesionId)
    }

    fun getCount(onResult: (Int) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val count = repository.getCount()
            withContext(Dispatchers.Main) {
                onResult(count)
            }
        }
    }

    // Método para filtrado por fecha específica
    fun filtrarPorFecha(fecha: Long?) {
        if (fecha != null) {
            filtroActivo = true
            // Calcular el inicio y fin del día
            val calendar = java.util.Calendar.getInstance()
            calendar.timeInMillis = fecha
            calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
            calendar.set(java.util.Calendar.MINUTE, 0)
            calendar.set(java.util.Calendar.SECOND, 0)
            calendar.set(java.util.Calendar.MILLISECOND, 0)
            val inicioDia = calendar.timeInMillis

            calendar.add(java.util.Calendar.DAY_OF_MONTH, 1)
            val finDia = calendar.timeInMillis

            val sesionesLiveData = repository.getSesionesPorFecha(inicioDia, finDia)
            sesionesLiveData.observeForever { sesiones ->
                _sesionesFiltradas.value = sesiones
            }
        } else {
            limpiarFiltro()
        }
    }

    fun limpiarFiltro() {
        filtroActivo = false
        _sesionesFiltradas.value = sesionesConEntrenamientos.value ?: emptyList()
    }

    fun isFiltroActivo(): Boolean = filtroActivo
}
