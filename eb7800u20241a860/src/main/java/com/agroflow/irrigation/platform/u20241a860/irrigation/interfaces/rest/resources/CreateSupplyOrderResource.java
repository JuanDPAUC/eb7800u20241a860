package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/** Request body for registering a supply order. */
public record CreateSupplyOrderResource(
        @NotNull @Positive Long stationId,
        @NotBlank @Pattern(regexp = "[A-Z]{3}\\d{3}") String farmCode,
        @NotNull @Valid WaterVolumeResource requestedVolume,
        @NotBlank @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}") String requestedAt) {
}
