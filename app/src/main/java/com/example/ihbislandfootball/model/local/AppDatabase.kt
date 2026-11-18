package com.example.ihbislandfootball.model.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CamisetaEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun camisetaDao(): CamisetaDao

    // Singleton: solo existe una instancia de la base de datos en toda la app
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ihb_island_football_room.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}