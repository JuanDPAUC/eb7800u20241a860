package com.agroflow.irrigation.platform.u20241a860.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u20241a860.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u20241a860.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u20241a860.irrigation.application.internal.SupplyOrderRules;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.Result;
import com.agroflow.irrigation.platform.u20241a860.shared.infrastructure.events.DomainEventPublisher;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {
    private static final DateTimeFormatter REQUESTED_AT_FORMAT = DateTimeFormatter
            .ofPattern("uuuu-MM-dd HH:mm:ss", Locale.ROOT)
            .withResolverStyle(ResolverStyle.STRICT);

    private final SupplyOrderRepository supplyOrderRepository;
    private final WaterStationRepository waterStationRepository;
    private final DomainEventPublisher domainEventPublisher;

    public SupplyOrderCommandServiceImpl(
            SupplyOrderRepository supplyOrderRepository,
            WaterStationRepository waterStationRepository,
            DomainEventPublisher domainEventPublisher) {
        this.supplyOrderRepository = supplyOrderRepository;
        this.waterStationRepository = waterStationRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    @Transactional
    public Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command) {
        if (command == null) {
            return Result.failure(ApplicationError.validationError("SupplyOrder", "Request is required."));
        }

        final SupplyOrder supplyOrder;
        try {
            WaterVolume requestedVolume = new WaterVolume(command.amount(), command.unit());
            if (command.requestedAt() == null) {
                throw new IllegalArgumentException("Requested time is required");
            }
            LocalDateTime requestedAt = LocalDateTime.parse(command.requestedAt(), REQUESTED_AT_FORMAT);
            supplyOrder = SupplyOrder.create(
                    command.stationId(),
                    command.farmCode(),
                    requestedVolume,
                    requestedAt);
        } catch (IllegalArgumentException | DateTimeParseException exception) {
            return Result.failure(ApplicationError.validationError("SupplyOrder", exception.getMessage()));
        }

        var station = waterStationRepository.findById(supplyOrder.getStationId());
        if (station.isEmpty()) {
            return Result.failure(ApplicationError.notFound(
                    "station",
                    supplyOrder.getStationId().toString()));
        }

        var validationError = SupplyOrderRules.validate(
                station.get().station(),
                supplyOrder.getRequestedVolume());
        if (validationError.isPresent()) {
            return Result.failure(validationError.get());
        }

        SupplyOrder savedOrder = supplyOrderRepository.save(supplyOrder);
        savedOrder.registerCreatedEvent();
        domainEventPublisher.publishAndClearEvents(savedOrder);
        return Result.success(savedOrder);
    }
}
