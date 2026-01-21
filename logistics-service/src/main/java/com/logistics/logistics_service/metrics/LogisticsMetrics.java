package com.logistics.logistics_service.metrics;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Component;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;

@Component
public class LogisticsMetrics {

    private final AtomicInteger unassignedOrders = new AtomicInteger();

    public LogisticsMetrics(MeterRegistry registry) {
        Gauge.builder(
                "logistics_unassigned_orders",
                unassignedOrders,
                AtomicInteger::get).register(registry);
    }

    public void setUnassignedOrders(int value) {
        unassignedOrders.set(value);
    }
}
