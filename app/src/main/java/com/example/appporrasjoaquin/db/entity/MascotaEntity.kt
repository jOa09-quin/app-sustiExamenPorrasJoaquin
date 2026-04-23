package com.example.appporrasjoaquin.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblmascota")
data class MascotaEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var codigo: String,
    var nombre: String,
    var tipo: String,
    var edad: String
)
