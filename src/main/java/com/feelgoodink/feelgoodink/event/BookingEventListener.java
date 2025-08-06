package com.feelgoodink.feelgoodink.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.feelgoodink.feelgoodink.model.Booking;
import com.feelgoodink.feelgoodink.model.BookingCreateEvent;
import com.feelgoodink.feelgoodink.service.EmailService;

@Component
public class BookingEventListener {

    @Autowired
    private EmailService emailService;

    @EventListener
    public void onBookingCreated(BookingCreateEvent event) {

        Booking booking = event.getBooking();

        String to = "feelgoodtattoo89@gmail.com";
        String subject = "Ny tatueringsbokning";

        String message = """
                En ny tatuering har bokats!

                🗓 Datum och tid: %s
                🎨 Kategori: %s
                👤 Användar-ID: %s
                """.formatted(
                booking.getBookingDate(), booking.getTimeSlot(),
                booking.getCategory().getCategoryName(),
                booking.getUserId());

        emailService.sendSimpleEmail(to, subject, message);
    }

}
