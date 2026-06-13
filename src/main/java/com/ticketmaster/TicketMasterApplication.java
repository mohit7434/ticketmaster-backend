package com.ticketmaster;

import com.ticketmaster.model.ConcertEvent;
import com.ticketmaster.model.User;
import com.ticketmaster.repository.ConcertEventRepository;
import com.ticketmaster.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class TicketMasterApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketMasterApplication.class, args);
    }

    /**
     * This Bean runs automatically the exact millisecond Spring Boot finishes booting up,
     * injecting sample records straight into your H2 database memory.
     */
    @Bean
    public CommandLineRunner seedData(UserRepository userRepo, ConcertEventRepository eventRepo) {
        return args -> {
            // Create a sample buyer named Mohit with $500.00 in his virtual wallet balance
            User sampleUser = new User("Mohit", "mohit@gmail.com", BigDecimal.valueOf(500.00));
            userRepo.save(sampleUser);

            // Create a concert with 50 available seats, priced at $100.00 each
            ConcertEvent sampleEvent = new ConcertEvent("Coldplay Mumbai", 50, 50, BigDecimal.valueOf(100.00));
            eventRepo.save(sampleEvent);

            System.out.println("🌱 DATABASE SEEDED RECODS SUCCESSFULLY!");
            System.out.println("User ID created: " + sampleUser.getId() + " | Event ID created: " + sampleEvent.getId());
        };
    }
}