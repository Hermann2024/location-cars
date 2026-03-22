package com.locauto.booking.service;

import com.locauto.booking.dto.BookingResponseDto;
import com.locauto.booking.dto.CreateBookingRequest;
import com.locauto.booking.entity.BookingEntity;
import com.locauto.booking.repository.BookingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<BookingResponseDto> findBookings(String email) {
        return bookingRepository.findAll().stream()
                .filter(booking -> email == null || booking.getCustomerEmail().equalsIgnoreCase(email))
                .map(this::toDto)
                .toList();
    }

    @Override
    public BookingResponseDto createBooking(CreateBookingRequest request) {
        long days = ChronoUnit.DAYS.between(request.startDate(), request.endDate());
        if (days <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Les dates de reservation sont invalides");
        }

        BookingEntity booking = new BookingEntity(
                null,
                "BK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
                request.customerEmail(),
                request.vehicleCode(),
                request.vehicleName(),
                request.startDate(),
                request.endDate(),
                request.dailyPrice().multiply(BigDecimal.valueOf(days)).setScale(2, RoundingMode.HALF_UP),
                "CONFIRMED"
        );
        return toDto(bookingRepository.save(booking));
    }

    private BookingResponseDto toDto(BookingEntity booking) {
        return new BookingResponseDto(
                booking.getBookingId(),
                booking.getCustomerEmail(),
                booking.getVehicleCode(),
                booking.getVehicleName(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus()
        );
    }
}
