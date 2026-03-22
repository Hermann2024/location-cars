package com.locauto.catalog.dto;

import java.math.BigDecimal;
import java.util.List;

public record VehicleDto(String code, String name, String category, String tagline, String city, BigDecimal pricePerDay,
                         double rating, boolean featured, String image, List<String> features) {
}
