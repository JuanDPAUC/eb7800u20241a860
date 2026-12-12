package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.VersionedWaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import org.springframework.stereotype.Component;

@Component
public class WaterStationPersistenceAssembler {

    public WaterStation toDomain(WaterStationPersistenceEntity entity) {
        return WaterStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new WaterVolume(entity.getAvailableVolumeAmount(), entity.getAvailableVolumeUnit()),
                entity.getActiveOrderId());
    }

    public VersionedWaterStation toVersionedDomain(WaterStationPersistenceEntity entity) {
        return new VersionedWaterStation(toDomain(entity), entity.getVersion());
    }

    public WaterStationPersistenceEntity toEntity(WaterStation station, Long version) {
        return new WaterStationPersistenceEntity(
                station.getId(),
                station.getStationCode(),
                station.getLocationCode(),
                station.getAvailableVolume().amount(),
                station.getAvailableVolume().unit(),
                station.getActiveOrderId(),
                version);
    }
}
