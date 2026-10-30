package com.example.serenefocus.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
import androidx.room.ForeignKey

@Entity(
    tableName = "PomodoroSets",
    foreignKeys = [
        ForeignKey(
            entity = GrupoTrabajoEntity::class,
            parentColumns = ["idGrupo"],
            childColumns = ["idGrupo"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["idGrupo"])]
)
data class PomodoroSetEntity(
    @PrimaryKey(autoGenerate = true)
    val idSet: Int = 0,
    val idGrupo: Int? = null,
    val nameSet: String,
    val workSets: Int = 4,
    val workMin: Int = 25,
    val breakMin: Int = 5,
    val longBreakMin: Int = 30,
    val iconSet: String? = null,
    val isFavorite: Boolean = false
)