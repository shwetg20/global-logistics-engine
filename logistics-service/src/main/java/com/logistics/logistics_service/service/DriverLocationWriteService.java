package com.logistics.logistics_service.service;

import java.sql.Timestamp;
import java.util.List;

import org.locationtech.jts.geom.GeometryFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.logistics.logistics_service.dto.DriverLocationEvent;

import jakarta.transaction.Transactional;

@Service
public class DriverLocationWriteService {

    private final JdbcTemplate jdbcTemplate;
    private final GeometryFactory geometryFactory;

    public DriverLocationWriteService(
            JdbcTemplate jdbcTemplate,
            GeometryFactory geometryFactory) {
        this.jdbcTemplate = jdbcTemplate;
        this.geometryFactory = geometryFactory;
    }

    @Transactional
    public void upsertBatch(List<DriverLocationEvent> events) {

        String sql = """
                    INSERT INTO driver_locations (driver_id, location, updated_at)
                    VALUES (?, ST_SRID(POINT(?, ?), 4326), ?)
                    ON DUPLICATE KEY UPDATE
                      location = VALUES(location),
                      updated_at = VALUES(updated_at)
                """;

        jdbcTemplate.batchUpdate(sql, events, 500,
                (ps, event) -> {
                    ps.setLong(1, event.driverId);
                    ps.setDouble(2, event.longitude);
                    ps.setDouble(3, event.latitude);
                    ps.setTimestamp(4, Timestamp.from(event.timestamp));
                });
    }
}
