package com.nerisal.openswimlab.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.nerisal.openswimlab.data.local.entity.LapEntity
import com.nerisal.openswimlab.data.local.entity.LengthEntity
import com.nerisal.openswimlab.data.local.entity.RecordEntity
import com.nerisal.openswimlab.data.local.entity.SessionEntity

data class SessionWithChildren(
    @Embedded val session: SessionEntity,

    @Relation(parentColumn = "id", entityColumn = "sessionId")
    val laps: List<LapEntity>,

    @Relation(parentColumn = "id", entityColumn = "sessionId")
    val lengths: List<LengthEntity>,

    @Relation(parentColumn = "id", entityColumn = "sessionId")
    val records: List<RecordEntity>
)