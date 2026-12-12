package com.fueltrack.supply.platform.u20241d483.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Immutable, normalized fuel volume without unit conversion. */
public record FuelVolume(BigDecimal amount, String unit) {
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public FuelVolume {
        if (amount == null || amount.signum() < 0 || amount.compareTo(MAX_AMOUNT) > 0
                || amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Invalid fuel amount");
        }
        if (!"L".equals(unit) && !"M3".equals(unit)) {
            throw new IllegalArgumentException("Invalid fuel unit");
        }
        // Canonical scale makes the generated record equals/hashCode consistent.
        amount = amount.setScale(2, RoundingMode.UNNECESSARY);
    }

    /** Returns a new volume after subtracting the requested volume. */
    public FuelVolume subtract(FuelVolume other) {
        if (other == null || !unit.equals(other.unit())) {
            throw new IllegalArgumentException("Fuel units do not match");
        }
        if (amount.compareTo(other.amount()) < 0) {
            throw new IllegalArgumentException("Insufficient fuel volume");
        }
        return new FuelVolume(amount.subtract(other.amount()), unit);
    }
}
