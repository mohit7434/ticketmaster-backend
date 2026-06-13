package com.ticketmaster.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many bookings can be made by a single User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Many bookings can be tied to a single Concert Event
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private ConcertEvent concertEvent;

    @Column(nullable = false)
    private Integer seatsBooked;

    @Column(nullable = false)
    private BigDecimal totalPrice;

    @Column(nullable = false)
    private LocalDateTime bookingTime;

    // --- Constructors ---
    public Booking() {}

    public Booking(User user, ConcertEvent concertEvent, Integer seatsBooked, BigDecimal totalPrice) {
        this.user = user;
        this.concertEvent = concertEvent;
        this.seatsBooked = seatsBooked;
        this.totalPrice = totalPrice;
        this.bookingTime = LocalDateTime.now(); // Automatically timestamp the receipt at production
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public ConcertEvent getConcertEvent() { return concertEvent; }
    public void setConcertEvent(ConcertEvent concertEvent) { this.concertEvent = concertEvent; }

    public Integer getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(Integer seatsBooked) { this.seatsBooked = seatsBooked; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}