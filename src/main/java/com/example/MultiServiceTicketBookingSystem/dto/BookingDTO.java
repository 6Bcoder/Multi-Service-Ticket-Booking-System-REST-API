package com.example.MultiServiceTicketBookingSystem.dto;

import com.example.MultiServiceTicketBookingSystem.model.enums.ServiceType;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingDTO {
    private Long id;
    private Long userId;
    private ServiceType serviceType;
    private String serviceName;
    private LocalDate eventDate;
    private LocalDateTime bookingTime;
    private boolean cancelled;
}
