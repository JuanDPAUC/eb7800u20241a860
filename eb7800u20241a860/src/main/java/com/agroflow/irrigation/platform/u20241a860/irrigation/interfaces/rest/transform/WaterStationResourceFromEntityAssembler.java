package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.WaterVolumeResource;

public final class WaterStationResourceFromEntityAssembler {
    private WaterStationResourceFromEntityAssembler() {}

    public static WaterStationResource toResource(WaterStation station) {
        WaterVolume volume = station.getAvailableVolume();
        return new WaterStationResource(
                station.getId(),
                station.getStationCode(),
                station.getLocationCode(),
                new WaterVolumeResource(volume.amount(), volume.unit()),
                station.getActiveOrderId(),
                station.getStationStatus());
    }
}
