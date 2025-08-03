package com.example.MultiServiceTicketBookingSystem.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "trains")
@Data
public class Train {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String source;
    private String destination;
    private String departureTime;
    private double price;
}
