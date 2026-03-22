package com.locauto.gateway.controller;

import com.locauto.gateway.dto.AppBookingRequest;
import com.locauto.gateway.dto.BookingResponseDto;
import com.locauto.gateway.dto.HomeResponse;
import com.locauto.gateway.dto.LoginRequestDto;
import com.locauto.gateway.dto.LoginResponseDto;
import com.locauto.gateway.dto.VehicleDto;
import com.locauto.gateway.service.AppGatewayService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/app")
public class AppGatewayController {

    private final AppGatewayService appGatewayService;

    public AppGatewayController(AppGatewayService appGatewayService) {
        this.appGatewayService = appGatewayService;
    }

    @GetMapping("/home")
    public HomeResponse home() {
        return appGatewayService.getHome();
    }

    @GetMapping("/vehicles")
    public List<VehicleDto> vehicles(@RequestParam(required = false) String city,
                                     @RequestParam(required = false) String category,
                                     @RequestParam(required = false) Boolean featured) {
        return appGatewayService.getVehicles(city, category, featured);
    }

    @GetMapping("/vehicles/{code}")
    public VehicleDto vehicle(@PathVariable String code) {
        return appGatewayService.getVehicle(code);
    }

    @PostMapping("/auth/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto request) {
        return appGatewayService.login(request);
    }

    @GetMapping("/bookings")
    public List<BookingResponseDto> bookings(@RequestParam @Email String email) {
        return appGatewayService.getBookings(email);
    }

    @PostMapping("/bookings")
    public BookingResponseDto createBooking(@Valid @RequestBody AppBookingRequest request) {
        return appGatewayService.createBooking(request);
    }
}
