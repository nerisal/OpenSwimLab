package com.nerisal.openswimlab.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index
import com.nerisal.openswimlab.model.enums.SwimStroke


@Entity(
    tableName = "lap",
    foreignKeys = [
        ForeignKey(
            entity = SessionEntity::class,
            parentColumns = ["id"],
            childColumns = ["sessionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("sessionId")],
)
data class LapEntity(
    @PrimaryKey(autoGenerate = true) val id: Long =0,
    val sessionId: Long,

    val lapIndex: Int,
    val firstLengthIndex: Int?,

    // times
    val startTime: Long?,
    val timestamp: Long?,
    val elapsedTime: Float?,
    val totalTimerTime: Float?,
    val activeTime: Float?,

    // distance
    val distance: Float?,
    // calories
    val totalCalories: Int?,

    // heart rate
    val avgHeartRate: Int?,
    val maxHeartRate: Int?,
    val minHeartRate: Int?,

    // stroke
    val swimStroke: SwimStroke?,
    val totalStrokes: Int?,
    val avgStrokeDistance: Float?,

    // swolf
    val avgSwolf: Int?,

    // cadence
    val maxCadence: Int?,
    val avgCadence: Int?,

    // speed
    val avgSpeed: Float?,
    val maxSpeed: Float?,

    // lengths
    val numLengths: Int?,
    val numActiveLengths: Int?,
)