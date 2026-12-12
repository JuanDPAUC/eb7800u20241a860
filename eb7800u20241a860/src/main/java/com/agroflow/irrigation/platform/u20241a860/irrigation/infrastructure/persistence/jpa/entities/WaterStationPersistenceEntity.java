package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u20241a860.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "water_station")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class WaterStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Setter
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableVolumeAmount;

    @Setter
    @Column(nullable = false, length = 2)
    private String availableVolumeUnit;

    @Setter
    private Long activeOrderId;

    @Version
    @Column(nullable = false)
    private Long version;

    public WaterStationPersistenceEntity(
            String stationCode,
            String locationCode,
            BigDecimal availableVolumeAmount,
            String availableVolumeUnit,
            Long activeOrderId) {
        this(null, stationCode, locationCode, availableVolumeAmount, availableVolumeUnit, activeOrderId, null);
    }

    public WaterStationPersistenceEntity(
            Long id,
            String stationCode,
            String locationCode,
            BigDecimal availableVolumeAmount,
            String availableVolumeUnit,
            Long activeOrderId,
            Long version) {
        setId(id);
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolumeAmount = availableVolumeAmount;
        this.availableVolumeUnit = availableVolumeUnit;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }
}
