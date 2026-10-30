package com.example.serenefocus.data.local.dao

import androidx.room.*
import com.example.serenefocus.data.local.entity.PomodoroSetEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SetDao {
    @Query("SELECT * FROM PomodoroSets ORDER BY isFavorite DESC, nameSet ASC")
    fun getAllSets(): Flow<List<PomodoroSetEntity>>

    @Query("SELECT * FROM PomodoroSets WHERE isFavorite = 1")
    fun getFavoriteSets(): Flow<List<PomodoroSetEntity>>

    @Query("SELECT * FROM PomodoroSets WHERE idGrupo = :idGrupo")
    fun getSetsByGrupo(idGrupo: Int): Flow<List<PomodoroSetEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSet(set: PomodoroSetEntity): Long

    @Update
    suspend fun updateSet(set: PomodoroSetEntity)

    @Delete
    suspend fun deleteSet(set: PomodoroSetEntity)
}