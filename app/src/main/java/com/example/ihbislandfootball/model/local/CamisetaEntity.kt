package com.example.ihbislandfootball.model.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Cada propiedad es una columna de la tabla "camisetas"
@Entity(tableName = "camisetas")
data class CamisetaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val equipo: String,
    val temporada: String,
    val talla: String,
    val estado: String,
    val esFavorita: Boolean = false
)