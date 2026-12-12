package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.events;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import java.time.LocalDateTime;

public record SupplyOrderCreatedEvent(
        Long stationId,
        Long orderId,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt) {
    public SupplyOrderCreatedEvent {
        if (stationId == null || stationId <= 0 || orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Station and order ids must be positive");
        }
        if (requestedVolume == null || !requestedVolume.isPositive()) {
            throw new IllegalArgumentException("Requested volume must be positive");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested time is required");
        }
    }
}
