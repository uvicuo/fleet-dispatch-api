package com.fleetdispatch.domain.model

import java.math.BigDecimal

enum class SubscriptionTier(
    val tripLimit: Int,
    val feePercentage: BigDecimal
) {
    BASIC(tripLimit = 5, feePercentage = BigDecimal("0.10")),
    PREMIUM(tripLimit = 20, feePercentage = BigDecimal("0.05"));

    fun isWithinLimit(currentTripCount: Long): Boolean {
        return currentTripCount <= tripLimit
    }

    fun calculateFee(amount: BigDecimal): BigDecimal {
        return amount.multiply(feePercentage)
    }
}
