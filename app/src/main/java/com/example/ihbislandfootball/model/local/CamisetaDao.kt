package com.example.ihbislandfootball.model.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CamisetaDao {

    // Al devolver Flow, Room avisa solo cada vez que cambia la tabla
    @Query("SELECT * FROM camisetas ORDER BY id DESC")
    fun obtenerTodas(): Flow<List<CamisetaEntity>>

    @Query("SELECT * FROM camisetas WHERE id = :id")
    suspend fun obtenerPorId(id: Int): CamisetaEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(camiseta: CamisetaEntity)

    @Update
    suspend fun actualizar(camiseta: CamisetaEntity)

    @Delete
    suspend fun eliminar(camiseta: CamisetaEntity)
}

