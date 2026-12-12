package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.WaterStation;

public record VersionedWaterStation(WaterStation station, Long version) {
    public VersionedWaterStation {
        if (station == null) {
            throw new IllegalArgumentException("Water station is required");
        }
        if (version != null && version < 0) {
            throw new IllegalArgumentException("Persistence version cannot be negative");
        }
    }
}
