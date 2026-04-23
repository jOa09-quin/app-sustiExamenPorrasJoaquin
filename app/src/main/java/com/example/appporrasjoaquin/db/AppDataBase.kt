package com.example.appporrasjoaquin.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.appporrasjoaquin.db.dao.MascotaDao
import com.example.appporrasjoaquin.db.entity.MascotaEntity

@Database(entities = [MascotaEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun mascotaDao(): MascotaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bdd_examen"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}