package com.fleetdispatch.domain.port

import com.fleetdispatch.domain.model.Trip
import com.fleetdispatch.domain.model.TripStatus
import java.time.LocalDateTime
import java.util.Optional

interface TripPort {
    fun findById(id: Long): Optional<Trip>
    fun findByDriverId(driverId: Long): List<Trip>
    fun findByStatus(status: TripStatus): List<Trip>
    fun countByDriverIdAndCreatedAtAfter(driverId: Long, since: LocalDateTime): Long
    fun save(trip: Trip): Trip
    fun findAll(): List<Trip>
}
