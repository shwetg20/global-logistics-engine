package com.logistics.logistics_service.dto;

import java.time.Instant;

public class DriverLocationEvent {
    public Long driverId;
    public double latitude;
    public double longitude;
    public Instant timestamp;
}
