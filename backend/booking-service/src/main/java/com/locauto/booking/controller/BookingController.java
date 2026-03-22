package com.locauto.booking.controller;

import com.locauto.booking.dto.BookingResponseDto;
import com.locauto.booking.dto.CreateBookingRequest;
import com.locauto.booking.service.BookingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<BookingResponseDto> list(@RequestParam(required = false) @Email String email) {
        return bookingService.findBookings(email);
    }

    @PostMapping
    public BookingResponseDto create(@Valid @RequestBody CreateBookingRequest request) {
        return bookingService.createBooking(request);
    }
}
