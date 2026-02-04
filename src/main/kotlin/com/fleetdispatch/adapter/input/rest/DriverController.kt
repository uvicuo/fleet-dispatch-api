package com.fleetdispatch.adapter.input.rest

import com.fleetdispatch.adapter.input.dto.DriverResponse
import com.fleetdispatch.adapter.input.dto.TripResponse
import com.fleetdispatch.application.service.DriverService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = ["*"])
class DriverController(
    private val driverService: DriverService
) {

    @GetMapping("/drivers/{id}")
    fun getDriver(@PathVariable id: Long): ResponseEntity<DriverResponse> {
        return try {
            val driver = driverService.findDriverById(id)
            val trips = driverService.findDriverTrips(id)
            ResponseEntity.ok(DriverResponse.fromDomain(driver, trips))
        } catch (e: NoSuchElementException) {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping("/drivers/{id}/trips")
    fun getDriverTrips(@PathVariable id: Long): ResponseEntity<List<TripResponse>> {
        return try {
            val trips = driverService.findDriverTrips(id)
            ResponseEntity.ok(trips.map { TripResponse.fromDomain(it) })
        } catch (e: NoSuchElementException) {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping("/trips/{id}/accept")
    fun acceptTrip(
        @PathVariable id: Long,
        @RequestParam driverId: Long
    ): ResponseEntity<TripResponse> {
        return try {
            val trip = driverService.acceptTrip(id, driverId)
            ResponseEntity.ok(TripResponse.fromDomain(trip))
        } catch (e: NoSuchElementException) {
            ResponseEntity.notFound().build()
        } catch (e: IllegalStateException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping("/trips/available")
    fun getAvailableTrips(): ResponseEntity<List<TripResponse>> {
        val trips = driverService.findAvailableTrips()
        return ResponseEntity.ok(trips.map { TripResponse.fromDomain(it) })
    }
}
