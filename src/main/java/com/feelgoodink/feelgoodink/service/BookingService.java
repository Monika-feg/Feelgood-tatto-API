package com.feelgoodink.feelgoodink.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.feelgoodink.feelgoodink.dto.BookingDTO;

import com.feelgoodink.feelgoodink.model.Booking;
import com.feelgoodink.feelgoodink.model.BookingCanselEvent;
import com.feelgoodink.feelgoodink.model.BookingCreateEvent;
import com.feelgoodink.feelgoodink.model.Category;
import com.feelgoodink.feelgoodink.model.User;

@Service
public class BookingService {

    @Autowired
    private MongoOperations mongoOperations;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    // skapa en bokning
    public Booking createBooking(Booking booking) {

        String categoryId = booking.getCategory() != null ? booking.getCategory().getId() : null;

        if (categoryId == null) {
            throw new IllegalArgumentException("Category must not be null");
        }

        Category category = mongoOperations.findById(categoryId, Category.class);

        if (category == null) {
            throw new IllegalArgumentException("Category with id " + categoryId + " does not exist");
        }

        // kolla ifall bokingen redan finns
        Query query1 = new Query(Criteria.where("bookingDate").is(booking.getBookingDate())
                .and("timeSlot").is(booking.getTimeSlot()));
        boolean timeAlredyBooked = mongoOperations.exists(query1, Booking.class);

        if (timeAlredyBooked) {
            throw new IllegalArgumentException("This time is already booked, please choose another time");
        }

        booking.setCategory(category);
        booking.setBooked(true);
        Booking saveBooking = mongoOperations.insert(booking);

        Query query = new Query(Criteria.where("_id").is(booking.getUserId()));
        User user = mongoOperations.findOne(query, User.class);

        if (user != null) {
            if (user.getBooking() == null) {
                user.setBooking(new ArrayList<>());
            }
            user.getBooking().add(saveBooking);
            mongoOperations.save(user);
        }

        eventPublisher.publishEvent(new BookingCreateEvent(saveBooking));

        return saveBooking;
    }

    // kollar om tiden är bokad
    public List<String> getAllAvailabeTimes(String bookingDate) {

        List<String> allTimeSlots = List.of("09:00", "13:30");

        Query query = new Query(Criteria.where("bookingDate").is(bookingDate));
        List<Booking> bookings = mongoOperations.find(query, Booking.class);

        List<String> bookedTimeSlots = bookings.stream()
                .map(booking -> booking.getTimeSlot().toString())
                .toList();

        List<String> availableTimeSlots = allTimeSlots.stream()
                .filter(time -> !bookedTimeSlots.contains(time))
                .toList();

        return availableTimeSlots;

    }

    // hämta alla bokningar för en användare

    public List<BookingDTO> getAllBooking(String userId) {

        Query query = new Query();
        query.addCriteria(Criteria.where("userId").is(userId));

        List<Booking> bookings = mongoOperations.find(query, Booking.class);

        return bookings.stream()
                .map(booking -> new BookingDTO(booking.getId(), booking.getUserId(), booking.getCategory(),
                        booking.getBookingDate(), booking.getTimeSlot(),
                        booking.isBooked()))
                .toList();

    }

    // ta bort en bokning

    public void deleteBooking(String bookingId) {
        System.out.println("Försöker ta bort från backend: " + bookingId);
        Query bookingQuery = new Query(Criteria.where("_id").is(bookingId));
        Booking bookingToDelete = mongoOperations.findOne(bookingQuery, Booking.class);

        if (bookingToDelete != null) {

            Query userQuery = new Query(Criteria.where("_id").is(bookingToDelete.getUserId()));
            User user = mongoOperations.findOne(userQuery, User.class);

            if (user != null && user.getBooking() != null) {
                user.getBooking().removeIf(b -> b.getId().equals(bookingId));
                mongoOperations.save(user);
            }

            mongoOperations.remove(bookingQuery, Booking.class);
            eventPublisher.publishEvent(new BookingCanselEvent(bookingToDelete));

        }
    }
}
