package com.agroflow.irrigation.platform.u20241a860.irrigation.application.commands;

import java.math.BigDecimal;

/** Input for registering a supply order. */
public record CreateSupplyOrderCommand(
        Long stationId,
        String farmCode,
        BigDecimal amount,
        String unit,
        String requestedAt) {
}
