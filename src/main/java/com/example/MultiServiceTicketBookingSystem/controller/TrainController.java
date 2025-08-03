package com.example.MultiServiceTicketBookingSystem.controller;

import com.example.MultiServiceTicketBookingSystem.model.Train;
import com.example.MultiServiceTicketBookingSystem.service.TrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/services/trains")
public class TrainController {

    @Autowired
    private TrainService trainService;

    @GetMapping
    public List<Train> getAllAvailableTrains() {
        return trainService.getAvailableTrains();
    }
}
