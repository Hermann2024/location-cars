package com.locauto.gateway.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateBookingDto(String customerEmail, String vehicleCode, String vehicleName,
                               LocalDate startDate, LocalDate endDate, BigDecimal dailyPrice) {
}
