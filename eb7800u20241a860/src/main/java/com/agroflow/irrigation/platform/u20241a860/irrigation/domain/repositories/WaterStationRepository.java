package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.WaterStation;
import java.util.List;
import java.util.Optional;

public interface WaterStationRepository {
    List<WaterStation> findAll();

    long count();

    Optional<VersionedWaterStation> findById(Long id);

    VersionedWaterStation save(WaterStation station, Long expectedVersion);
}
