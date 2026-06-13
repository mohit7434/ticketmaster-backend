package com.ticketmaster;

import com.ticketmaster.dto.BookingRequestDTO;
import com.ticketmaster.model.ConcertEvent;
import com.ticketmaster.repository.ConcertEventRepository;
import com.ticketmaster.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class BookingConcurrencyTest {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private ConcertEventRepository eventRepository;

    @Test
    public void testHighConcurrencyTicketBooking() throws InterruptedException {
        // 🧪 The Setup: We have a seeded event (ID 1) with 50 available seats.
        Long eventId = 1L;
        Long userId = 1L; // Mohit has plenty of balance seeded
        int totalParallelRequests = 100; // 100 users hitting the button together!
        int seatsPerRequest = 1;

        // Java thread pools to handle asynchronous workers
        ExecutorService executorService = Executors.newFixedThreadPool(32);

        // 🏁 The Starting Gate: This forces all 100 threads to wait until everyone is ready,
        // then drops the gate so they crash into the database at the EXACT same instant!
        CountDownLatch latch = new CountDownLatch(1);

        AtomicInteger successfulBookings = new AtomicInteger(0);
        AtomicInteger failedBookings = new AtomicInteger(0);

        // Submit 100 virtual checkout tasks to the pool
        for (int i = 0; i < totalParallelRequests; i++) {
            executorService.submit(() -> {
                try {
                    latch.await(); // Hold line until latch releases!

                    BookingRequestDTO request = new BookingRequestDTO(userId, eventId, seatsPerRequest);
                    bookingService.bookTickets(request);

                    successfulBookings.incrementAndGet();
                } catch (Exception e) {
                    failedBookings.incrementAndGet();
                }
            });
        }

        // 🟢 FIRE! Drop the gate and release all 100 threads simultaneously
        latch.countDown();

        // Wait for all threads to finish processing their executions
        Thread.sleep(5000);
        executorService.shutdown();

        // --- THE VERIFICATION ARENA ---
        ConcertEvent updatedEvent = eventRepository.findById(eventId).orElseThrow();

        System.out.println("==============================");
        System.out.println("📊 CONCURRENCY RESULTS REPORT 📊");
        System.out.println("==============================");
        System.out.println("Total Intended Requests: " + totalParallelRequests);
        System.out.println("Successful Booking Receipts: " + successfulBookings.get());
        System.out.println("Failed/Blocked Requests      : " + failedBookings.get());
        System.out.println("Remaining Database Seats     : " + updatedEvent.getAvailableSeats());
        System.out.println("Final Row Version Number     : " + updatedEvent.getVersion());
        System.out.println("==============================");

        // Assert that the database NEVER sold more than the 50 available seats!
        assertEquals(0, updatedEvent.getAvailableSeats(), "Database seats corrupted! Oversold tickets!");
        assertEquals(50, successfulBookings.get(), "More than 50 tickets were successfully processed!");
    }
}