package com.example.MultiServiceTicketBookingSystem.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private String token;
    private Long userId;
    private String email;
    private String role;
}
