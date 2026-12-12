package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.StationStatus;
import com.fasterxml.jackson.annotation.JsonInclude;

/** Water station response with calculated status and nullable active order id. */
@JsonInclude(JsonInclude.Include.ALWAYS)
public record WaterStationResource(
        Long id,
        String stationCode,
        String locationCode,
        WaterVolumeResource availableVolume,
        Long activeOrderId,
        StationStatus stationStatus) {
}
