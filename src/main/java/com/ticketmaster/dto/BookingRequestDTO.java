package com.ticketmaster.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequestDTO {

    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotNull(message = "Event ID cannot be null")
    private Long eventId;

    @NotNull(message = "Seat count cannot be null")
    @Min(value = 1, message = "You must book at least 1 seat")
    private Integer seatCount;

    // --- Constructors ---
    public BookingRequestDTO() {}

    public BookingRequestDTO(Long userId, Long eventId, Integer seatCount) {
        this.userId = userId;
        this.eventId = eventId;
        this.seatCount = seatCount;
    }

    // --- Getters and Setters ---
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getEventId() { return eventId; }
    public void setEventId(Long eventId) { this.eventId = eventId; }

    public Integer getSeatCount() { return seatCount; }
    public void setSeatCount(Integer seatCount) { this.seatCount = seatCount; }
}