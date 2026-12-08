package com.nerisal.openswimlab.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index
import com.nerisal.openswimlab.model.enums.SwimStroke

@Entity(
    tableName = "session",
    foreignKeys = [
        ForeignKey(
            entity = ActivityEntity::class,
            parentColumns = ["workoutId"],
            childColumns = ["activityId"],
            onDelete = ForeignKey.CASCADE
        ),
    ],
    indices = [Index("activityId")],
)
data class SessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val activityId: String,

    // times
    val startTime: Long?,
    val elapsedTime: Float?,
    val totalTimerTime: Float?,
    val activeTime: Float?,

    // distance
    val distance: Float?,
    val poolLength: Float?,

    // strokes
    val swimStroke: SwimStroke?,
    val totalStrokes: Int?,

    // calories
    val totalCalories: Int?,

    // heart rate
    val avgHeartRate: Int?,
    val maxHeartRate: Int?,
    val minHeartRate: Int?,

    // speed
    val avgSpeed: Float?,
    val maxSpeed: Float?,

    // cadence
    val avgCadence: Int?,
    val maxCadence: Int?,

    // temperature
    val avgTemperature: Float?,
    val maxTemperature: Float?,
)