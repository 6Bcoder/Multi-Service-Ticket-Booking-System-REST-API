package com.example.MultiServiceTicketBookingSystem.controller;

import com.example.MultiServiceTicketBookingSystem.dto.BookingDTO;
import com.example.MultiServiceTicketBookingSystem.dto.BookingRequestDTO;
import com.example.MultiServiceTicketBookingSystem.model.Booking;
import com.example.MultiServiceTicketBookingSystem.model.User;
import com.example.MultiServiceTicketBookingSystem.service.BookingService;
import com.example.MultiServiceTicketBookingSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
@PreAuthorize("hasRole('USER')")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserService userService;


    @GetMapping("/bookings")
    public ResponseEntity<List<BookingDTO>> getUserBookings(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        List<Booking> bookings = bookingService.getBookingsByUser(user);
        List<BookingDTO> bookingDTOs = bookings.stream()
                .map(this::convertToBookingDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(bookingDTOs);
    }


    @PostMapping("/bookings")
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO, Authentication authentication) {
        try {
            String email = authentication.getName();
            User user = userService.findUserByEmail(email);

            Booking newBooking = bookingService.createBooking(
                    user.getId(),
                    bookingRequestDTO.getServiceType(),
                    bookingRequestDTO.getServiceId(),
                    bookingRequestDTO.getEventDate()
            );


            BookingDTO newBookingDTO = convertToBookingDTO(newBooking);
            return ResponseEntity.status(HttpStatus.CREATED).body(newBookingDTO);
        } catch (IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/bookings/cancel/{id}")
    public ResponseEntity<BookingDTO> cancelBooking(@PathVariable Long id, Authentication authentication) {
        try {
            String email = authentication.getName();
            bookingService.cancelBookingForUser(id, email);
            Booking cancelledBooking = bookingService.findById(id);

            BookingDTO bookingDTO = convertToBookingDTO(cancelledBooking);
            return ResponseEntity.ok(bookingDTO);
        } catch (SecurityException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.getMessage());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    private BookingDTO convertToBookingDTO(Booking booking) {
        BookingDTO bookingDTO = new BookingDTO();
        bookingDTO.setId(booking.getId());
        bookingDTO.setUserId(booking.getUser().getId());
        bookingDTO.setServiceType(booking.getServiceType());
        bookingDTO.setServiceName(booking.getServiceName());
        bookingDTO.setEventDate(booking.getEventDate());
        bookingDTO.setBookingTime(booking.getBookingTime());
        bookingDTO.setCancelled(booking.isCancelled());
        return bookingDTO;
    }
}
