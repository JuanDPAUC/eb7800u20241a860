package com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.SupplyOrder;

public interface SupplyOrderRepository {
    SupplyOrder save(SupplyOrder supplyOrder);
}
