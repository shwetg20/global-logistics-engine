package com.logistics.logistics_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.logistics.logistics_service.dto.DriverLocationEvent;

@Component
public class DriverLocationProducer {
    private final KafkaTemplate<String, DriverLocationEvent> kafkaTemplate;

    public DriverLocationProducer(KafkaTemplate<String, DriverLocationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(DriverLocationEvent event) {
        kafkaTemplate.send(
                "driver-locations",
                event.driverId.toString(),
                event);
    }
}
