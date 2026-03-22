package com.locauto.booking.service;

import com.locauto.booking.dto.BookingResponseDto;
import com.locauto.booking.dto.CreateBookingRequest;

import java.util.List;

public interface BookingService {
    List<BookingResponseDto> findBookings(String email);

    BookingResponseDto createBooking(CreateBookingRequest request);
}
