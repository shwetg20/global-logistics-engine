package com.logistics.logistics_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DriverPingRequest {

    @JsonProperty("driverId")
    private Long driverId;

    @JsonProperty("latitude")
    private Double latitude;

    @JsonProperty("longitude")
    private Double longitude;

    // No-args constructor is required by Jackson
    public DriverPingRequest() {
    }

    // Getters and Setters
    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}
