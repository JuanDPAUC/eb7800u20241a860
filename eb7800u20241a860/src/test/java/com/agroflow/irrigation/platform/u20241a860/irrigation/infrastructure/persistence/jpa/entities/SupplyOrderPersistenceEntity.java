package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u20241a860.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "supply_order")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String farmCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedVolumeAmount;

    @Column(nullable = false, length = 2)
    private String requestedVolumeUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;

    public SupplyOrderPersistenceEntity(
            Long stationId,
            String farmCode,
            BigDecimal requestedVolumeAmount,
            String requestedVolumeUnit,
            OrderStatus orderStatus,
            LocalDateTime requestedAt) {
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolumeAmount = requestedVolumeAmount;
        this.requestedVolumeUnit = requestedVolumeUnit;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }
}
