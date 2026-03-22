package com.locauto.catalog.service;

import com.locauto.catalog.dto.CatalogHighlightsDto;
import com.locauto.catalog.dto.VehicleDto;

import java.util.List;

public interface CatalogService {
    List<VehicleDto> findVehicles(String city, String category, Boolean featured);

    VehicleDto findVehicleByCode(String code);

    CatalogHighlightsDto getHighlights();
}
