package com.fleetdispatch.adapter.output.persistence

import com.fleetdispatch.domain.model.Driver
import com.fleetdispatch.domain.port.DriverPort
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

interface DriverJpaRepository : JpaRepository<Driver, Long>

@Repository
class DriverRepositoryAdapter(
    private val jpaRepository: DriverJpaRepository
) : DriverPort {

    override fun findById(id: Long): Optional<Driver> {
        return jpaRepository.findById(id)
    }

    override fun findAll(): List<Driver> {
        return jpaRepository.findAll()
    }

    override fun save(driver: Driver): Driver {
        return jpaRepository.save(driver)
    }

    override fun existsById(id: Long): Boolean {
        return jpaRepository.existsById(id)
    }
}
