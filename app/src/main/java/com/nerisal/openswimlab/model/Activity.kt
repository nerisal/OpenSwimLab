package com.nerisal.openswimlab.model

data class Activity (
    val sessions: List<Session>,

    // time
    val timestamp: Long?, // number of seconds since FIT Epoch (Midnight December 31, 1989, UTC)
    val totalTimerTime: Float?, // total duration of the activity in seconds
    val localTimestamp: Long?, // number of seconds since FIT Epoch + local time offset

    // sessions
    val numSessions: Int?, // number of sessions inside the activity message
)