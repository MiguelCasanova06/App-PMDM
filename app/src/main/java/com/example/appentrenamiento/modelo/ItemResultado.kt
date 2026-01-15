package com.example.appentrenamiento.modelo

/**
 * Clase sellada que representa los diferentes tipos de items
 * que se pueden mostrar en la pantalla de resultados
 */
sealed class ItemResultado {
    abstract val fecha: Long

    data class ItemEntrenamiento(
        val entrenamientoConEjercicio: EntrenamientoConEjercicio
    ) : ItemResultado() {
        override val fecha: Long = entrenamientoConEjercicio.entrenamiento.fecha
    }

    data class ItemPeso(
        val pesoCorporal: PesoCorporal
    ) : ItemResultado() {
        override val fecha: Long = pesoCorporal.fecha.time
    }
}

