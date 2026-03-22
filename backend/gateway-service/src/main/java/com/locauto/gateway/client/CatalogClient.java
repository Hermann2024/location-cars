package com.locauto.gateway.client;

import com.locauto.gateway.dto.CatalogHighlightsDto;
import com.locauto.gateway.dto.VehicleDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "catalogClient", url = "${services.catalog.url}")
public interface CatalogClient {

    @GetMapping("/api/catalog/vehicles")
    List<VehicleDto> vehicles(@RequestParam(required = false) String city,
                              @RequestParam(required = false) String category,
                              @RequestParam(required = false) Boolean featured);

    @GetMapping("/api/catalog/vehicles/{code}")
    VehicleDto vehicle(@PathVariable("code") String code);

    @GetMapping("/api/catalog/highlights")
    CatalogHighlightsDto highlights();
}
