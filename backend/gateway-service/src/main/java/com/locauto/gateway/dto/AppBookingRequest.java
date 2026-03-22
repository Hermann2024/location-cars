package com.locauto.gateway.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AppBookingRequest(@Email String customerEmail, @NotBlank String vehicleCode,
                                @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
}
