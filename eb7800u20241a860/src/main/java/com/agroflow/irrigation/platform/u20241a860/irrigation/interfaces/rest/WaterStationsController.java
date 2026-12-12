package com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u20241a860.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u20241a860.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u20241a860.irrigation.interfaces.rest.transform.WaterStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/water-stations")
@Tag(name = "Water Stations")
public class WaterStationsController {
    private final WaterStationQueryService queryService;

    public WaterStationsController(WaterStationQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping
    @Operation(
            summary = "Get all water stations",
            responses = @ApiResponse(responseCode = "200", description = "Water station list"))
    public ResponseEntity<List<WaterStationResource>> getAll() {
        var resources = queryService.handle(new GetAllWaterStationsQuery()).stream()
                .map(WaterStationResourceFromEntityAssembler::toResource)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
