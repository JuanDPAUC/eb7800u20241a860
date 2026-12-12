package com.agroflow.irrigation.platform.u20241a860.irrigation.application.internal;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.ApplicationError;
import java.util.Optional;

public final class SupplyOrderRules {
    private SupplyOrderRules() {
    }

    public static Optional<ApplicationError> validate(WaterStation station, WaterVolume requestedVolume) {
        if (!station.isEligibleForSupply()) {
            return Optional.of(new ApplicationError("STATION_UNAVAILABLE", "Water station is unavailable."));
        }
        if (!station.getAvailableVolume().unit().equals(requestedVolume.unit())) {
            return Optional.of(new ApplicationError("UNIT_MISMATCH", "Water volume units do not match."));
        }
        if (station.getAvailableVolume().amount().compareTo(requestedVolume.amount()) < 0) {
            return Optional.of(new ApplicationError("INSUFFICIENT_VOLUME", "Insufficient available water volume."));
        }
        return Optional.empty();
    }
}
