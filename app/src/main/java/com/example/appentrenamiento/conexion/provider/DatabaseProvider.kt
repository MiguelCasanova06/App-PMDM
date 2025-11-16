package com.example.appentrenamiento.conexion.provider

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import com.example.appentrenamiento.conexion.AppDatabase
import com.example.appentrenamiento.modelo.Ejercicios
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Provider que inicializa la base de datos con datos predefinidos
 * Se ejecuta automáticamente la primera vez que se abre la app
 */
object DatabaseProvider {

    private const val PREFS_NAME = "database_prefs"
    private const val KEY_DB_INITIALIZED = "db_initialized"

    /**
     * Inicializa la base de datos si es necesario
     * @param context Contexto de la aplicación
     */
    fun initializeDatabaseIfNeeded(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val isInitialized = prefs.getBoolean(KEY_DB_INITIALIZED, false)

        if (!isInitialized) {
            CoroutineScope(Dispatchers.IO).launch {
                val database = AppDatabase.getDatabase(context)

                // Verificar si ya hay ejercicios en la BD
                val count = database.ejerciciosDao().getCount()

                if (count == 0) {
                    // Poblar la base de datos
                    database.ejerciciosDao().insertAll(getAllEjercicios())

                    // Marcar como inicializada
                    prefs.edit().putBoolean(KEY_DB_INITIALIZED, true).apply()
                }
            }
        }
    }

