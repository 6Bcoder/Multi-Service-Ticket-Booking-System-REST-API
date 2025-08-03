package com.example.MultiServiceTicketBookingSystem.model;

import com.example.MultiServiceTicketBookingSystem.model.enums.ServiceType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private ServiceType serviceType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "train_id")
    private Train train;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    private LocalDate eventDate;
    private LocalDateTime bookingTime;
    private boolean cancelled;

    @Transient
    public String getServiceName() {
        if (train != null) {
            return train.getName();
        } else if (movie != null) {
            return movie.getName();
        } else if (hotel != null) {
            return hotel.getName();
        }
        return "N/A";
    }
}
