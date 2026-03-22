package com.locauto.gateway.service;

import com.locauto.gateway.dto.AppBookingRequest;
import com.locauto.gateway.dto.BookingResponseDto;
import com.locauto.gateway.dto.HomeResponse;
import com.locauto.gateway.dto.LoginRequestDto;
import com.locauto.gateway.dto.LoginResponseDto;
import com.locauto.gateway.dto.VehicleDto;

import java.util.List;

public interface AppGatewayService {
    HomeResponse getHome();

    List<VehicleDto> getVehicles(String city, String category, Boolean featured);

    VehicleDto getVehicle(String code);

    LoginResponseDto login(LoginRequestDto request);

    List<BookingResponseDto> getBookings(String email);

    BookingResponseDto createBooking(AppBookingRequest request);
}
