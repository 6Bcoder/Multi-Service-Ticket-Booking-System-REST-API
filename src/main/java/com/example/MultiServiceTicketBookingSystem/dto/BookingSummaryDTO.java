package com.example.MultiServiceTicketBookingSystem.dto;

public class BookingSummaryDTO {

    private long trainBookings;
    private long movieBookings;
    private long hotelBookings;
    private long totalBookings;

    // Constructor
    public BookingSummaryDTO(long trainBookings, long movieBookings, long hotelBookings) {
        this.trainBookings = trainBookings;
        this.movieBookings = movieBookings;
        this.hotelBookings = hotelBookings;
        this.totalBookings = trainBookings + movieBookings + hotelBookings;
    }

    // Getters
    public long getTrainBookings() {
        return trainBookings;
    }

    public long getMovieBookings() {
        return movieBookings;
    }

    public long getHotelBookings() {
        return hotelBookings;
    }

    public long getTotalBookings() {
        return totalBookings;
    }
}
