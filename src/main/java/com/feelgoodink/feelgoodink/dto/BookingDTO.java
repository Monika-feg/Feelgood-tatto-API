package com.feelgoodink.feelgoodink.dto;

import org.springframework.data.mongodb.core.mapping.DocumentReference;

import com.feelgoodink.feelgoodink.model.Category;
import com.feelgoodink.feelgoodink.model.TimeSlot;

public class BookingDTO {
    private String id;
    private String userId;
    private String bookingDate;
    private TimeSlot timeSlot;
    private boolean isBooked;

    @DocumentReference
    private Category category;

    public BookingDTO() {
        // Default constructor
    }

    public BookingDTO(String id, String userId, Category category, String bookingDate, TimeSlot timeSlot,
            boolean isBooked) {
        this.id = id;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.timeSlot = timeSlot;
        this.isBooked = isBooked;
        this.category = category;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean isBooked) {
        this.isBooked = isBooked;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

}
