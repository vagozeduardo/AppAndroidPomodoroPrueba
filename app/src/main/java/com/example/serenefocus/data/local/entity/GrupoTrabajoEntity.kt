package com.example.serenefocus.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "GruposTrabajoEntity")
data class GrupoTrabajoEntity(
    @PrimaryKey(autoGenerate = true)
    val idGrupo: Int = 0,
    val nameGrupo: String,
    val colorHex: String = "#000000",
    val iconGrupo: String? = null,
    val isFavorite: Boolean = false
)