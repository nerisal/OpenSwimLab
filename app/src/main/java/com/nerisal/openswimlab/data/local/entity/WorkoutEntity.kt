package com.nerisal.openswimlab.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "workout",
    indices = [Index(
        value = ["sourceHash"],
        unique = true
    )]
)
data class WorkoutEntity(
    @PrimaryKey val id: String,
    val name: String,
    val sourceHash: String,
    val rawFilePath: String?,
    val importedAt: String,
)