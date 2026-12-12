package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.assemblers.SupplyOrderPersistenceAssembler;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderPersistenceRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class SupplyOrderRepositoryImpl implements SupplyOrderRepository {
    private final SupplyOrderPersistenceRepository persistenceRepository;
    private final SupplyOrderPersistenceAssembler assembler;

    public SupplyOrderRepositoryImpl(
            SupplyOrderPersistenceRepository persistenceRepository,
            SupplyOrderPersistenceAssembler assembler) {
        this.persistenceRepository = persistenceRepository;
        this.assembler = assembler;
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public SupplyOrder save(SupplyOrder supplyOrder) {
        SupplyOrder savedOrder = assembler.toDomain(
                persistenceRepository.saveAndFlush(assembler.toEntity(supplyOrder)));
        if (supplyOrder.getId() == null) {
            supplyOrder.assignGeneratedId(savedOrder.getId());
            return supplyOrder;
        }
        return savedOrder;
    }
}
