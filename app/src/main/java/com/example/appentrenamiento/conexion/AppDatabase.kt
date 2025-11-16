package com.example.appentrenamiento.conexion

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.appentrenamiento.modelo.Ejercicios
import com.example.appentrenamiento.modelo.EntrenamientoRealizado
import com.example.appentrenamiento.modelo.PesoCorporal
import com.example.appentrenamiento.modelo.SesionEntrenamiento

/**
 * Clase abstracta que representa la base de datos de la aplicación
 */
@Database(entities = [Ejercicios::class, PesoCorporal::class, EntrenamientoRealizado::class, SesionEntrenamiento::class], version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // Funciones abstractas para acceder a los DAOs
    // En tiempo de compilación se crearán las implementaciones automáticamente
    abstract fun ejerciciosDao(): EjerciciosDAO
    abstract fun pesoCorporalDAO(): PesoCorporalDAO
    abstract fun entrenamientoRealizadoDAO(): EntrenamientoRealizadoDAO
    abstract fun sesionEntrenamientoDAO(): SesionEntrenamientoDAO

    companion object {
        // @Volatile garantiza que los cambios en INSTANCE sean inmediatamente visibles para todos los hilos
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Obtiene la instancia única de la base de datos
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ejercicios.db3"
                )

                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}