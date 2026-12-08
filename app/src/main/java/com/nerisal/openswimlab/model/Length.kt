package com.nerisal.openswimlab.model


import com.nerisal.openswimlab.model.enums.LengthType
import com.nerisal.openswimlab.model.enums.SwimStroke


data class Length (
    // index
    val messageIndex: Int,

    // times
    val startTime: Long?,
    val timestamp: Long?,
    val elapsedTime: Float?,
    val totalTimerTime: Float?,

    // type
    val lengthType: LengthType?, // fit: length_type

    // cadence
    val avgCadence: Int?, // fit: to be derived

    // stroke
    val swimStroke: SwimStroke?, // fit: swim_stroke
    val totalStrokes: Int?, // fit: total_strokes
)