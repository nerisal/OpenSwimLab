package com.nerisal.openswimlab.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.nerisal.openswimlab.data.local.entity.ActivityEntity
import com.nerisal.openswimlab.data.local.entity.SessionEntity

data class ActivityWithSessions(
    @Embedded val activity: ActivityEntity,

    @Relation(
        entity = SessionEntity::class,
        parentColumn = "workoutId",
        entityColumn = "activityId"
    )
    val sessions: List<SessionWithChildren>
)