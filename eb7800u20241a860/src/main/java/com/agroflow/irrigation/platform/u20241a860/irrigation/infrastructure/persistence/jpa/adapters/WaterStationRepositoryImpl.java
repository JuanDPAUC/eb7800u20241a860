package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.VersionedWaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.assemblers.WaterStationPersistenceAssembler;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class WaterStationRepositoryImpl implements WaterStationRepository {
    private final WaterStationPersistenceRepository persistenceRepository;
    private final WaterStationPersistenceAssembler assembler;

    public WaterStationRepositoryImpl(
            WaterStationPersistenceRepository persistenceRepository,
            WaterStationPersistenceAssembler assembler) {
        this.persistenceRepository = persistenceRepository;
        this.assembler = assembler;
    }

    @Override
    public List<WaterStation> findAll() {
        return persistenceRepository.findAll().stream()
                .map(assembler::toDomain)
                .toList();
    }

    @Override
    public long count() {
        return persistenceRepository.count();
    }

    @Override
    public Optional<VersionedWaterStation> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(assembler::toVersionedDomain);
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public VersionedWaterStation save(WaterStation station, Long expectedVersion) {
        if (station.getId() == null && expectedVersion != null) {
            throw new IllegalArgumentException("New stations cannot have a persistence version");
        }
        if (station.getId() != null && expectedVersion == null) {
            throw new IllegalArgumentException("Existing stations require their original persistence version");
        }

        WaterStationPersistenceEntity entity = assembler.toEntity(station, expectedVersion);
        return assembler.toVersionedDomain(persistenceRepository.saveAndFlush(entity));
    }
}
