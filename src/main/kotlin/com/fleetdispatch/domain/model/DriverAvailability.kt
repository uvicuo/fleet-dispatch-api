package com.fleetdispatch.domain.model

data class DriverAvailability(
    val driver: Driver,
    val monthlyTripCount: Long
) {
    fun canAcceptTrip(): Boolean {
        return driver.canAcceptTrip(monthlyTripCount)
    }

    val driverId: Long
        get() = driver.id

    val remainingTrips: Int
        get() = (driver.monthlyTripLimit - monthlyTripCount).coerceAtLeast(0).toInt()
}
