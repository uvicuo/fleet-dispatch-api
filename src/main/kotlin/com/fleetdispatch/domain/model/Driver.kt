package com.fleetdispatch.domain.model

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "drivers")
data class Driver(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    @Column(nullable = false, unique = true)
    val email: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val subscription: SubscriptionTier,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
) {
    fun canAcceptTrip(currentMonthlyTripCount: Long): Boolean {
        return subscription.isWithinLimit(currentMonthlyTripCount)
    }

    fun calculateTripFee(tripRate: BigDecimal): BigDecimal {
        return subscription.calculateFee(tripRate)
    }

    val monthlyTripLimit: Int
        get() = subscription.tripLimit
}
