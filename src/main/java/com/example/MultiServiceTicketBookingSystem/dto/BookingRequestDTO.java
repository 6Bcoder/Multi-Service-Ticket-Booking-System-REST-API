package com.example.MultiServiceTicketBookingSystem.dto;

import com.example.MultiServiceTicketBookingSystem.model.enums.ServiceType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
public class BookingRequestDTO {
    @NotNull
    private ServiceType serviceType;

    @NotNull
    private Long serviceId;

    @NotNull
    @Future(message = "Event date must be in the future")
    private LocalDate eventDate;
}
