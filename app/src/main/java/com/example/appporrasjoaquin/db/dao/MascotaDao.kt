package com.example.appporrasjoaquin.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.appporrasjoaquin.db.entity.MascotaEntity

@Dao
interface MascotaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun guardarMascota(mascota: MascotaEntity)

    @Query("SELECT * FROM tblmascota")
    fun obtenerMascotas(): List<MascotaEntity>
}