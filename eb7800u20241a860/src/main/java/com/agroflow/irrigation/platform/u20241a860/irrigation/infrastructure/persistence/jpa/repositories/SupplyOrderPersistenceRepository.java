package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplyOrderPersistenceRepository
        extends JpaRepository<SupplyOrderPersistenceEntity, Long> {
}
