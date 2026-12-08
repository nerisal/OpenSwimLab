package com.nerisal.openswimlab.fit

import com.garmin.fit.ActivityMesg
import com.garmin.fit.DeviceInfoMesg
import com.garmin.fit.GarminProduct
import com.garmin.fit.LapMesg
import com.garmin.fit.LengthMesg
import com.garmin.fit.Manufacturer
import com.garmin.fit.RecordMesg
import com.garmin.fit.SessionMesg
import com.garmin.fit.Sport
import com.garmin.fit.SubSport
import com.garmin.fit.SwimStroke as FitSwimStroke
import com.garmin.fit.LengthType as FitLengthType

import com.nerisal.openswimlab.model.*
import com.nerisal.openswimlab.model.enums.LengthType
import com.nerisal.openswimlab.model.enums.SwimStroke
import java.util.UUID

class FitImportException(message: String) : Exception(message)

class FitMapper {

    fun toWorkout(raw: RawFitWorkout, info: ImportInfo): Workout {
        val activityMesg = raw.activity
            ?: throw FitImportException("File incomplete or corrupted: no Activity message detected")

        val swimSession = raw.sessions.filter {
            it.sport == Sport.SWIMMING && it.subSport == SubSport.LAP_SWIMMING // Only works with lap swimming for now
            //TODO: extend to open water swimming in the future
        }

        if (swimSession.isEmpty()) {
            throw FitImportException("No Pool Lap Swimming Session detected in the file")
        }

        val sessions = swimSession.map {
            s -> mapSession(
                s,
                laps = raw.laps.filter { inSession(it.startTime?.date?.time, s) },
                lengths = raw.lengths.filter { inSession(it.startTime?.date?.time, s) },
                records = raw.records.filter { inSession(it.timestamp?.date?.time, s)}
            )
        }

        val workout = Workout(
            id = UUID.randomUUID().toString(),
            sourceHash = info.sourceHash,
            rawFilePath = info.rawFilePath,
            importedAt = info.importedAt,
            name = null,
            activity = mapActivity(activityMesg, sessions),
            devices = raw.deviceInfo.map { mapDeviceInfo(it) },
        )

        return workout
    }

    private fun inSession(timeMs: Long?, s: SessionMesg): Boolean {
        val start = s.startTime?.date?.time ?: return false
        val end = s.timestamp?.date?.time ?: return false
        return (timeMs != null) && (start <= timeMs) && (timeMs <= end)
    }

    private fun mapActivity(a: ActivityMesg, sessions: List<Session>): Activity {

        return Activity(
            sessions = sessions,

            timestamp = a.timestamp?.date?.time,
            totalTimerTime = a.totalTimerTime,
            localTimestamp = a.localTimestamp,

            numSessions = a.numSessions,
        )
    }

    private fun mapSession(s: SessionMesg, laps: List<LapMesg>, lengths: List<LengthMesg>, records: List<RecordMesg>): Session = Session(
        laps = laps.map(::mapLap),
        lengths = lengths.map(::mapLength),
        records = records.map(::mapRecord),


        startTime = s.startTime?.date?.time,
        elapsedTime = s.totalElapsedTime,
        totalTimerTime = s.totalTimerTime,
        activeTime = s.activeTime,

        distance = s.totalDistance,
        poolLength = s.poolLength,

        swimStroke = mapStroke(s.swimStroke),
        totalStrokes = s.totalStrokes.toInt(),

        totalCalories = s.totalCalories,

        avgHeartRate = s.avgHeartRate?.toInt(),
        maxHeartRate = s.maxHeartRate?.toInt(),
        minHeartRate = s.minHeartRate?.toInt(),

        avgSpeed = s.avgSpeed,
        maxSpeed = s.maxSpeed,

        avgCadence = s.avgCadence?.toInt(),
        maxCadence = s.maxCadence?.toInt(),

        avgTemperature = s.avgTemperature?.toFloat(),
        maxTemperature = s.maxTemperature?.toFloat(),
    )

    private fun mapLap(lap: LapMesg): Lap = Lap(
        index = lap.messageIndex,
        firstLengthIndex = lap.firstLengthIndex,

        startTime = lap.startTime?.date?.time,
        timestamp = lap.timestamp?.date?.time,
        elapsedTime = lap.totalElapsedTime,
        totalTimerTime = lap.totalTimerTime,
        activeTime = lap.activeTime,

        distance = lap.totalDistance,

        totalCalories = lap.totalCalories,

        avgHeartRate = lap.avgHeartRate?.toInt(),
        maxHeartRate = lap.maxHeartRate?.toInt(),
        minHeartRate = lap.minHeartRate?.toInt(),

        swimStroke = mapStroke(lap.swimStroke),
        totalStrokes = lap.totalStrokes?.toInt(),
        avgStrokeDistance = lap.avgStrokeDistance,

        avgSwolf = lap.avgSwolf,

        avgCadence = lap.avgCadence?.toInt(),
        maxCadence = lap.maxCadence?.toInt(),

        avgSpeed = lap.avgSpeed,
        maxSpeed = lap.maxSpeed,

        numLengths = lap.numLengths,
        numActiveLengths = lap.numActiveLengths,
        )

    private fun mapLength(len: LengthMesg): Length = Length(
        messageIndex = len.messageIndex,

        startTime = len.startTime?.date?.time,
        timestamp = len.timestamp?.date?.time,
        elapsedTime = len.totalElapsedTime,
        totalTimerTime = len.totalTimerTime,

        lengthType = mapLength(len.lengthType),

        avgCadence = len.avgSwimmingCadence?.toInt(),

        swimStroke = mapStroke(len.swimStroke),
        totalStrokes = len.totalStrokes.toInt(),
    )

    private fun mapRecord(r: RecordMesg): Record = Record(
        timestamp = r.timestamp?.date?.time,

        heartRate = r.heartRate?.toInt(),

        speed = r.speed,
        enhancedSpeed = r.enhancedSpeed,

        cadence = r.cadence?.toInt(),
        temperature = r.temperature?.toFloat()
    )

    private fun mapDeviceInfo(d: DeviceInfoMesg): Device{
        val detectedName = d.productName ?: run{
            if (d.manufacturer == Manufacturer.GARMIN) {
                d.product?.let { GarminProduct.getStringFromValue(it) }
            } else if (d.productName != null)
            {
                d.productName
            }
            else null
        }

        return Device(
            manufacturer = d.manufacturer,
            product = d.product,

            serialNumber = d.serialNumber,
            productName = detectedName,
        )
    }

    private fun mapStroke(s: FitSwimStroke?): SwimStroke? = when(s) {
        null -> null
        FitSwimStroke.FREESTYLE -> SwimStroke.FREESTYLE
        FitSwimStroke.BACKSTROKE -> SwimStroke.BACKSTROKE
        FitSwimStroke.BREASTSTROKE -> SwimStroke.BREASTSTROKE
        FitSwimStroke.BUTTERFLY -> SwimStroke.BUTTERFLY
        FitSwimStroke.DRILL -> SwimStroke.DRILL
        FitSwimStroke.IM -> SwimStroke.IM
        FitSwimStroke.MIXED -> SwimStroke.MIXED
        else -> SwimStroke.UNKNOWN
    }

    private fun mapLength(t: FitLengthType?): LengthType? = when(t) {
        null -> null
        FitLengthType.ACTIVE -> LengthType.ACTIVE
        FitLengthType.IDLE -> LengthType.IDLE
        FitLengthType.INVALID -> LengthType.INVALID
    }
}

