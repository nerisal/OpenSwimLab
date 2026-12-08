package com.nerisal.openswimlab.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "activity",
    foreignKeys = [ForeignKey(
        entity = WorkoutEntity::class,
        parentColumns = ["id"],
        childColumns = ["workoutId"],
        onDelete = ForeignKey.CASCADE
    )],
)
data class ActivityEntity(
    @PrimaryKey val workoutId: String,
    val timestamp: Long?,
    val totalTimerTime: Float?,
    val localTimestamp: Long?,
    val numSessions: Int?,
)