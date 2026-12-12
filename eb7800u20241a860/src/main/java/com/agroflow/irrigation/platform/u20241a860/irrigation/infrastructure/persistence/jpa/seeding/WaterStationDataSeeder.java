package com.agroflow.irrigation.platform.u20241a860.irrigation.infrastructure.persistence.jpa.seeding;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.WaterStationRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class WaterStationDataSeeder {
    private final WaterStationRepository repository;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seed() {
        if (repository.count() != 0) {
            return;
        }

        add("AF-310001", "ICA01", "75", "M3");
        add("AF-310002", "ICA02", "95000", "L");
        add("AF-310003", "ICA03", "0", "M3");
        add("AF-310004", "ICA04", "42.75", "M3");
    }

    private void add(String stationCode, String locationCode, String amount, String unit) {
        WaterStation station = WaterStation.create(
                stationCode,
                locationCode,
                new WaterVolume(new BigDecimal(amount), unit));
        repository.save(station, null);
    }
}
