package com.locauto.gateway.dto;

import java.util.List;

public record HomeResponse(String headline, List<StatDto> stats, List<VehicleDto> featuredVehicles,
                           CatalogHighlightsDto highlights) {
}
