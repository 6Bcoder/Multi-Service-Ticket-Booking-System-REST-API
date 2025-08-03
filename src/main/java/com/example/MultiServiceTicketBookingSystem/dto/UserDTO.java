package com.example.MultiServiceTicketBookingSystem.dto;

import lombok.Data;
import com.example.MultiServiceTicketBookingSystem.model.enums.Role;

@Data
public class UserDTO {
    private Long id;
    private String fullName;
    private String email;
    private Role role;
}
