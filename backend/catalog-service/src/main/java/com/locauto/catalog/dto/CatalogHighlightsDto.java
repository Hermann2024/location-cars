package com.locauto.catalog.dto;

import java.util.List;
import java.util.Map;

public record CatalogHighlightsDto(List<String> cities, List<String> categories, Map<String, Long> categoryCounts) {
}
