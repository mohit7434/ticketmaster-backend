package com.ticketmaster.service;

import com.ticketmaster.dto.BookingRequestDTO;
import com.ticketmaster.model.Booking;
import com.ticketmaster.model.ConcertEvent;
import com.ticketmaster.model.User;
import com.ticketmaster.repository.BookingRepository;
import com.ticketmaster.repository.ConcertEventRepository;
import com.ticketmaster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class BookingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ConcertEventRepository eventRepository;

    @Autowired
    private BookingRepository bookingRepository;

    /**
     * 🛡️ @Transactional creates an all-or-nothing execution boundary.
     * If any validation fails or a database conflict occurs halfway through,
     * the entire operation automatically rolls back as if it never happened!
     */
    @Transactional
    public Booking bookTickets(BookingRequestDTO request) {

        // 1. Fetch the User profile
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getUserId()));

        // 2. Fetch the Concert details
        ConcertEvent event = eventRepository.findByIdWithPessimisticLock(request.getEventId())
                .orElseThrow(() -> new RuntimeException("Concert event not found with ID: " + request.getEventId()));

        // 3. Concurrency Check: Are there enough available seats left?
        if (event.getAvailableSeats() < request.getSeatCount()) {
            throw new RuntimeException("Booking failed: Not enough seats available!");
        }

        // 4. Calculate total cost using precise BigDecimal arithmetic
        BigDecimal totalCost = event.getTicketPrice().multiply(BigDecimal.valueOf(request.getSeatCount()));

        // 5. Financial Check: Does the user have enough wallet balance?
        if (user.getBalance().compareTo(totalCost) < 0) {
            throw new RuntimeException("Booking failed: Insufficient wallet balance!");
        }

        // 6. Mutate data states safely inside RAM
        user.setBalance(user.getBalance().subtract(totalCost));
        event.setAvailableSeats(event.getAvailableSeats() - request.getSeatCount());

        // 7. Save modifications back to database tracks (This fires the version checked updates)
        userRepository.save(user);
        eventRepository.save(event);

        // 8. Generate and save the final relational receipt row
        Booking receipt = new Booking(user, event, request.getSeatCount(), totalCost);
        return bookingRepository.save(receipt);
    }
}