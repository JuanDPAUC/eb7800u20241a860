package com.agroflow.irrigation.platform.u20241a860.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u20241a860.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u20241a860.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.WaterStationRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WaterStationQueryServiceImpl implements WaterStationQueryService {
    private final WaterStationRepository waterStationRepository;

    public WaterStationQueryServiceImpl(WaterStationRepository waterStationRepository) {
        this.waterStationRepository = waterStationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<WaterStation> handle(GetAllWaterStationsQuery query) {
        return waterStationRepository.findAll();
    }
}
