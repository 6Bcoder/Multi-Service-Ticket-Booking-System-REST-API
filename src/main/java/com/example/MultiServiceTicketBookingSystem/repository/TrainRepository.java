package com.example.MultiServiceTicketBookingSystem.repository;

import com.example.MultiServiceTicketBookingSystem.model.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainRepository extends JpaRepository<Train, Long> {
}
