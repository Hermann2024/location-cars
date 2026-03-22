package com.locauto.catalog.controller;

import com.locauto.catalog.dto.CatalogHighlightsDto;
import com.locauto.catalog.dto.VehicleDto;
import com.locauto.catalog.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/vehicles")
    public List<VehicleDto> list(@RequestParam(required = false) String city,
                                 @RequestParam(required = false) String category,
                                 @RequestParam(required = false) Boolean featured) {
        return catalogService.findVehicles(city, category, featured);
    }

    @GetMapping("/vehicles/{code}")
    public VehicleDto detail(@PathVariable String code) {
        return catalogService.findVehicleByCode(code);
    }

    @GetMapping("/highlights")
    public CatalogHighlightsDto highlights() {
        return catalogService.getHighlights();
    }
}
