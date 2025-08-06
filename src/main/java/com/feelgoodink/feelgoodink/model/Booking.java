package com.feelgoodink.feelgoodink.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

@Document
public class Booking {

    @Id
    private String id;
    private String userId;
    private String bookingDate;
    private TimeSlot timeSlot;
    private boolean isBooked;

    @DocumentReference
    private Category category;

    public Booking() {

    }

    public Booking(String id, String userId, String bookingDate, TimeSlot timeslot, Category category,
            boolean isBooked) {
        this.id = id;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.timeSlot = timeslot;
        this.isBooked = isBooked;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean isBooked) {
        this.isBooked = isBooked;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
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