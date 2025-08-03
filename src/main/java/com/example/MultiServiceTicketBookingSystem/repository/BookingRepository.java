package com.example.MultiServiceTicketBookingSystem.repository;

import com.example.MultiServiceTicketBookingSystem.model.Booking;
import com.example.MultiServiceTicketBookingSystem.model.User;
import com.example.MultiServiceTicketBookingSystem.model.enums.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    long countByServiceType(ServiceType serviceType);
    List<Booking> findByUser(User user);
}
