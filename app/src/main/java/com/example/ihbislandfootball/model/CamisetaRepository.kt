package com.example.ihbislandfootball.model

import com.example.ihbislandfootball.model.local.CamisetaDao
import com.example.ihbislandfootball.model.local.CamisetaEntity
import kotlinx.coroutines.flow.Flow

class CamisetaRepository(private val dao: CamisetaDao) {

    val todasCamisetas: Flow<List<CamisetaEntity>> = dao.obtenerTodas()

    suspend fun obtenerPorId(id: Int): CamisetaEntity? {
        return dao.obtenerPorId(id)
    }

    suspend fun insertar(camiseta: CamisetaEntity) {
        dao.insertar(camiseta)
    }

    suspend fun actualizar(camiseta: CamisetaEntity) {
        dao.actualizar(camiseta)
    }

    suspend fun eliminar(camiseta: CamisetaEntity) {
        dao.eliminar(camiseta)
    }
}