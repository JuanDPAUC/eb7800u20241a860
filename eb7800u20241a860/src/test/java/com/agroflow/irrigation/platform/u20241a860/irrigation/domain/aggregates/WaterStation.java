package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.StationStatus;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.shared.domain.model.aggregates.AbstractDomainAggregateRoot;

public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {
    private static final String STATION_CODE_PATTERN = "AF-?\\d{6}";

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;

    private WaterStation(
            Long id,
            String stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Long activeOrderId) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("Station id must be positive");
        }
        if (stationCode == null || !stationCode.matches(STATION_CODE_PATTERN)) {
            throw new IllegalArgumentException("Station code must contain AF and six digits");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code is required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("Available volume is required");
        }
        if (activeOrderId != null && activeOrderId <= 0) {
            throw new IllegalArgumentException("Active order id must be positive");
        }

        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
    }

    public static WaterStation create(
            String stationCode,
            String locationCode,
            WaterVolume availableVolume) {
        return new WaterStation(null, stationCode, locationCode, availableVolume, null);
    }

    public static WaterStation reconstitute(
            Long id,
            String stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Long activeOrderId) {
        if (id == null) {
            throw new IllegalArgumentException("Station id is required");
        }
        return new WaterStation(id, stationCode, locationCode, availableVolume, activeOrderId);
    }

    public StationStatus getStationStatus() {
        return availableVolume.isPositive() && activeOrderId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public void reserveSupply(Long orderId, WaterVolume requestedVolume) {
        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Order id must be positive");
        }
        if (requestedVolume == null || !requestedVolume.isPositive()) {
            throw new IllegalArgumentException("Requested volume must be positive");
        }
        if (!isEligibleForSupply()) {
            throw new IllegalStateException("Station is unavailable for supply");
        }

        availableVolume = availableVolume.subtract(requestedVolume);
        activeOrderId = orderId;
    }

    public Long getId() {
        return id;
    }

    public String getStationCode() {
        return stationCode;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public WaterVolume getAvailableVolume() {
        return availableVolume;
    }

    public Long getActiveOrderId() {
        return activeOrderId;
    }
}
