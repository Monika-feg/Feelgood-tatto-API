package com.feelgoodink.feelgoodink.model;

public class BookingCanselEvent {

    private final Booking booking;

    public BookingCanselEvent(Booking booking) {
        this.booking = booking;
    }

    public Booking getBooking() {
        return booking;
    }

}
