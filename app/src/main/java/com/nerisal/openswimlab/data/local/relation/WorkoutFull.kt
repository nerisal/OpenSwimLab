package com.nerisal.openswimlab.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.nerisal.openswimlab.data.local.entity.ActivityEntity
import com.nerisal.openswimlab.data.local.entity.WorkoutEntity

data class WorkoutFull(
    @Embedded val workout: WorkoutEntity,

    @Relation(
        entity = ActivityEntity::class,
        parentColumn = "id",
        entityColumn = "workoutId"
    )
    val activity: ActivityWithSessions?
)
