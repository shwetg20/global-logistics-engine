package com.logistics.logistics_service.controller;

import java.time.Instant;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.logistics_service.dto.DriverLocationEvent;
import com.logistics.logistics_service.dto.DriverPingRequest;
import com.logistics.logistics_service.kafka.DriverLocationProducer;

@RestController
@RequestMapping("/api")
public class DriverPingController {

    private final DriverLocationProducer producer;

    public DriverPingController(DriverLocationProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/ping")
    public ResponseEntity<Void> ping(@RequestBody DriverPingRequest request) {

        // Debug logging to confirm request is received
        System.out.println("Received ping for driverId=" + request.getDriverId() +
                ", lat=" + request.getLatitude() + ", lon=" + request.getLongitude());

        DriverLocationEvent event = new DriverLocationEvent();
        event.driverId = request.getDriverId();
        event.latitude = request.getLatitude();
        event.longitude = request.getLongitude();
        event.timestamp = Instant.now();

        producer.send(event);

        return ResponseEntity.accepted().build();
    }
}
