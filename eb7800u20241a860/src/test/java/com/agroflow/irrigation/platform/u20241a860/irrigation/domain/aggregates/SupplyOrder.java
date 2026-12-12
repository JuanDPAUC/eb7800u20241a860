package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");
    private static final String FARM_CODE_PATTERN = "[A-Z]{3}\\d{3}";

    private Long id;
    private final Long stationId;
    private final String farmCode;
    private final WaterVolume requestedVolume;
    private final OrderStatus orderStatus;
    private final LocalDateTime requestedAt;

    private SupplyOrder(
            Long id,
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("Order id must be positive");
        }
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("Station id must be positive");
        }
        if (farmCode == null || !farmCode.matches(FARM_CODE_PATTERN)) {
            throw new IllegalArgumentException("Farm code must contain three uppercase letters and three digits");
        }
        if (requestedVolume == null || !requestedVolume.isPositive()) {
            throw new IllegalArgumentException("Requested volume must be positive");
        }
        if (orderStatus == null) {
            throw new IllegalArgumentException("Order status is required");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested time must not be in the future");
        }

        this.id = id;
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }

    public static SupplyOrder create(
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            LocalDateTime requestedAt) {
        return new SupplyOrder(
                null,
                stationId,
                farmCode,
                requestedVolume,
                OrderStatus.PENDING,
                requestedAt);
    }

    public static SupplyOrder reconstitute(
            Long id,
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt) {
        return new SupplyOrder(id, stationId, farmCode, requestedVolume, orderStatus, requestedAt);
    }

    public void assignGeneratedId(Long generatedId) {
        if (id != null) {
            throw new IllegalStateException("Order id has already been assigned");
        }
        if (generatedId == null || generatedId <= 0) {
            throw new IllegalArgumentException("Generated order id must be positive");
        }

        id = generatedId;
        registerDomainEvent(new SupplyOrderCreatedEvent(
                stationId,
                id,
                requestedVolume,
                requestedAt));
    }

    public Long getId() {
        return id;
    }

    public Long getStationId() {
        return stationId;
    }

    public String getFarmCode() {
        return farmCode;
    }

    public WaterVolume getRequestedVolume() {
        return requestedVolume;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }
}
