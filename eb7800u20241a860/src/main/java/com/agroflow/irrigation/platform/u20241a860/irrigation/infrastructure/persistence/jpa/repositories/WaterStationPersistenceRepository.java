package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WaterStationPersistenceRepository
        extends JpaRepository<WaterStationPersistenceEntity, Long> {
}
