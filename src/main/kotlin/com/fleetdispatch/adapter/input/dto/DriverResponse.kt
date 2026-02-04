package com.fleetdispatch.adapter.input.dto

import com.fleetdispatch.domain.model.Driver
import com.fleetdispatch.domain.model.SubscriptionTier
import com.fleetdispatch.domain.model.Trip

data class DriverResponse(
    val id: Long,
    val name: String,
    val email: String,
    val subscription: SubscriptionTier,
    val trips: List<TripResponse>
) {
    companion object {
        fun fromDomain(driver: Driver, trips: List<Trip>): DriverResponse {
            return DriverResponse(
                id = driver.id,
                name = driver.name,
                email = driver.email,
                subscription = driver.subscription,
                trips = trips.map { TripResponse.fromDomain(it) }
            )
        }
    }
}
