package com.feelgoodink.feelgoodink.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feelgoodink.feelgoodink.dto.BookingDTO;
import com.feelgoodink.feelgoodink.model.Booking;
import com.feelgoodink.feelgoodink.service.BookingService;

@RestController
@RequestMapping("api/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/newBooking")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/allTimes/{bookingDate}")
    public List<String> getAllAvailableTimes(@PathVariable String bookingDate) {
        return bookingService.getAllAvailabeTimes(bookingDate);
    }

    @GetMapping("/{userId}")
    public List<BookingDTO> getAllBooking(@PathVariable String userId) {
        return bookingService.getAllBooking(userId);
    }

    @DeleteMapping("/deleteBooking/{bookingId}")
    public String deleteBooking(@PathVariable String bookingId) {
        bookingService.deleteBooking(bookingId);

        return "{'message': 'Booking with id " + bookingId + " has bin deleted'}";
    }

}
