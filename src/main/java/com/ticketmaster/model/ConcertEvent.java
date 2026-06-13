package com.ticketmaster.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "concert_events")
public class ConcertEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String eventName;

    @Column(nullable = false)
    private Integer totalSeats;

    @Column(nullable = false)
    private Integer availableSeats;

    @Column(nullable = false)
    private BigDecimal ticketPrice;

    // 🛡️ THE CONCURRENCY SECRET WEAPON: Optimistic Locking Version Control tag
    @Version
    private Long version;

    // --- Constructors ---
    public ConcertEvent() {}

    public ConcertEvent(String eventName, Integer totalSeats, Integer availableSeats, BigDecimal ticketPrice) {
        this.eventName = eventName;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }

    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }

    public BigDecimal getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(BigDecimal ticketPrice) { this.ticketPrice = ticketPrice; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}