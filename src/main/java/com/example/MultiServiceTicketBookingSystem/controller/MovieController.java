package com.example.MultiServiceTicketBookingSystem.controller;

import com.example.MultiServiceTicketBookingSystem.model.Movie;
import com.example.MultiServiceTicketBookingSystem.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/services/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public List<Movie> getAllAvailableMovies() {
        return movieService.getAvailableMovies();
    }
}
