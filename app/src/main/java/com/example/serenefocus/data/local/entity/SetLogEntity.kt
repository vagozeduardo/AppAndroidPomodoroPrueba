package com.example.serenefocus.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "SetsLogs",
    foreignKeys = [
        ForeignKey(
            entity = PomodoroSetEntity::class,
            parentColumns = ["idSet"],
            childColumns = ["idSet"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["idSet"])]
)
data class SetLogEntity(
    @PrimaryKey(autoGenerate = true)
    val idSetLog: Int = 0,
    val idSet: Int? = null,
    val snapshotNameSet: String,
    val snapshotWorkMin: Int,
    val snapshotBreakMin: Int,
    val snapshotLongBreakMin: Int,
    val targetSets: Int,
    val startTime: Long,
    val endTime: Long? = null,
    val completedSet: Int = 0,
    val status: String = "IN_PROGRESS"
)