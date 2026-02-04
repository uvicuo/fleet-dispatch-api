package com.fleetdispatch.domain.model

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "trips")
data class Trip(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "driver_id")
    var driverId: Long? = null,

    @Column(name = "pickup_location", nullable = false)
    val pickupLocation: String,

    @Column(name = "delivery_location", nullable = false)
    val deliveryLocation: String,

    @Column(nullable = false, precision = 10, scale = 2)
    val rate: BigDecimal,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: TripStatus = TripStatus.AVAILABLE,

    @Column(name = "completed_at")
    var completedAt: LocalDateTime? = null,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
) {
    val isAvailable: Boolean
        get() = status == TripStatus.AVAILABLE

    val isAssigned: Boolean
        get() = status == TripStatus.ASSIGNED

    val isCompleted: Boolean
        get() = status == TripStatus.COMPLETED

    fun assignTo(driverAvailability: DriverAvailability) {
        require(isAvailable) { "Trip is not available for assignment" }
        require(driverAvailability.canAcceptTrip()) { "Driver has reached their monthly trip limit" }
        driverId = driverAvailability.driverId
        status = TripStatus.ASSIGNED
    }

    fun complete() {
        require(isAssigned) { "Only assigned trips can be completed" }
        status = TripStatus.COMPLETED
        completedAt = LocalDateTime.now()
    }

    fun cancel() {
        require(!isCompleted) { "Completed trips cannot be cancelled" }
        driverId = null
        status = TripStatus.AVAILABLE
    }
}
