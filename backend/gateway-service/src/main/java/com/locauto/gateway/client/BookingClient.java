package com.locauto.gateway.client;

import com.locauto.gateway.dto.BookingResponseDto;
import com.locauto.gateway.dto.CreateBookingDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "bookingClient", url = "${services.booking.url}")
public interface BookingClient {

    @GetMapping("/api/bookings")
    List<BookingResponseDto> bookings(@RequestParam("email") String email);

    @PostMapping("/api/bookings")
    BookingResponseDto create(@RequestBody CreateBookingDto request);
}