    /**
     * Obtiene la lista completa de ejercicios predefinidos
     * Organizado por grupos musculares
     */
    private fun getAllEjercicios(): List<Ejercicios> {
        return listOf(
            // ==================== PECHO ====================
            Ejercicios(
                idEjercicio = 1,
                nombre = "Press de banca plano",
                musculo = "Pecho",
                ejecucion = "Acostado en banco plano, baja la barra hasta el pecho y empuja hacia arriba controladamente."
            ),
            Ejercicios(
                idEjercicio = 2,
                nombre = "Press inclinado con barra",
                musculo = "Pecho",
                ejecucion = "En banco inclinado 30-45°, realiza el press enfocándote en la parte superior del pecho."
            ),
            Ejercicios(
                idEjercicio = 3,
                nombre = "Press declinado con barra",
                musculo = "Pecho",
                ejecucion = "En banco declinado, trabaja la parte inferior del pecho con el movimiento de press."
            ),
            Ejercicios(
                idEjercicio = 4,
                nombre = "Aperturas con mancuernas",
                musculo = "Pecho",
                ejecucion = "Abre los brazos en forma de arco manteniendo una ligera flexión en los codos."
            ),
            Ejercicios(
                idEjercicio = 5,
                nombre = "Fondos en paralelas",
                musculo = "Pecho",
                ejecucion = "Inclínate hacia adelante y desciende flexionando los codos hasta sentir el estiramiento en el pecho."
            ),
            Ejercicios(
                idEjercicio = 6,
                nombre = "Press con mancuernas",
                musculo = "Pecho",
                ejecucion = "Similar al press de banca pero con mancuernas, permite mayor rango de movimiento."
            ),
            Ejercicios(
                idEjercicio = 7,
                nombre = "Cruces en polea",
                musculo = "Pecho",
                ejecucion = "De pie entre dos poleas altas, cruza las manos frente al cuerpo contrayendo el pecho."
            ),

            // ==================== ESPALDA ====================
            Ejercicios(
                idEjercicio = 8,
                nombre = "Peso muerto",
                musculo = "Espalda",
                ejecucion = "Levanta la barra desde el suelo manteniendo la espalda recta y el core activado."
            ),
            Ejercicios(
                idEjercicio = 9,
                nombre = "Dominadas",
                musculo = "Espalda",
                ejecucion = "Cuelga de la barra con las manos en pronación y sube hasta que la barbilla supere la barra."
            ),
            Ejercicios(
                idEjercicio = 10,
                nombre = "Remo con barra",
                musculo = "Espalda",
                ejecucion = "Inclinado, lleva la barra hacia el abdomen apretando los omóplatos."
            ),
            Ejercicios(
                idEjercicio = 11,
                nombre = "Remo con mancuerna",
                musculo = "Espalda",
                ejecucion = "Apoyado en banco, rema la mancuerna hacia la cadera manteniendo el codo cerca del cuerpo."
            ),
            Ejercicios(
                idEjercicio = 12,
                nombre = "Jalón al pecho",
                musculo = "Espalda",
                ejecucion = "Sentado, tira de la barra hacia el pecho superior arqueando ligeramente la espalda."
            ),
            Ejercicios(
                idEjercicio = 13,
                nombre = "Jalón polea baja",
                musculo = "Espalda",
                ejecucion = "Sentado, tira del agarre hacia el abdomen manteniendo el pecho erguido."
            ),
            Ejercicios(
                idEjercicio = 14,
                nombre = "Pull-over con mancuerna",
                musculo = "Espalda",
                ejecucion = "Acostado transversalmente en banco, baja la mancuerna detrás de la cabeza y vuelve."
            ),

            // ==================== PIERNAS ====================
            Ejercicios(
                idEjercicio = 15,
                nombre = "Sentadilla con barra",
                musculo = "Piernas",
                ejecucion = "Con la barra sobre los hombros, desciende flexionando rodillas hasta 90° o más."
            ),
            Ejercicios(
                idEjercicio = 16,
                nombre = "Sentadilla frontal",
                musculo = "Piernas",
                ejecucion = "Con la barra sobre los hombros delanteros, desciende manteniendo el torso erguido."
            ),
            Ejercicios(
                idEjercicio = 17,
                nombre = "Prensa de piernas",
                musculo = "Piernas",
                ejecucion = "Sentado en la máquina, empuja la plataforma con los pies hasta la extensión casi completa."
            ),
            Ejercicios(
                idEjercicio = 18,
                nombre = "Zancadas con mancuernas",
                musculo = "Piernas",
                ejecucion = "Da un paso largo hacia adelante y desciende flexionando ambas rodillas a 90°."
            ),
            Ejercicios(
                idEjercicio = 19,
                nombre = "Extensión de cuádriceps",
                musculo = "Piernas",
                ejecucion = "Sentado en la máquina, extiende las piernas levantando el peso con los cuádriceps."
            ),
            Ejercicios(
                idEjercicio = 20,
                nombre = "Curl femoral tumbado",
                musculo = "Piernas",
                ejecucion = "Boca abajo en la máquina, flexiona las piernas llevando los talones hacia los glúteos."
            ),
            Ejercicios(
                idEjercicio = 21,
                nombre = "Peso muerto rumano",
                musculo = "Piernas",
                ejecucion = "Con ligera flexión de rodillas, baja la barra manteniendo la espalda recta hasta sentir el estiramiento en isquios."
            ),
            Ejercicios(
                idEjercicio = 22,
                nombre = "Elevaciones de gemelos de pie",
                musculo = "Piernas",
                ejecucion = "De pie con el peso sobre los hombros, elévate sobre las puntas de los pies."
            ),

            // ==================== HOMBROS ====================
            Ejercicios(
                idEjercicio = 23,
                nombre = "Press militar con barra",
                musculo = "Hombros",
                ejecucion = "De pie o sentado, empuja la barra desde los hombros hasta la extensión completa sobre la cabeza."
            ),
            Ejercicios(
                idEjercicio = 24,
                nombre = "Press con mancuernas sentado",
                musculo = "Hombros",
                ejecucion = "Sentado con respaldo, empuja las mancuernas hacia arriba hasta juntar los brazos."
            ),
            Ejercicios(
                idEjercicio = 25,
                nombre = "Elevaciones laterales",
                musculo = "Hombros",
                ejecucion = "De pie, eleva las mancuernas lateralmente hasta la altura de los hombros."
            ),
            Ejercicios(
                idEjercicio = 26,
                nombre = "Elevaciones frontales",
                musculo = "Hombros",
                ejecucion = "Eleva la mancuerna o barra al frente hasta la altura de los hombros."
            ),
            Ejercicios(
                idEjercicio = 27,
                nombre = "Pájaros con mancuernas",
                musculo = "Hombros",
                ejecucion = "Inclinado, abre los brazos lateralmente trabajando el deltoides posterior."
            ),
            Ejercicios(
                idEjercicio = 28,
                nombre = "Remo al mentón",
                musculo = "Hombros",
                ejecucion = "De pie, tira de la barra hacia el mentón manteniendo los codos altos."
            ),

            // ==================== BÍCEPS ====================
            Ejercicios(
                idEjercicio = 29,
                nombre = "Curl con barra",
                musculo = "Bíceps",
                ejecucion = "De pie, flexiona los codos llevando la barra hacia los hombros sin mover los codos."
            ),
            Ejercicios(
                idEjercicio = 30,
                nombre = "Curl con mancuernas",
                musculo = "Bíceps",
                ejecucion = "Alterna o simultáneamente, flexiona los codos llevando las mancuernas hacia los hombros."
            ),
            Ejercicios(
                idEjercicio = 31,
                nombre = "Curl martillo",
                musculo = "Bíceps",
                ejecucion = "Con las palmas enfrentadas, flexiona los codos trabajando bíceps y antebrazo."
            ),
            Ejercicios(
                idEjercicio = 32,
                nombre = "Curl predicador",
                musculo = "Bíceps",
                ejecucion = "Apoyado en banco Scott, realiza curl aislando completamente el bíceps."
            ),
            Ejercicios(
                idEjercicio = 33,
                nombre = "Curl concentrado",
                musculo = "Bíceps",
                ejecucion = "Sentado, apoya el codo en el muslo y realiza curl concentrando la contracción."
            ),

            // ==================== TRÍCEPS ====================
            Ejercicios(
                idEjercicio = 34,
                nombre = "Press francés",
                musculo = "Tríceps",
                ejecucion = "Acostado, baja la barra hacia la frente flexionando solo los codos."
            ),
            Ejercicios(
                idEjercicio = 35,
                nombre = "Extensiones con polea",
                musculo = "Tríceps",
                ejecucion = "De pie frente a la polea, empuja la barra hacia abajo extendiendo los codos."
            ),
            Ejercicios(
                idEjercicio = 36,
                nombre = "Fondos para tríceps",
                musculo = "Tríceps",
                ejecucion = "En paralelas o banco, desciende manteniendo el torso erguido."
            ),
            Ejercicios(
                idEjercicio = 37,
                nombre = "Patada de tríceps",
                musculo = "Tríceps",
                ejecucion = "Inclinado, extiende el brazo hacia atrás manteniendo el codo fijo."
            ),
            Ejercicios(
                idEjercicio = 38,
                nombre = "Press cerrado",
                musculo = "Tríceps",
                ejecucion = "En banco plano con agarre estrecho, enfatiza el trabajo de tríceps."
            ),

            // ==================== ABDOMINALES ====================
            Ejercicios(
                idEjercicio = 39,
                nombre = "Crunch abdominal",
                musculo = "Abdominales",
                ejecucion = "Acostado, eleva el torso superior contrayendo el abdomen."
            ),
            Ejercicios(
                idEjercicio = 40,
                nombre = "Plancha frontal",
                musculo = "Abdominales",
                ejecucion = "En posición de plancha sobre antebrazos, mantén el cuerpo recto activando el core."
            ),
            Ejercicios(
                idEjercicio = 41,
                nombre = "Elevaciones de piernas",
                musculo = "Abdominales",
                ejecucion = "Acostado o colgado, eleva las piernas hasta formar 90° con el torso."
            ),
            Ejercicios(
                idEjercicio = 42,
                nombre = "Russian twist",
                musculo = "Abdominales",
                ejecucion = "Sentado con el torso inclinado, rota el tronco de lado a lado."
            ),
            Ejercicios(
                idEjercicio = 43,
                nombre = "Mountain climbers",
                musculo = "Abdominales",
                ejecucion = "En posición de plancha, lleva alternativamente las rodillas al pecho."
            ),
            Ejercicios(
                idEjercicio = 44,
                nombre = "Bicicleta abdominal",
                musculo = "Abdominales",
                ejecucion = "Acostado, alterna codo con rodilla opuesta en movimiento de pedaleo."
            ),

            // ==================== CARDIO / FUNCIONAL ====================
            Ejercicios(
                idEjercicio = 45,
                nombre = "Burpees",
                musculo = "Funcional",
                ejecucion = "Combinación de sentadilla, plancha, flexión y salto en un solo movimiento."
            ),
            Ejercicios(
                idEjercicio = 46,
                nombre = "Saltos al cajón",
                musculo = "Funcional",
                ejecucion = "Salta sobre un cajón o plataforma con ambos pies y desciende controladamente."
            ),
            Ejercicios(
                idEjercicio = 47,
                nombre = "Kettlebell swing",
                musculo = "Funcional",
                ejecucion = "Balancea la kettlebell desde entre las piernas hasta la altura del pecho."
            ),
            Ejercicios(
                idEjercicio = 48,
                nombre = "Battle ropes",
                musculo = "Funcional",
                ejecucion = "Agita las cuerdas alternativamente creando ondas continuas."
            ),
            Ejercicios(
                idEjercicio = 49,
                nombre = "Farmer's walk",
                musculo = "Funcional",
                ejecucion = "Camina con mancuernas o kettlebells pesadas en cada mano manteniendo buena postura."
            ),
            Ejercicios(
                idEjercicio = 50,
                nombre = "Thruster con barra",
                musculo = "Funcional",
                ejecucion = "Combina sentadilla frontal con press militar en un movimiento fluido."
            )
        )
    }

    /**
     * Fuerza la reinicialización de la base de datos (para desarrollo/testing)
     */
    fun resetDatabase(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_DB_INITIALIZED, false).apply()
    }
}

