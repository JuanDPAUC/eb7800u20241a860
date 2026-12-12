package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u20241a860.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u20241a860.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.transform.SupplyOrderResourceFromEntityAssembler;
import com.agroflow.irrigation.platform.u20241a860.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/supply-orders")
@Tag(name = "Supply Orders")
public class SupplyOrdersController {
    private final SupplyOrderCommandService commandService;

    public SupplyOrdersController(SupplyOrderCommandService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    @Operation(
            summary = "Create a supply order",
            responses = {
                @ApiResponse(responseCode = "201", description = "Supply order created"),
                @ApiResponse(responseCode = "400", description = "Invalid request"),
                @ApiResponse(responseCode = "404", description = "Water station not found"),
                @ApiResponse(responseCode = "409", description = "Water station unavailable"),
                @ApiResponse(responseCode = "422", description = "Requested volume cannot be reserved")
            })
    public ResponseEntity<?> create(@Valid @RequestBody CreateSupplyOrderResource resource) {
        var command = new CreateSupplyOrderCommand(
                resource.stationId(),
                resource.farmCode(),
                resource.requestedVolume().amount(),
                resource.requestedVolume().unit(),
                resource.requestedAt());
        return ResponseEntityAssembler.toResponseEntityFromResult(
                commandService.handle(command),
                SupplyOrderResourceFromEntityAssembler::toResource,
                HttpStatus.CREATED);
    }
}
