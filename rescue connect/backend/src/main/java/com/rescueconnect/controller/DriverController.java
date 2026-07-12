package com.rescueconnect.backend.controller;

import com.rescueconnect.backend.model.Driver;
import com.rescueconnect.backend.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@CrossOrigin(origins = "*")
public class DriverController {

    @Autowired
    private DriverService driverService;

    // ---------------------------
    // 1. Register a new driver
    // ---------------------------
    @PostMapping("/register")
    public Driver register(@RequestBody Driver driver) {
        return driverService.registerDriver(driver);
    }

    // ---------------------------
    // 2. Update driver location
    // ---------------------------
    @PostMapping("/update-location/{driverId}")
    public Driver updateLocation(@PathVariable Long driverId,
                                 @RequestParam Double latitude,
                                 @RequestParam Double longitude) {
        return driverService.updateDriverLocation(driverId, latitude, longitude);
    }

    // ---------------------------
    // 3. Get all available drivers
    // ---------------------------
    @GetMapping("/available")
    public List<Driver> getAvailableDrivers() {
        return driverService.getAvailableDrivers();
    }

    // ---------------------------
    // 4. Driver accepts ambulance request
    // ---------------------------
    @PostMapping("/accept/{driverId}")
    public String acceptRequest(@PathVariable Long driverId) {
        boolean accepted = driverService.acceptRequest(driverId);
        return accepted ? "Driver accepted the request" : "Unable to accept request";
    }

    // ---------------------------
    // 5. Driver denies ambulance request
    // ---------------------------
    @PostMapping("/deny/{driverId}")
    public String denyRequest(@PathVariable Long driverId) {
        boolean denied = driverService.denyRequest(driverId);
        return denied ? "Driver denied the request" : "Unable to deny request";
    }

    // ---------------------------
    // 6. Get driver by ID
    // ---------------------------
    @GetMapping("/{driverId}")
    public Driver getDriver(@PathVariable Long driverId) {
        return driverService.getDriver(driverId);
    }
}

