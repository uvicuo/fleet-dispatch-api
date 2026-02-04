package com.fleetdispatch.application.service

import com.fleetdispatch.domain.model.Driver
import com.fleetdispatch.domain.model.DriverAvailability
import com.fleetdispatch.domain.model.Trip
import com.fleetdispatch.domain.model.TripStatus
import com.fleetdispatch.domain.port.DriverPort
import com.fleetdispatch.domain.port.TripPort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.YearMonth

@Service
class DriverService(
    private val driverPort: DriverPort,
    private val tripPort: TripPort
) {

    fun findDriverById(driverId: Long): Driver {
        return driverPort.findById(driverId)
            .orElseThrow { NoSuchElementException("Driver not found with id: $driverId") }
    }

    fun findAllDrivers(): List<Driver> {
        return driverPort.findAll()
    }

    fun findDriverTrips(driverId: Long): List<Trip> {
        if (!driverPort.existsById(driverId)) {
            throw NoSuchElementException("Driver not found with id: $driverId")
        }
        return tripPort.findByDriverId(driverId)
    }

    fun countDriverTripsThisMonth(driverId: Long): Long {
        val startOfMonth = YearMonth.now().atDay(1).atStartOfDay()
        return tripPort.countByDriverIdAndCreatedAtAfter(driverId, startOfMonth)
    }

    fun getDriverAvailability(driverId: Long): DriverAvailability {
        val driver = findDriverById(driverId)
        val monthlyTripCount = countDriverTripsThisMonth(driverId)
        return DriverAvailability(driver, monthlyTripCount)
    }

    @Transactional
    fun acceptTrip(tripId: Long, driverId: Long): Trip {
        val trip = tripPort.findById(tripId)
            .orElseThrow { NoSuchElementException("Trip not found with id: $tripId") }

        val driverAvailability = getDriverAvailability(driverId)

        // All validation and state transition is now in the domain
        trip.assignTo(driverAvailability)

        return tripPort.save(trip)
    }

    @Transactional
    fun completeTrip(tripId: Long): Trip {
        val trip = tripPort.findById(tripId)
            .orElseThrow { NoSuchElementException("Trip not found with id: $tripId") }

        // Domain behavior - the trip handles its own completion
        trip.complete()

        return tripPort.save(trip)
    }

    @Transactional
    fun cancelTrip(tripId: Long): Trip {
        val trip = tripPort.findById(tripId)
            .orElseThrow { NoSuchElementException("Trip not found with id: $tripId") }

        // Domain behavior - the trip handles its own cancellation
        trip.cancel()

        return tripPort.save(trip)
    }

    fun findTripById(tripId: Long): Trip {
        return tripPort.findById(tripId)
            .orElseThrow { NoSuchElementException("Trip not found with id: $tripId") }
    }

    fun findAvailableTrips(): List<Trip> {
        return tripPort.findByStatus(TripStatus.AVAILABLE)
    }
}
