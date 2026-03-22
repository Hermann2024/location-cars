package com.locauto.gateway.service;

import com.locauto.gateway.client.AuthClient;
import com.locauto.gateway.client.BookingClient;
import com.locauto.gateway.client.CatalogClient;
import com.locauto.gateway.dto.AppBookingRequest;
import com.locauto.gateway.dto.BookingResponseDto;
import com.locauto.gateway.dto.CreateBookingDto;
import com.locauto.gateway.dto.HomeResponse;
import com.locauto.gateway.dto.LoginRequestDto;
import com.locauto.gateway.dto.LoginResponseDto;
import com.locauto.gateway.dto.StatDto;
import com.locauto.gateway.dto.VehicleDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppGatewayServiceImpl implements AppGatewayService {

    private final AuthClient authClient;
    private final CatalogClient catalogClient;
    private final BookingClient bookingClient;

    public AppGatewayServiceImpl(AuthClient authClient, CatalogClient catalogClient, BookingClient bookingClient) {
        this.authClient = authClient;
        this.catalogClient = catalogClient;
        this.bookingClient = bookingClient;
    }

    @Override
    public HomeResponse getHome() {
        return new HomeResponse(
                "La plateforme de location electrique pensee comme un produit digital premium.",
                List.of(
                        new StatDto("24/7", "Support concierge"),
                        new StatDto("120+", "Vehicules verifies"),
                        new StatDto("4.8/5", "Note moyenne"),
                        new StatDto("18 min", "Temps moyen de reservation")
                ),
                catalogClient.vehicles(null, null, true),
                catalogClient.highlights()
        );
    }

    @Override
    public List<VehicleDto> getVehicles(String city, String category, Boolean featured) {
        return catalogClient.vehicles(city, category, featured);
    }

    @Override
    public VehicleDto getVehicle(String code) {
        return catalogClient.vehicle(code);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        return authClient.login(request);
    }

    @Override
    public List<BookingResponseDto> getBookings(String email) {
        return bookingClient.bookings(email);
    }

    @Override
    public BookingResponseDto createBooking(AppBookingRequest request) {
        VehicleDto vehicle = catalogClient.vehicle(request.vehicleCode());
        return bookingClient.create(new CreateBookingDto(
                request.customerEmail(),
                vehicle.code(),
                vehicle.name(),
                request.startDate(),
                request.endDate(),
                vehicle.pricePerDay()
        ));
    }
}
