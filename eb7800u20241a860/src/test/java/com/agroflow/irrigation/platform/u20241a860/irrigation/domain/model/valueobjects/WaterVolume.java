package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Immutable water volume; no unit conversion is performed. */
public record WaterVolume(BigDecimal amount, String unit) {
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public WaterVolume {
        if (amount == null || amount.signum() < 0 || amount.compareTo(MAX_AMOUNT) > 0
                || amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Invalid water amount");
        }
        if (!"M3".equals(unit) && !"L".equals(unit)) {
            throw new IllegalArgumentException("Invalid water unit");
        }
        amount = amount.setScale(2, RoundingMode.UNNECESSARY);
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public WaterVolume subtract(WaterVolume other) {
        if (other == null || !unit.equals(other.unit())) {
            throw new IllegalArgumentException("Water units do not match");
        }
        if (amount.compareTo(other.amount()) < 0) {
            throw new IllegalArgumentException("Insufficient water volume");
        }
        return new WaterVolume(amount.subtract(other.amount()), unit);
    }
}
