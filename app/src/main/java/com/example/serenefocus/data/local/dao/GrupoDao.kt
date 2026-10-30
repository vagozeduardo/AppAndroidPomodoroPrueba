package com.example.serenefocus.data.local.dao

import androidx.room.*
import com.example.serenefocus.data.local.entity.GrupoTrabajoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GrupoDao {
    @Query("SELECT * FROM GruposTrabajoEntity ORDER BY isFavorite DESC, nameGrupo ASC")
    fun getAllGrupos(): Flow<List<GrupoTrabajoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGrupo(grupo: GrupoTrabajoEntity): Long

    @Delete
    suspend fun deleteGrupo(grupo: GrupoTrabajoEntity)
}