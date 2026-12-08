package com.nerisal.openswimlab.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index

import com.nerisal.openswimlab.model.enums.LengthType
import com.nerisal.openswimlab.model.enums.SwimStroke

@Entity(
    tableName = "length",
    foreignKeys = [
        ForeignKey(
            entity = SessionEntity::class,
            parentColumns = ["id"],
            childColumns = ["sessionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("sessionId")]
)
data class LengthEntity(
    @PrimaryKey(autoGenerate = true) val id: Long =0,
    val sessionId: Long,

    val messageIndex: Int,

    val startTime: Long?,
    val timestamp: Long?,
    val elapsedTime: Float?,
    val totalTimerTime: Float?,

    val lengthType: LengthType?,

    val avgCadence: Int?,

    val swimStroke: SwimStroke?,
    val totalStrokes: Int?,
)