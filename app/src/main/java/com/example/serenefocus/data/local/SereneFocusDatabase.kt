package com.example.serenefocus.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.serenefocus.data.local.dao.GrupoDao
import com.example.serenefocus.data.local.dao.LogDao
import com.example.serenefocus.data.local.dao.SetDao
import com.example.serenefocus.data.local.entity.GrupoTrabajoEntity
import com.example.serenefocus.data.local.entity.PomodoroSetEntity
import com.example.serenefocus.data.local.entity.SetLogEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [GrupoTrabajoEntity::class, PomodoroSetEntity::class, SetLogEntity::class],
    version = 1,
    exportSchema = true
)
abstract class SereneFocusDatabase : RoomDatabase() {

    abstract fun grupoDao(): GrupoDao
    abstract fun setDao(): SetDao
    abstract fun logDao(): LogDao

    class SeedCallback(
        private val scope: CoroutineScope,
        private val provider: () -> SereneFocusDatabase
    ) : RoomDatabase.Callback() {

        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            // Insertar datos iniciales en segundo plano al crear la BD por primera vez
            scope.launch(Dispatchers.IO) {
                val database = provider()
                val grupoDao = database.grupoDao()
                val setDao = database.setDao()
                val logDao = database.logDao()

                // 1. Grupos
                val idProg = grupoDao.insertGrupo(GrupoTrabajoEntity(nameGrupo = "Programación", colorHex = "#0000FF", iconGrupo = "ic_code", isFavorite = true)).toInt()
                val idLec = grupoDao.insertGrupo(GrupoTrabajoEntity(nameGrupo = "Lectura", colorHex = "#00FF00", iconGrupo = "ic_book", isFavorite = false)).toInt()

                // 2. Sets
                val idSetApi = setDao.insertSet(PomodoroSetEntity(idGrupo = idProg, nameSet = "Aprender API", workSets = 4, workMin = 25, breakMin = 5, longBreakMin = 30, isFavorite = true)).toInt()
                val idSetJava = setDao.insertSet(PomodoroSetEntity(idGrupo = idProg, nameSet = "Java Core", workSets = 4, workMin = 30, breakMin = 5, longBreakMin = 20, isFavorite = false)).toInt()
                val idSetOdi = setDao.insertSet(PomodoroSetEntity(idGrupo = idLec, nameSet = "La Odisea", workSets = 4, workMin = 25, breakMin = 10, longBreakMin = 20, isFavorite = true)).toInt()

                // 3. Logs de prueba
                logDao.insertLog(SetLogEntity(idSet = idSetApi, snapshotNameSet = "Aprender API", snapshotWorkMin = 25, snapshotBreakMin = 5, snapshotLongBreakMin = 30, targetSets = 4, startTime = 1729679166000L, endTime = 1729681425000L, completedSet = 1, status = "ABANDONED"))
                logDao.insertLog(SetLogEntity(idSet = idSetJava, snapshotNameSet = "Java Core", snapshotWorkMin = 30, snapshotBreakMin = 5, snapshotLongBreakMin = 20, targetSets = 4, startTime = 1729685000000L, endTime = 1729692200000L, completedSet = 4, status = "COMPLETED"))
                logDao.insertLog(SetLogEntity(idSet = idSetOdi, snapshotNameSet = "La Odisea", snapshotWorkMin = 25, snapshotBreakMin = 10, snapshotLongBreakMin = 20, targetSets = 4, startTime = 1729695000000L, endTime = 1729702200000L, completedSet = 4, status = "COMPLETED"))
            }
        }
    }
}