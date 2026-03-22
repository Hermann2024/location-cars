package com.locauto.booking.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BookingResponseDto(
        String bookingId,
        String customerEmail,
        String vehicleCode,
        String vehicleName,
        LocalDate startDate,
        LocalDate endDate,
        BigDecimal totalPrice,
        String status
) {
}
