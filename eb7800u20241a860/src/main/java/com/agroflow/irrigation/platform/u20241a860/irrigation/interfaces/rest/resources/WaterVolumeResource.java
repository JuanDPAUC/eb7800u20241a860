package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

/** JSON representation of a water volume. */
public record WaterVolumeResource(
        @NotNull
        @DecimalMin("0.00")
        @DecimalMax("9999999999999.99")
        BigDecimal amount,
        @NotBlank @Pattern(regexp = "M3|L") String unit) {
}
