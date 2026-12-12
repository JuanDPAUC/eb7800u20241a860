package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.OrderStatus;

/** Supply order response without persistence audit fields. */
public record SupplyOrderResource(
        Long id,
        Long stationId,
        String farmCode,
        WaterVolumeResource requestedVolume,
        OrderStatus orderStatus,
        String requestedAt) {
}
