package com.logistics.logistics_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.logistics_service.entity.DriverLocation;

public interface DriverLocationRepository extends JpaRepository<DriverLocation, Long> {

}
