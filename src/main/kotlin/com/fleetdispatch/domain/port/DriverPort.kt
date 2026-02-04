package com.fleetdispatch.domain.port

import com.fleetdispatch.domain.model.Driver
import java.util.Optional

interface DriverPort {
    fun findById(id: Long): Optional<Driver>
    fun findAll(): List<Driver>
    fun save(driver: Driver): Driver
    fun existsById(id: Long): Boolean
}
