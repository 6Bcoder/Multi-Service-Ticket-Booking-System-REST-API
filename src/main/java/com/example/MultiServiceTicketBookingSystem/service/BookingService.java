package com.example.MultiServiceTicketBookingSystem.service;

import com.example.MultiServiceTicketBookingSystem.dto.BookingSummaryDTO;
import com.example.MultiServiceTicketBookingSystem.exception.ResourceNotFoundException;
import com.example.MultiServiceTicketBookingSystem.model.Booking;
import com.example.MultiServiceTicketBookingSystem.model.User;
import com.example.MultiServiceTicketBookingSystem.model.enums.ServiceType;
import com.example.MultiServiceTicketBookingSystem.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TrainRepository trainRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private HotelRepository hotelRepository;

    public long countBookings() {
        return bookingRepository.count();
    }

    public BookingSummaryDTO getBookingSummary() {
        long trainCount = bookingRepository.countByServiceType(ServiceType.TRAIN);
        long movieCount = bookingRepository.countByServiceType(ServiceType.MOVIE);
        long hotelCount = bookingRepository.countByServiceType(ServiceType.HOTEL);
        return new BookingSummaryDTO(trainCount, movieCount, hotelCount);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking cancelBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        booking.setCancelled(true);
        return bookingRepository.save(booking);
    }

    public Booking findById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
    }

    public Booking createBooking(Long userId, ServiceType serviceType, Long serviceId, LocalDate eventDate) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setServiceType(serviceType);
        booking.setEventDate(eventDate);
        booking.setBookingTime(LocalDateTime.now());

        switch (serviceType) {
            case TRAIN:
                trainRepository.findById(serviceId)
                        .ifPresentOrElse(booking::setTrain,
                                () -> { throw new ResourceNotFoundException("Train not found with id: " + serviceId); });
                break;
            case MOVIE:
                movieRepository.findById(serviceId)
                        .ifPresentOrElse(booking::setMovie,
                                () -> { throw new ResourceNotFoundException("Movie not found with id: " + serviceId); });
                break;
            case HOTEL:
                hotelRepository.findById(serviceId)
                        .ifPresentOrElse(booking::setHotel,
                                () -> { throw new ResourceNotFoundException("Hotel not found with id: " + serviceId); });
                break;
        }

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(User user) {
        return bookingRepository.findByUser(user);
    }

    public void cancelBookingForUser(Long bookingId, String userEmail) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        if (!booking.getUser().getEmail().equals(userEmail)) {
            throw new SecurityException("User is not authorized to cancel this booking.");
        }

        if (booking.isCancelled()) {
            throw new IllegalStateException("Booking is already cancelled.");
        }

        booking.setCancelled(true);
        bookingRepository.save(booking);
    }
}
