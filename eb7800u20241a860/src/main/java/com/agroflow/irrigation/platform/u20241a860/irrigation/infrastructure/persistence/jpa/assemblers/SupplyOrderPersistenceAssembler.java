package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import org.springframework.stereotype.Component;

@Component
public class SupplyOrderPersistenceAssembler {

    public SupplyOrder toDomain(SupplyOrderPersistenceEntity entity) {
        return SupplyOrder.reconstitute(
                entity.getId(),
                entity.getStationId(),
                entity.getFarmCode(),
                new WaterVolume(entity.getRequestedVolumeAmount(), entity.getRequestedVolumeUnit()),
                entity.getOrderStatus(),
                entity.getRequestedAt());
    }

    public SupplyOrderPersistenceEntity toEntity(SupplyOrder supplyOrder) {
        SupplyOrderPersistenceEntity entity = new SupplyOrderPersistenceEntity(
                supplyOrder.getStationId(),
                supplyOrder.getFarmCode(),
                supplyOrder.getRequestedVolume().amount(),
                supplyOrder.getRequestedVolume().unit(),
                supplyOrder.getOrderStatus(),
                supplyOrder.getRequestedAt());
        entity.setId(supplyOrder.getId());
        return entity;
    }
}
