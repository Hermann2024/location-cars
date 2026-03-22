package com.locauto.catalog.service;

import com.locauto.catalog.dto.CatalogHighlightsDto;
import com.locauto.catalog.dto.VehicleDto;
import com.locauto.catalog.entity.VehicleEntity;
import com.locauto.catalog.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CatalogServiceImpl implements CatalogService {

    private final VehicleRepository vehicleRepository;

    public CatalogServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public List<VehicleDto> findVehicles(String city, String category, Boolean featured) {
        return vehicleRepository.findAll().stream()
                .filter(vehicle -> city == null || vehicle.getCity().equalsIgnoreCase(city))
                .filter(vehicle -> category == null || vehicle.getCategory().equalsIgnoreCase(category))
                .filter(vehicle -> featured == null || vehicle.isFeatured() == featured)
                .map(this::toDto)
                .toList();
    }

    @Override
    public VehicleDto findVehicleByCode(String code) {
        return vehicleRepository.findByCodeIgnoreCase(code)
                .map(this::toDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable"));
    }

    @Override
    public CatalogHighlightsDto getHighlights() {
        List<VehicleEntity> vehicles = vehicleRepository.findAll();
        return new CatalogHighlightsDto(
                vehicles.stream().map(VehicleEntity::getCity).distinct().toList(),
                vehicles.stream().map(VehicleEntity::getCategory).distinct().toList(),
                vehicles.stream().collect(Collectors.groupingBy(VehicleEntity::getCategory, Collectors.counting()))
        );
    }

    private VehicleDto toDto(VehicleEntity vehicle) {
        return new VehicleDto(
                vehicle.getCode(),
                vehicle.getName(),
                vehicle.getCategory(),
                vehicle.getTagline(),
                vehicle.getCity(),
                vehicle.getPricePerDay(),
                vehicle.getRating(),
                vehicle.isFeatured(),
                vehicle.getImage(),
                Arrays.asList(vehicle.getFeatures().split("\\|"))
        );
    }
}
