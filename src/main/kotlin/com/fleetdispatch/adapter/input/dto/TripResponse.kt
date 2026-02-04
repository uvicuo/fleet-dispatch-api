package com.fleetdispatch.adapter.input.dto

import com.fleetdispatch.domain.model.Trip
import com.fleetdispatch.domain.model.TripStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class TripResponse(
    val id: Long,
    val pickupLocation: String,
    val deliveryLocation: String,
    val rate: BigDecimal,
    val status: TripStatus,
    val completedAt: LocalDateTime?
) {
    companion object {
        fun fromDomain(trip: Trip): TripResponse {
            return TripResponse(
                id = trip.id,
                pickupLocation = trip.pickupLocation,
                deliveryLocation = trip.deliveryLocation,
                rate = trip.rate,
                status = trip.status,
                completedAt = trip.completedAt
            )
        }
    }
}
