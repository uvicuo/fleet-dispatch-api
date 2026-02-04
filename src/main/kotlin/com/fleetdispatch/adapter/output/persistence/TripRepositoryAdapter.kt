package com.fleetdispatch.adapter.output.persistence

import com.fleetdispatch.domain.model.Trip
import com.fleetdispatch.domain.model.TripStatus
import com.fleetdispatch.domain.port.TripPort
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime
import java.util.Optional

interface TripJpaRepository : JpaRepository<Trip, Long> {
    fun findByDriverId(driverId: Long): List<Trip>
    fun findByStatus(status: TripStatus): List<Trip>

    @Query("SELECT COUNT(t) FROM Trip t WHERE t.driverId = :driverId AND t.createdAt >= :since")
    fun countByDriverIdAndCreatedAtAfter(
        @Param("driverId") driverId: Long,
        @Param("since") since: LocalDateTime
    ): Long
}

@Repository
class TripRepositoryAdapter(
    private val jpaRepository: TripJpaRepository
) : TripPort {

    override fun findById(id: Long): Optional<Trip> {
        return jpaRepository.findById(id)
    }

    override fun findByDriverId(driverId: Long): List<Trip> {
        return jpaRepository.findByDriverId(driverId)
    }

    override fun findByStatus(status: TripStatus): List<Trip> {
        return jpaRepository.findByStatus(status)
    }

    override fun countByDriverIdAndCreatedAtAfter(driverId: Long, since: LocalDateTime): Long {
        return jpaRepository.countByDriverIdAndCreatedAtAfter(driverId, since)
    }

    override fun save(trip: Trip): Trip {
        return jpaRepository.save(trip)
    }

    override fun findAll(): List<Trip> {
        return jpaRepository.findAll()
    }
}
