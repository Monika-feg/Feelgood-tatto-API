package com.feelgoodink.feelgoodink.model;

public class BookingCreateEvent {

    private final Booking booking;

    public BookingCreateEvent(Booking booking) {
        this.booking = booking;
    }

    public Booking getBooking() {
        return booking;
    }

}
