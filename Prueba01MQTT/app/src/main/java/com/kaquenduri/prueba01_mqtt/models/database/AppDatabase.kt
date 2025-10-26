package com.kaquenduri.prueba01_mqtt.models.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.kaquenduri.prueba01_mqtt.models.dao.AlertaDao
import com.kaquenduri.prueba01_mqtt.models.dao.UsuarioDao
import com.kaquenduri.prueba01_mqtt.models.entities.Alerta
import com.kaquenduri.prueba01_mqtt.models.entities.Usuario

@Database(
    entities = [Usuario::class, Alerta::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun usuarioDao(): UsuarioDao
    abstract fun alertaDao(): AlertaDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "agrocode_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
