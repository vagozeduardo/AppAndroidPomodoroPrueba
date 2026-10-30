package com.example.serenefocus.data.local.dao

import androidx.room.*
import com.example.serenefocus.data.local.entity.SetLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LogDao {
    @Query("SELECT * FROM SetsLogs ORDER BY startTime DESC")
    fun getAllLogs(): Flow<List<SetLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: SetLogEntity): Long

    @Update
    suspend fun updateLog(log: SetLogEntity)

    @Query("UPDATE SetsLogs SET completedSet = :completedSet WHERE idSetLog = :idLog")
    suspend fun updateCompletedSets(idLog: Int, completedSet: Int)

    @Query("UPDATE SetsLogs SET endTime = :endTime, status = :status WHERE idSetLog = :idLog")
    suspend fun finishLog(idLog: Int, endTime: Long, status: String)
}