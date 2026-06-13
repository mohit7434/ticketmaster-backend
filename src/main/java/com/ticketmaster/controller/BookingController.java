package com.ticketmaster.controller;

import com.ticketmaster.dto.BookingRequestDTO;
import com.ticketmaster.model.Booking;
import com.ticketmaster.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    /**
     * Endpoint: POST http://localhost:8080/api/bookings
     * Accepts a JSON request body matching our DTO format
     */
    @PostMapping
    public ResponseEntity<?> createBooking(@Valid @RequestBody BookingRequestDTO request) {
        try {
            // Execute the atomic booking logic brain
            Booking confirmation = bookingService.bookTickets(request);

            // If successful, return a HTTP 200 OK along with the receipt details
            return ResponseEntity.ok(confirmation);
        } catch (Exception e) {
            // If any check fails (insufficient balance or seats), return a bad request with the error message
            return ResponseEntity.badRequest().body("Transaction Aborted: " + e.getMessage());
        }
    }
}