package com.example.MultiServiceTicketBookingSystem.controller;

import com.example.MultiServiceTicketBookingSystem.model.Hotel;
import com.example.MultiServiceTicketBookingSystem.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @GetMapping
    public List<Hotel> getAllAvailableHotels() {
        return hotelService.getAvailableHotels();
    }
}
