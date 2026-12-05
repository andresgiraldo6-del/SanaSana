package com.example.sanasana.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [PacienteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SanaSanaDatabase : RoomDatabase() {

    abstract fun pacienteDao(): PacienteDao

    companion object {

        @Volatile
        private var INSTANCE: SanaSanaDatabase? = null

        fun obtenerBaseDatos(context: Context): SanaSanaDatabase {

            return INSTANCE ?: synchronized(this) {

                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    SanaSanaDatabase::class.java,
                    "sanasana_db"
                ).build()

                INSTANCE = instancia

                instancia
            }
        }
    }
}