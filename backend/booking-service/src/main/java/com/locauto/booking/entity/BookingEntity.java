package com.locauto.booking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String bookingId;
    @Column(nullable = false)
    private String customerEmail;
    @Column(nullable = false)
    private String vehicleCode;
    @Column(nullable = false)
    private String vehicleName;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = false)
    private LocalDate endDate;
    @Column(nullable = false)
    private BigDecimal totalPrice;
    @Column(nullable = false)
    private String status;

    public BookingEntity() {
    }

    public BookingEntity(Long id, String bookingId, String customerEmail, String vehicleCode, String vehicleName, LocalDate startDate, LocalDate endDate, BigDecimal totalPrice, String status) {
        this.id = id;
        this.bookingId = bookingId;
        this.customerEmail = customerEmail;
        this.vehicleCode = vehicleCode;
        this.vehicleName = vehicleName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public String getBookingId() { return bookingId; }
    public String getCustomerEmail() { return customerEmail; }
    public String getVehicleCode() { return vehicleCode; }
    public String getVehicleName() { return vehicleName; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
}
