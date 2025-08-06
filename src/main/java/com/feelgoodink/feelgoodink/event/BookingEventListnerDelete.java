package com.feelgoodink.feelgoodink.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.feelgoodink.feelgoodink.model.Booking;
import com.feelgoodink.feelgoodink.model.BookingCanselEvent;
import com.feelgoodink.feelgoodink.service.EmailService;

@Component
public class BookingEventListnerDelete {

    @Autowired
    private EmailService emailService;

    @EventListener
    public void onBookingDeleted(BookingCanselEvent event) {

        Booking booking = event.getBooking();

        String to = "feelgoodtattoo89@gmail.com";
        String subject = "Ny avbokning";

        String message = """
                En tatuering har avbokats.

                🗓 Datum och tid: %s
                🎨 Kategori: %s
                👤 Användar-ID: %s

                Kontrollera schemat för att frigöra tiden.
                """.formatted(
                booking.getBookingDate(), booking.getTimeSlot(),
                booking.getCategory().getCategoryName(),
                booking.getUserId());
        emailService.sendSimpleEmail(to, subject, message);

    }

}
