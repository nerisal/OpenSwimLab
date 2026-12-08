package com.nerisal.openswimlab.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index


@Entity(
    tableName = "record",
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
data class RecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long =0,
    val sessionId: Long,

    // times
    val timestamp: Long?,

    // hr
    val hearthRate: Int?,

    // speeds
    val speed: Float?,
    val enhancedSpeed: Float?,

    // cadence
    val cadence: Int?,

    // temperature
    val temperature: Float?,
)