package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.WaterVolumeResource;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class SupplyOrderResourceFromEntityAssembler {
    private static final DateTimeFormatter REQUESTED_AT_FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss", Locale.ROOT);

    private SupplyOrderResourceFromEntityAssembler() {}

    public static SupplyOrderResource toResource(SupplyOrder order) {
        var volume = order.getRequestedVolume();
        return new SupplyOrderResource(
                order.getId(),
                order.getStationId(),
                order.getFarmCode(),
                new WaterVolumeResource(volume.amount(), volume.unit()),
                order.getOrderStatus(),
                order.getRequestedAt().format(REQUESTED_AT_FORMAT));
    }
}
