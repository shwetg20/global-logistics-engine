package com.logistics.logistics_service.kafka;

import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.logistics.logistics_service.dto.DriverLocationEvent;
import com.logistics.logistics_service.service.DriverLocationWriteService;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;

@Component
public class DriverLocationConsumer {
    private final DriverLocationWriteService writeService;
    private final Timer batchTimer;

    public DriverLocationConsumer(DriverLocationWriteService writeService, MeterRegistry registry) {
        this.writeService = writeService;
        this.batchTimer = Timer.builder("driver_location_batch_write_seconds")
                .description("Time spent writing driver location batches")
                .publishPercentiles(0.95, 0.99)
                .register(registry);
    }

    @KafkaListener(topics = "driver-locations", containerFactory = "batchKafkaListenerFactory")
    public void consume(List<DriverLocationEvent> events) {
        writeService.upsertBatch(events);
    }

}
