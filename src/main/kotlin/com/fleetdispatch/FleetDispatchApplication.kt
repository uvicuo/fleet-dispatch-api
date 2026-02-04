package com.fleetdispatch

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FleetDispatchApplication

fun main(args: Array<String>) {
    runApplication<FleetDispatchApplication>(*args)
}
