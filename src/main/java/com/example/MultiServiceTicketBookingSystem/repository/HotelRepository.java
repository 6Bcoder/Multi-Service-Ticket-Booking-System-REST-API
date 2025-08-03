package com.example.MultiServiceTicketBookingSystem.repository;

import com.example.MultiServiceTicketBookingSystem.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
