package com.example.serenefocus.data.repository

import com.example.serenefocus.data.local.dao.GrupoDao
import com.example.serenefocus.data.local.dao.LogDao
import com.example.serenefocus.data.local.dao.SetDao
import com.example.serenefocus.data.local.entity.SetLogEntity
import kotlinx.coroutines.flow.Flow

class SereneFocusRepository(
    private val grupoDao: GrupoDao,
    private val setDao: SetDao,
    private val logDao: LogDao
){
    val allGrupos = grupoDao.getAllGrupos()
    val allSets = setDao.getAllSets()
    val favoriteSets = setDao.getFavoriteSets()
    val allLogs = logDao.getAllLogs()

    suspend fun startSession(log: SetLogEntity): Long = logDao.insertLog(log)
    suspend fun updateProgress(idLog: Int, completedSets: Int) = logDao.updateCompletedSets(idLog, completedSets)
    suspend fun finishSession(idLog: Int, endTime: Long, status: String) = logDao.finishLog(idLog, endTime, status)
}