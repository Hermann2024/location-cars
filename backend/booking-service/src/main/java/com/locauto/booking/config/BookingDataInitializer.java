package com.locauto.booking.config;

import com.locauto.booking.entity.BookingEntity;
import com.locauto.booking.repository.BookingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class BookingDataInitializer {

    @Bean
    CommandLineRunner seedBookings(BookingRepository bookingRepository) {
        return args -> {
            if (bookingRepository.count() > 0) {
                return;
            }

            bookingRepository.save(new BookingEntity(null, "BK-1001", "lea@locauto.fr", "TES-M3", "Tesla Model 3",
                    LocalDate.now().plusDays(3), LocalDate.now().plusDays(7), new BigDecimal("356.00"), "CONFIRMED"));
        };
    }
}
